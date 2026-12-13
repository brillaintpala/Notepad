package com.zui.notes.main.home;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.android.arouter.launcher.ARouter;
import com.lenovo.api.stylusdraw.utils.DarkModeUtils;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.common.ARouterPath;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.service.NotesService;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.databinding.ActivityMainBinding;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.edit.NoteModeManager;
import com.zui.notes.main.memo.MemoAppDataUtils;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.guide.GuideActivity;
import com.zui.notes.main.ui.guide.adapter.RecyclerAdapter;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelperKt;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.Event;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImeUtilsKt;
import com.zui.notes.main.utils.KeyboardChangeListener;
import com.zui.notes.main.utils.SPUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.utils.dragdrop.DragChangeFragmentState;
import com.zui.notes.main.widget.MyDecoration;
import com.zui.notes.main.widget.widget.NotesListWidgetDeal;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.backup.SyncStatus;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.sync.utils.CloudServiceHelper;
import com.zui.notes.utils.CloudUtils;
import com.zui.notes.utils.DisplayUtils;
import com.zui.notes.utils.FastClickUtil;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionLauncher;
import com.zui.notes.utils.PermissionUtils;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import com.zui.notes.utils.StringUtils;
import com.zui.notes.utils.SystemProps;
import com.zui.notes.utils.TimeUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Pair;
import kotlin.Triple;
import zui.app.ActionDialog;
import zui.app.MessageDialog;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends Hilt_MainActivity<ActivityMainBinding> implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, PreviewFragment.onStopRecordVoice, PreviewFragment.onCustomViewEmpty {
    private static final String DATA_DEFAULT_VALUE = "[]";
    private static final String EDIT_MODE = "edit_mode";
    private static final int INTENT_AREADY_DONE = 1;
    private static final String INTENT_DONE_FLAG = "Done";
    private static final int INTENT_NOT_DONE = 0;
    private static final String LINEAR_LAYOUT_MANAGER = "linear_layout_manager";
    private static final int MAX_SEARCH_KEY_LENGTH = 20;
    public static final String NO_SHOW_VOICE_REMINDER = "no_show_voice_reminder";
    private static final String PLAIN_DEFAULT_VALUE = "";
    private static final String RECYCLER_VIEW_LAYOUT_MANAGER = "recycler_view_layout_manager";
    public static int REQUEST_CODE = 0;
    private static final String SELECTED_LIST_ITEMS = "selected_list_items";
    private static final int SETTING_WRITE_PERMISSION_REQ_CODE = 1001;
    public static final String SHOW_VOICE_REMINDER = "show_voice_reminder";
    public static final String SHOW_VOICE_REMINDER_FLAG = "show_voice_reminder_flag";
    private static final String STAGGERED_GRID_LAYOUT_MANAGER = "staggered_grid_layout_manager";
    private static final int THREAD_NUM = 2;

    @Inject
    public IAccount account;
    private ActionDialog aiDeleteDialog;

    @Inject
    public ICloudService cloudService;
    private onDataObtainedCallback dataObtainedCallback;

    @Inject
    public IDataSync dataSync;
    private MessageDialog deleteActionDialog;
    private String deleteType;
    private ActivityResultLauncher<Intent> guideLauncher;
    private StaggeredGridLayoutManager layoutManager2;
    private ViewGroup.LayoutParams layoutParams;
    private MessageDialog mAccessNetDialog;
    private RecyclerAdapter mAdapter;
    private AnimationDrawable mAnimationDrawable;
    private ChangeDataReceiver mChangeDataReceiver;
    private List<Note> mDataSets;
    private float mDefaultBarSize;
    private float mDefaultTitleSize;
    private HomeReceiver mHomeReceiver;
    private ExecutorService mLoadDataService;
    private boolean mModeNight;
    private NotesPcModeReceiver mNotesPcModeReceiver;
    private MessageDialog mPermissionDialog;
    private PreviewFragment mPreviewFragment;
    private RecyclerAdapter mSearchAdapter;
    private TextView mTitle;
    private MainViewModel mainViewModel;
    private AnimationDrawable searchAnimationDrawable;
    private final String SCREENSTATU = "isScreenOn";
    private long mAntiShakeTimer = 0;
    private int mCurrentIndex = 0;
    private long mShakeIndex = 0;
    private boolean mIsStylusType = false;
    private String uuid = null;
    private Intent intent = null;
    private boolean isLastModeLandListAndNote = false;
    private boolean isFromWidget = false;
    private boolean isFormVoiceNoteShort = false;
    private final String VOICE_NOTE = "voiceNotes";
    private final String NEW_NOTE = "createNewNotes";
    private int originPosition = 0;
    private int mUiMode = 0;
    private final CountDownTimer timer = new CountDownTimer(300, 100) { // from class: com.zui.notes.main.home.MainActivity.1
        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Note item;
            MainActivity.this.mAntiShakeTimer = 0L;
            if (MainActivity.this.mShakeIndex == MainActivity.this.mCurrentIndex || MainActivity.this.mPreviewFragment == null || (item = MainActivity.this.mAdapter.getItem(MainActivity.this.mCurrentIndex)) == null) {
                return;
            }
            MainActivity.this.mPreviewFragment.setDataId(item, false, NoteMode.EDIT);
        }
    };
    private CountDownTimer voiceReminderTimer = null;
    private boolean hasTextInput = false;
    private boolean isSearching = false;
    private boolean isAudio = false;
    private boolean isCustomViewEmpty = false;
    private boolean isUpdateListToNote = false;
    private final PermissionLauncher permissionLauncher = new PermissionLauncher(this);
    private boolean isFirstEnter = true;
    private boolean isQueryFromCreate = false;
    private int oldOrientation = -1;
    private final Observer<Object> noteScreenOffObserver = new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda14
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f$0.m119lambda$new$0$comzuinotesmainhomeMainActivity(obj);
        }
    };
    RecyclerView.ItemDecoration gridItemDecoration = new RecyclerView.ItemDecoration() { // from class: com.zui.notes.main.home.MainActivity.11
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int dimensionPixelSize = ResUtils.getDimensionPixelSize(R.dimen.item_margin_bottom) / 2;
            rect.left = dimensionPixelSize;
            rect.right = dimensionPixelSize;
        }
    };

    public interface onDataObtainedCallback {
        void dataObtained();
    }

    static /* synthetic */ void lambda$goToSettingActivity$22(DialogInterface dialogInterface, int i) {
    }

    static /* synthetic */ boolean lambda$permissionDialog$35(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    static /* synthetic */ void lambda$setNotificationPermission$16(PermissionLauncher.Result result) {
    }

    private void phoneShow() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectAllTVAutoVisible() {
    }

    /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m119lambda$new$0$comzuinotesmainhomeMainActivity(Object obj) {
        PreviewFragment previewFragment;
        if (obj != null) {
            if (SystemProps.isPCMode()) {
                Logger.i("finish activity, because screenOff");
                if (SystemProps.isPCMode() && (previewFragment = this.mPreviewFragment) != null) {
                    previewFragment.noteRelease();
                    this.mPreviewFragment.setCallFinish(true);
                }
                finish();
            }
            LiveDataBus.getInstance(Constants.CREATE_NOTE_SCREEN_OFF).setValue(null);
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i("onCreate....");
        SPUtils.put(this, Constants.IS_CREATE_FROM_OFF_SCREEN, false);
        DeviceUtils.printScreenInfo(this);
        setDarkStatusIcon(true);
        setStatusBarBg(R.color.title_bar_background);
        setNavigationBar(R.color.navigationbar_color);
        ARouter.getInstance().inject(this);
        if (isInMultiWindowMode()) {
            ((ActivityMainBinding) this.binding).btnAddNote.setVisibility(0);
        }
        if (!DeviceUtils.isRegionRow()) {
            showCtaPromptDialog();
        }
        this.mUiMode = getResources().getConfiguration().uiMode;
        this.mLoadDataService = Executors.newFixedThreadPool(2);
        this.mAdapter = new RecyclerAdapter(this, this.mDataSets);
        setLayoutManager(Utils.getStringFromSharedPreferences(RECYCLER_VIEW_LAYOUT_MANAGER, LINEAR_LAYOUT_MANAGER));
        ((ActivityMainBinding) this.binding).notesList.setAdapter(this.mAdapter);
        ((ActivityMainBinding) this.binding).notesList.setItemAnimator(null);
        ((ActivityMainBinding) this.binding).notesList.addItemDecoration(new MyDecoration(this, 1));
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(0, 10);
        ((ActivityMainBinding) this.binding).notesList.setRecycledViewPool(recycledViewPool);
        this.mAdapter.setOnDragOnListener(new RecyclerAdapter.OnDragOnListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda17
            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnDragOnListener
            public final void onItemDragOn(int i) {
                this.f$0.m125lambda$onCreate$1$comzuinotesmainhomeMainActivity(i);
            }
        });
        this.mAdapter.setOnItemClickListener(new RecyclerAdapter.OnItemClickListener() { // from class: com.zui.notes.main.home.MainActivity.2
            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemClickListener
            public void onItemClick(int i) {
                if (((ActivityMainBinding) MainActivity.this.binding).rlBottomDelete.getVisibility() == 0 && MainActivity.this.mAdapter != null && MainActivity.this.mAdapter.getItem(i) != null && MainActivity.this.mAdapter.getItem(i).getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    MainActivity.this.showAiNoteDialog();
                }
                if (MainActivity.this.mPreviewFragment != null && MainActivity.this.mPreviewFragment.mNoteModeManager != null) {
                    if (i == 0 || !MainActivity.this.isShowDeleteFromOther()) {
                        MainActivity.this.mPreviewFragment.mNoteModeManager.setStylusPenType(MainActivity.this.mIsStylusType);
                        MainActivity.this.mPreviewFragment.linkNoteData();
                        if (MainActivity.this.mPreviewFragment.mNoteModeManager.getMode() != NoteMode.SHOW && MainActivity.this.mDataSets != null && MainActivity.this.mDataSets.size() > 0) {
                            Note note = (Note) MainActivity.this.mDataSets.get(0);
                            if (!TextUtils.isEmpty(MainActivity.this.mPreviewFragment.getTitle().getText().toString()) || !TextUtils.isEmpty(MainActivity.this.mPreviewFragment.getEditText().getText().toString())) {
                                MainActivity.this.mPreviewFragment.setClickedFinish(true);
                            }
                            if (note.getData() != null && !note.getData().isEmpty()) {
                                MainActivity.this.mPreviewFragment.mainSaveData();
                            }
                        }
                    } else {
                        MainActivity.this.mPreviewFragment.confirmSaveDeletedNote();
                        return;
                    }
                }
                if (MainActivity.this.isAudio) {
                    MainActivity.this.isAudio = false;
                }
                MainActivity.this.itemClick(i, false);
                MainActivity.this.homeClickOperation(new HashMap(), "1");
            }

            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemClickListener
            public void onTouch(boolean z) {
                MainActivity.this.mIsStylusType = z;
                MainActivity mainActivity = MainActivity.this;
                mainActivity.updateNoteManagerPenType(mainActivity.mIsStylusType);
            }
        });
        this.mAdapter.setOnItemLongClickListener(new RecyclerAdapter.OnItemLongClickListener() { // from class: com.zui.notes.main.home.MainActivity.3
            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemLongClickListener
            public boolean onItemLongClick(int i) {
                HashMap map = new HashMap();
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO112, map);
                Logger.d("notesBigData zno112 editList: " + map);
                if (i < MainActivity.this.mAdapter.getItemCount() && !MainActivity.this.mAdapter.isEditMode()) {
                    MainActivity.this.startActionMode(true);
                    MainActivity.this.mAdapter.mSelectedItems.clear();
                    if (MainActivity.this.mAdapter.getItem(i) != null && MainActivity.this.mAdapter.getItem(i).getAiNoteStatus() != AINotesHelper.AI_NOTES_IS_RECORDING) {
                        MainActivity.this.mAdapter.addSelectedNote(MainActivity.this.mAdapter.getItem(i));
                    }
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.onItemSelected(mainActivity.getSelectedCount());
                    MainActivity.this.selectAllTVAutoVisible();
                }
                return true;
            }
        });
        this.mAdapter.setOnItemSlideClickListener(new RecyclerAdapter.OnItemSlideClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda18
            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemSlideClickListener
            public final void onItemSlideClick(int i) {
                this.f$0.m126lambda$onCreate$2$comzuinotesmainhomeMainActivity(i);
            }
        });
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(this, null);
        this.mSearchAdapter = recyclerAdapter;
        recyclerAdapter.setOnItemClickListener(new RecyclerAdapter.OnItemClickListener() { // from class: com.zui.notes.main.home.MainActivity.4
            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemClickListener
            public void onTouch(boolean z) {
            }

            @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.OnItemClickListener
            public void onItemClick(int i) {
                MainActivity mainActivity = MainActivity.this;
                ContextHelperKt.hideInputMethod(mainActivity, ((ActivityMainBinding) mainActivity.binding).searchEditView.getWindowToken());
                MainActivity.this.searchItemClick(i);
                HashMap map = new HashMap();
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO106, map);
                Logger.d("notesBigData zno106 result: " + map);
            }
        });
        ((ActivityMainBinding) this.binding).searchList.setLayoutManager(new LinearLayoutManager(this));
        ((ActivityMainBinding) this.binding).searchList.setAdapter(this.mSearchAdapter);
        ((ActivityMainBinding) this.binding).searchList.addItemDecoration(new MyDecoration(this, 1));
        ((ActivityMainBinding) this.binding).searchEditView.addTextChangedListener(new SearchTextWatcher());
        ((ActivityMainBinding) this.binding).searchEditView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda36
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.m127lambda$onCreate$3$comzuinotesmainhomeMainActivity(textView, i, keyEvent);
            }
        });
        ((ActivityMainBinding) this.binding).searchEditView.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda35
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m128lambda$onCreate$4$comzuinotesmainhomeMainActivity(view, motionEvent);
            }
        });
        if (isInMultiWindowMode()) {
            ((ActivityMainBinding) this.binding).btnAddNote.setVisibility(0);
        }
        registerReceiver();
        initCloudService();
        initPreview();
        Intent intent = getIntent();
        this.intent = intent;
        if (bundle != null) {
            intent.putExtra(INTENT_DONE_FLAG, 1);
        } else {
            handleIntent(getIntent());
        }
        initConfigurationObserver();
        if (ConfigManager.getInstance(this).getInternetAccess()) {
            doSync();
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m125lambda$onCreate$1$comzuinotesmainhomeMainActivity(int i) {
        itemClick(i, true);
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m126lambda$onCreate$2$comzuinotesmainhomeMainActivity(int i) {
        if (this.mAdapter.getItem(i) != null && this.mAdapter.getItem(i).getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
            showAiNoteDialog();
            return;
        }
        List<Note> list = this.mDataSets;
        if (list == null || list.size() == 0) {
            return;
        }
        this.mAdapter.mSelectedItems.clear();
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        recyclerAdapter.addSelectedNote(recyclerAdapter.getItem(i));
        this.deleteType = "2";
        showDeleteDialog(getResources().getString(R.string.confirm_delete_file), "2");
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m127lambda$onCreate$3$comzuinotesmainhomeMainActivity(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        ImeUtilsKt.hideIme(this, ((ActivityMainBinding) this.binding).searchEditView);
        ContextHelperKt.hideInputMethod(this, ((ActivityMainBinding) this.binding).searchEditView.getWindowToken());
        return true;
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m128lambda$onCreate$4$comzuinotesmainhomeMainActivity(View view, MotionEvent motionEvent) {
        clearHideKeyboardFlag();
        if (1 != motionEvent.getAction()) {
            return false;
        }
        saveDataInSearch();
        return false;
    }

    private void saveDataInSearch() {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment == null || previewFragment.mNoteModeManager == null || NoteMode.SHOW == this.mPreviewFragment.mNoteModeManager.getMode()) {
            return;
        }
        this.mPreviewFragment.mainSaveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowDeleteFromOther() {
        if (TextUtils.isEmpty(com.zui.notes.utils.DeviceUtils.getDeleteUuid())) {
            return false;
        }
        if (this.mPreviewFragment.mNoteModeManager.getMode() != NoteMode.SHOW) {
            return true;
        }
        com.zui.notes.utils.DeviceUtils.setDeleteUuid("");
        this.mPreviewFragment.setSyncDeleteFromOther(false);
        this.mainViewModel.queryAllNote();
        return false;
    }

    private void initConfigurationObserver() {
        this.mainViewModel.isNoteFUllScreen().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m108lambda$initConfigurationObserver$5$comzuinotesmainhomeMainActivity((Boolean) obj);
            }
        });
        this.mainViewModel.getScreenConfiguration().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m109lambda$initConfigurationObserver$6$comzuinotesmainhomeMainActivity((Integer) obj);
            }
        });
        this.mainViewModel.isMainShowBothListAndDetail().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m110lambda$initConfigurationObserver$7$comzuinotesmainhomeMainActivity((Boolean) obj);
            }
        });
        this.mainViewModel.isPortraitListState().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m111lambda$initConfigurationObserver$8$comzuinotesmainhomeMainActivity((Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$5$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m108lambda$initConfigurationObserver$5$comzuinotesmainhomeMainActivity(Boolean bool) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$6$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m109lambda$initConfigurationObserver$6$comzuinotesmainhomeMainActivity(Integer num) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$7$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m110lambda$initConfigurationObserver$7$comzuinotesmainhomeMainActivity(Boolean bool) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$8$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m111lambda$initConfigurationObserver$8$comzuinotesmainhomeMainActivity(Boolean bool) {
        updateConfigurationUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConfigurationUI() {
        PreviewFragment previewFragment;
        if (this.mainViewModel.getScreenConfiguration().getValue() == null) {
            Logger.e("updateConfigurationUI screenConfiguration is null", new NullPointerException());
            return;
        }
        int iIntValue = this.mainViewModel.getScreenConfiguration().getValue().intValue();
        boolean zEquals = Boolean.TRUE.equals(this.mainViewModel.isEditState().getValue());
        boolean zEquals2 = Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue());
        boolean zEquals3 = Boolean.TRUE.equals(this.mainViewModel.isMainShowBothListAndDetail().getValue());
        boolean zEquals4 = Boolean.TRUE.equals(this.mainViewModel.isPortraitListState().getValue());
        Logger.d(String.format("updateConfigurationUI isEdit:%s, isNoteFull:%s, screenConfiguration:%s, isMainShowBothListAndDetail:%s, isPortraitListState:%s ", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Integer.valueOf(iIntValue), Boolean.valueOf(zEquals3), Boolean.valueOf(zEquals4)));
        if (iIntValue == 2) {
            if (zEquals3) {
                if (zEquals2) {
                    updateLeftList(false, this.isSearching);
                    ((ActivityMainBinding) this.binding).preContainer.setVisibility(0);
                } else {
                    updateLeftList(true, this.isSearching);
                    ((ActivityMainBinding) this.binding).preContainer.setVisibility(0);
                }
                this.mPreviewFragment.getEditText().postInvalidate();
            } else if (!zEquals && zEquals4) {
                updateLeftList(true, this.isSearching);
                ((ActivityMainBinding) this.binding).preContainer.setVisibility(8);
                removeEmptyNote(true, this.mPreviewFragment.isBackFromNewNote());
            } else {
                updateLeftList(false, this.isSearching);
                ((ActivityMainBinding) this.binding).preContainer.setVisibility(0);
            }
        } else if (zEquals) {
            boolean z = this.isSearching;
            updateLeftList(z, z);
            ((ActivityMainBinding) this.binding).preContainer.setVisibility(this.isSearching ? 8 : 0);
            if (this.isSearching && FloatingViewUtils.getInstance().isCreatFloatWindow()) {
                FloatingViewUtils.getInstance().hideFloatWindow();
            } else if (!this.isSearching && !FloatingViewUtils.getInstance().isCreatFloatWindow() && (previewFragment = this.mPreviewFragment) != null && previewFragment.mNoteModeManager != null && this.mPreviewFragment.mNoteModeManager.getMode() == NoteMode.PEN) {
                FloatingViewUtils.getInstance().init(this);
                FloatingViewUtils.getInstance().showFloatingWindow();
            }
        } else if (zEquals4) {
            updateLeftList(true, this.isSearching);
            ((ActivityMainBinding) this.binding).preContainer.setVisibility(8);
            removeEmptyNote(true, this.mPreviewFragment.isBackFromNewNote());
        } else {
            updateLeftList(false, this.isSearching);
            ((ActivityMainBinding) this.binding).preContainer.setVisibility(0);
        }
        updateMainTitleVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void homeClickOperation(HashMap<String, String> map, String str) {
        map.put("type", str);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO105, map);
        Logger.d("notesBigData zno105 homeClickOperation --> homeOperation: " + map);
    }

    public void refreshNote(String str, ConvertSpan2Json convertSpan2Json, Long l) {
        if (this.mDataSets == null) {
            return;
        }
        for (int i = 0; i < this.mDataSets.size(); i++) {
            Note note = this.mDataSets.get(i);
            if (note.getUuid().equals(str)) {
                if (this.mPreviewFragment.mNoteModeManager.getMode() != NoteMode.SHOW && DragBlockHelper.isDragEnd()) {
                    convertSpan2Json.updateNoteInfo(note);
                }
                note.setId(l);
                this.mAdapter.notifyItemChanged(i);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateItem, reason: merged with bridge method [inline-methods] */
    public void m118lambda$initViews$9$comzuinotesmainhomeMainActivity(Object obj) {
        if (obj == null || !(obj instanceof Note) || this.mDataSets == null) {
            return;
        }
        Note note = (Note) obj;
        for (int i = 0; i < this.mDataSets.size(); i++) {
            if (this.mDataSets.get(i).getUuid().equals(note.getUuid())) {
                this.mDataSets.set(i, note);
                this.mAdapter.notifyItemChanged(i);
                return;
            }
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initViews() {
        ((ActivityMainBinding) this.binding).titleBarLayout.imvSetting.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSearchMenu.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).editBarLayout.tvSelectAll.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).editBarLayout.ivCancelEdit.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).ivActivityMainNoData.setBackgroundResource(R.drawable.no_note);
        this.mAnimationDrawable = (AnimationDrawable) ((ActivityMainBinding) this.binding).ivActivityMainNoData.getBackground();
        ((ActivityMainBinding) this.binding).btnAddNote.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d(" voice ============> create 3 ");
                if (!MainActivity.this.hasEmptyNote(-1) || !MainActivity.this.isPreviewFragmentEmpty()) {
                    if (MainActivity.this.isShowDeleteFromOther()) {
                        MainActivity.this.mPreviewFragment.confirmSaveDeletedNote();
                        return;
                    }
                    if (MainActivity.this.mPreviewFragment.modeNeedSave()) {
                        MainActivity.this.mPreviewFragment.mainSaveData(false);
                    }
                    if (MainActivity.this.mPreviewFragment.mNoteModeManager.getStylusPenType()) {
                        MainActivity.this.homeClickOperation(new HashMap(), "5");
                        MainActivity.this.newContainer(0, false);
                    } else {
                        MainActivity.this.homeClickOperation(new HashMap(), "4");
                        MainActivity.this.newContainer(0, true);
                    }
                    MainActivity.this.mPreviewFragment.showBottomBarFloat();
                    return;
                }
                int emptyNotePosition = MainActivity.this.getEmptyNotePosition();
                int i = MainActivity.this.getResources().getConfiguration().orientation;
                Logger.d("current has empty note, position: " + emptyNotePosition + "; orientation: " + i);
                if (emptyNotePosition == -1 || i != 1) {
                    return;
                }
                MainActivity.this.itemClick(emptyNotePosition, false);
            }
        });
        ((ActivityMainBinding) this.binding).btnAddNote.setOnTouchListener(this);
        ((ActivityMainBinding) this.binding).rlBottomDelete.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).searchCancel.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).searchClear.setOnClickListener(this);
        ((ActivityMainBinding) this.binding).iconSearch.setVisibility(0);
        ((ActivityMainBinding) this.binding).searchEmptyImg.setBackgroundResource(R.drawable.no_note);
        this.searchAnimationDrawable = (AnimationDrawable) ((ActivityMainBinding) this.binding).searchEmptyImg.getBackground();
        this.layoutParams = ((ActivityMainBinding) this.binding).titleBarLayout.titleBarLayout.getLayoutParams();
        initScrollChangeListener();
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_LIST_ITEM).observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda13
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m118lambda$initViews$9$comzuinotesmainhomeMainActivity(obj);
            }
        });
        LiveDataBus.getInstance("com.zui.notes.SYNC_DELETE_NOTE").observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m116lambda$initViews$10$comzuinotesmainhomeMainActivity(obj);
            }
        });
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_LIST_BY_ID).observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m117lambda$initViews$11$comzuinotesmainhomeMainActivity(obj);
            }
        });
        ((ActivityMainBinding) this.binding).editBarLayout.tvSelectAll.addTextChangedListener(new TextWatcher() { // from class: com.zui.notes.main.home.MainActivity.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                MainActivity.this.selectAllTVAutoVisible();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initViews$10$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m116lambda$initViews$10$comzuinotesmainhomeMainActivity(Object obj) {
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        if (recyclerAdapter == null || recyclerAdapter.getSelectNote() == null || !obj.equals(this.mAdapter.getSelectNote().getUuid())) {
            return;
        }
        com.zui.notes.utils.DeviceUtils.setDeleteUuid((String) obj);
    }

    /* JADX INFO: renamed from: lambda$initViews$11$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m117lambda$initViews$11$comzuinotesmainhomeMainActivity(Object obj) {
        this.mainViewModel.queryAllNote();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getEmptyNotePosition() {
        List<Note> list = this.mDataSets;
        if (list != null && list.size() >= 1) {
            for (int i = 0; i < this.mDataSets.size(); i++) {
                if (isNoteEmpty(this.mDataSets.get(i))) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void resetFloatPosition(View view) {
        if (NoteMode.PEN == this.mPreviewFragment.mNoteModeManager.getMode()) {
            Logger.i("view changed ,need refresh floatutil's position");
            this.mPreviewFragment.refreshFloatPosition();
        } else if (NoteMode.T_MODE == this.mPreviewFragment.mNoteModeManager.getMode() && ImeUtilsKt.hasIme(view) && ImeUtilsKt.getImeHeight(view) != 0) {
            this.mPreviewFragment.mNoteModeManager.setCanChangeMode(true);
            this.mPreviewFragment.mNoteModeManager.setMode(NoteMode.EDIT);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    public MainViewModel getMainViewModel() {
        return this.mainViewModel;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Logger.d("onNewIntent");
        PowerManager powerManager = (PowerManager) ApplicationContext.context.getSystemService("power");
        if (powerManager != null) {
            setOnScreenFlag(!powerManager.isInteractive());
        }
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null && previewFragment.mNoteModeManager != null && !"android.intent.action.MAIN".equals(intent.getAction()) && this.mPreviewFragment.modeNeedSave()) {
            this.mPreviewFragment.mainSaveData(false);
        }
        this.intent = intent;
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        Logger.d("intent: " + intent);
        if (intent == null) {
            return;
        }
        syncStyluspenData();
        if ("android.intent.action.MAIN".equals(intent.getAction())) {
            this.mainViewModel.queryAllNote();
            return;
        }
        if ("android.intent.action.VIEW".equals(intent.getAction())) {
            this.mPreviewFragment.isNeedCursorVisible = true;
        }
        this.isUpdateListToNote = true;
        this.uuid = intent.getStringExtra(Note.Columns.UUID);
        this.isFromWidget = intent.getBooleanExtra(NotesListWidgetDeal.FLAG_FROM_WIDGET, false);
        this.isFormVoiceNoteShort = intent.getExtras() != null && "voiceNotes".equals(intent.getExtras().getString(Constants.SHORTCUT_VOICE_KEY));
        if (!TextUtils.isEmpty(this.uuid)) {
            if (this.isFromWidget) {
                List<Note> list = this.mDataSets;
                if (list == null || list.isEmpty()) {
                    this.mainViewModel.queryAllNote();
                    return;
                }
                if (StringUtils.isNullOrEmpty(this.uuid)) {
                    return;
                }
                int positionByUuid = getPositionByUuid();
                if (this.mAdapter.getPositionByUuid(this.uuid) > -1) {
                    positionByUuid = this.mAdapter.getPositionByUuid(this.uuid);
                    this.mPreviewFragment.saveData();
                }
                if (positionByUuid > -1) {
                    itemClick(positionByUuid, false);
                }
                this.uuid = null;
                this.isFromWidget = false;
                return;
            }
            updateShowState(2);
            Logger.d("uuid: " + this.uuid);
            this.mPreviewFragment.setDataId(this.mAdapter.getNoteByUuid(this.uuid), false, null);
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = extras.getString(NotesListWidgetDeal.NOTES_FIRST_WIDGET);
            String string2 = extras.getString(NotesListWidgetDeal.NOTES_LIST_WIDGET);
            Logger.d("firstExtrasString: " + string + ";   listExtrasString: " + string2);
            if ((string != null && string.equals(NotesListWidgetDeal.FIRST_ADD_NOTES_ACTION)) || (string2 != null && string2.equals(NotesListWidgetDeal.ADD_NOTES_ACTION))) {
                this.mPreviewFragment.saveData();
                RecyclerAdapter recyclerAdapter = this.mAdapter;
                if (recyclerAdapter != null && recyclerAdapter.isEditMode()) {
                    startActionMode(false);
                }
                newContainer(1);
                MessageDialog messageDialog = this.deleteActionDialog;
                if (messageDialog != null) {
                    messageDialog.dismiss();
                }
            }
        }
        int intExtra = intent.getIntExtra("isScreenOn", 0);
        int intExtra2 = intent.getIntExtra("isFloatWindow", 0);
        boolean booleanExtra = intent.getBooleanExtra("isStylusClick", false);
        Logger.d("isQuickCreate: " + intExtra + "; isFloatWindow: " + intExtra2 + "; isPenClick: " + booleanExtra);
        if (intExtra == 1) {
            if (intExtra2 != 1) {
                this.mPreviewFragment.setInterceptTouchEventIfQuickCreateNewNotes(true);
            }
            MessageDialog messageDialog2 = this.deleteActionDialog;
            if (messageDialog2 != null) {
                messageDialog2.dismiss();
            }
            if (this.isSearching) {
                hideSearchAdapter();
            }
            this.mIsStylusType = booleanExtra;
            updateNoteManagerPenType(booleanExtra);
            this.mPreviewFragment.saveData(false);
            newContainer(3, !booleanExtra);
        }
        String action = intent.getAction();
        String type = intent.getType();
        Logger.d("handleIntent action: " + action + ";  type: " + type);
        if ("android.intent.action.SEND".equals(action) && type != null) {
            removeEmptyNote();
            newContainer(4);
            try {
                Field declaredField = Activity.class.getDeclaredField("mReferrer");
                declaredField.setAccessible(true);
                String str = (String) declaredField.get(this);
                Logger.d("packageName: " + str);
                HashMap map = new HashMap();
                map.put(NoteBigDataEvent.PKG, str);
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO102, map);
                Logger.d("notesBigData zno102 pkgMap: " + map);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
        if (extras == null || !extras.getBoolean(NotesListWidgetDeal.TO_MAIN_FROM_WIDGET, false) || this.mPreviewFragment == null) {
            return;
        }
        try {
            Logger.d("back to main list from widget");
            handleWidgetToMainList();
        } catch (Exception e3) {
            Logger.e("handleWidgetToMainList exception ", e3);
        }
    }

    private void hideSearchAdapter() {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            previewFragment.setKeyboardEnableByMode();
        }
        this.isSearching = false;
        this.mSearchAdapter.isSearchActivity(false);
        ((ActivityMainBinding) this.binding).searchEmptyView.setVisibility(8);
        ((ActivityMainBinding) this.binding).searchEmptyImg.setVisibility(8);
        updateConfigurationUI();
        ContextHelperKt.hideInputMethod(this, ((ActivityMainBinding) this.binding).searchEditView.getWindowToken());
    }

    private void updateShowState(int i) {
        boolean zIsMainShowBothListAndDetail = ScreenUtils.isMainShowBothListAndDetail(this);
        int i2 = getResources().getConfiguration().orientation;
        switch (i) {
            case 0:
                this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
                this.mainViewModel.updateScreenConfiguration(i2);
                if (i2 == 2) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    if (!zIsMainShowBothListAndDetail) {
                        this.mainViewModel.updateIsPortraitListState(false);
                    }
                } else {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    this.mainViewModel.updateIsPortraitListState(false);
                }
                break;
            case 1:
                this.mainViewModel.updateScreenConfiguration(i2);
                if (i2 != 2) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    this.mainViewModel.updateIsPortraitListState(false);
                }
                break;
            case 2:
            case 3:
            case 4:
                this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
                this.mainViewModel.updateScreenConfiguration(i2);
                if (i2 == 2) {
                    this.mainViewModel.updateIsNoteFUllScreen(true);
                    if (!zIsMainShowBothListAndDetail) {
                        this.mainViewModel.updateIsPortraitListState(false);
                    }
                } else {
                    this.mainViewModel.updateIsNoteFUllScreen(true);
                    this.mainViewModel.updateIsPortraitListState(false);
                }
                break;
            case 5:
            case 6:
                this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
                this.mainViewModel.updateScreenConfiguration(i2);
                if (i2 != 2) {
                    if (i2 == 1) {
                        this.mainViewModel.updateIsNoteFUllScreen(false);
                        this.mainViewModel.updateIsPortraitListState(false);
                    }
                } else if (!zIsMainShowBothListAndDetail) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    this.mainViewModel.updateIsPortraitListState(false);
                }
                break;
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
        MainViewModel mainViewModel = (MainViewModel) new ViewModelProvider(this).get(MainViewModel.class);
        this.mainViewModel = mainViewModel;
        mainViewModel.updateIsEditState(false);
        this.mainViewModel.updateIsNoteFUllScreen(false);
        this.mainViewModel.updateScreenConfiguration(getResources().getConfiguration().orientation);
        this.mainViewModel.updateIsMainShowBothListAndDetail(ScreenUtils.isMainShowBothListAndDetail(this));
        this.mainViewModel.updateIsPortraitListState(true);
        startRecord();
        this.mainViewModel.getNotes().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m112lambda$initData$12$comzuinotesmainhomeMainActivity((Triple) obj);
            }
        });
        this.mainViewModel.getSearchNotes().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m113lambda$initData$13$comzuinotesmainhomeMainActivity((List) obj);
            }
        });
        this.mainViewModel.getSyncStatus().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m114lambda$initData$14$comzuinotesmainhomeMainActivity((Integer) obj);
            }
        });
        Intent intent = getIntent();
        this.intent = intent;
        this.isFormVoiceNoteShort = intent.getExtras() != null && "voiceNotes".equals(this.intent.getExtras().getString(Constants.SHORTCUT_VOICE_KEY));
        boolean booleanExtra = this.intent.getBooleanExtra(NotesListWidgetDeal.FLAG_FROM_WIDGET, false);
        this.isFromWidget = booleanExtra;
        if (!booleanExtra) {
            this.mainViewModel.queryAllNote();
        }
        AINotesHelper.aiNoteLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.zui.notes.main.home.MainActivity.7
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                Logger.d("onActivityResult : " + activityResult.getResultCode());
                if (activityResult.getResultCode() == 0) {
                    MainActivity.this.removeEmptyNote();
                    MainActivity.this.mainViewModel.updateIsEditState(false);
                    MainActivity.this.updateConfigurationUI();
                    MainActivity.this.mainViewModel.queryAllNote(false);
                }
            }
        });
        this.guideLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.zui.notes.main.home.MainActivity.8
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                Logger.e("guideLauncher result: " + activityResult.getResultCode());
                if (MainActivity.this.intent == null || !"1".equals(Utils.getStringFromSharedPreferences(Constants.LANDING_PAGE_FLAG, "0"))) {
                    return;
                }
                MainActivity mainActivity = MainActivity.this;
                mainActivity.createNotes(mainActivity.intent);
            }
        });
        this.mModeNight = ModeNightUtils.isModeNight();
        Logger.d("mModeNight: " + this.mModeNight);
        LiveDataBus.getInstance(Constants.CREATE_NOTE_SCREEN_OFF).setValue(null);
        LiveDataBus.getInstance(Constants.CREATE_NOTE_SCREEN_OFF).observeForever(this.noteScreenOffObserver);
    }

    /* JADX INFO: renamed from: lambda$initData$12$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m112lambda$initData$12$comzuinotesmainhomeMainActivity(Triple triple) {
        Note note;
        boolean z;
        Bundle extras;
        if (triple == null) {
            Logger.d("query note result is null");
            return;
        }
        Logger.d("query_note_result ::: uuid = " + ((String) triple.getThird()));
        if (this.mDataSets == null || TextUtils.isEmpty(com.zui.notes.utils.DeviceUtils.getDeleteUuid())) {
            note = null;
        } else {
            note = null;
            for (Note note2 : this.mDataSets) {
                if (TextUtils.equals(note2.getUuid(), com.zui.notes.utils.DeviceUtils.getDeleteUuid())) {
                    note = note2;
                }
            }
        }
        boolean zBooleanValue = ((Boolean) triple.getFirst()).booleanValue();
        this.mDataSets = (List) triple.getSecond();
        Logger.d("deleteUuid :: " + com.zui.notes.utils.DeviceUtils.getDeleteUuid());
        if (!TextUtils.isEmpty(com.zui.notes.utils.DeviceUtils.getDeleteUuid()) && note != null && !this.mDataSets.contains(note) && note.getUuid().equals(this.mAdapter.getSelectNote().getUuid()) && this.mPreviewFragment.hasNoteChanged()) {
            this.mDataSets.add(0, note);
            itemClick(0, false);
        }
        Logger.d("query notes, result size: " + this.mDataSets.size());
        if (this.isFirstEnter) {
            removeEmptyNote();
            this.isFirstEnter = false;
            onDataObtainedCallback ondataobtainedcallback = this.dataObtainedCallback;
            if (ondataobtainedcallback != null) {
                ondataobtainedcallback.dataObtained();
                this.dataObtainedCallback = null;
            }
        }
        boolean z2 = true;
        if (this.isQueryFromCreate) {
            this.isQueryFromCreate = false;
            z = true;
        } else {
            z = false;
        }
        if ("1".equals(Utils.getStringFromSharedPreferences(Constants.LANDING_PAGE_FLAG, "0"))) {
            createNotes(this.intent);
        }
        if (!isDestroyed()) {
            List<Note> list = this.mDataSets;
            if (list != null && list.size() != 0) {
                z2 = false;
            }
            if (!showEmptyView(z2)) {
                this.mAdapter.setDataSet(this.mDataSets);
                if (this.mAdapter.isEditMode()) {
                    onItemSelected(getSelectedCount());
                }
                if (!this.isFromWidget && !this.isSearching) {
                    if (!TextUtils.isEmpty((CharSequence) triple.getThird())) {
                        int positionByUuid = this.mAdapter.getPositionByUuid((String) triple.getThird());
                        if (positionByUuid >= 0) {
                            this.mAdapter.setLastSelectNoteId((String) triple.getThird());
                            this.mAdapter.setmLastSelectPosition(positionByUuid);
                        }
                        Logger.d("select position = " + positionByUuid);
                    }
                    updatePreview(z);
                }
                if (!StringUtils.isNullOrEmpty(this.uuid)) {
                    int positionByUuid2 = getPositionByUuid();
                    if (this.mAdapter.getPositionByUuid(this.uuid) > -1 && this.isFromWidget) {
                        positionByUuid2 = this.mAdapter.getPositionByUuid(this.uuid);
                        this.mPreviewFragment.saveData();
                    }
                    if (positionByUuid2 > -1) {
                        itemClick(positionByUuid2, false);
                    } else if (this.isFromWidget) {
                        itemClick(0, false);
                    }
                    this.uuid = null;
                    this.isFromWidget = false;
                }
                Intent intent = this.intent;
                if (intent == null || !zBooleanValue || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string = extras.getString(Constants.SHORTCUT_VOICE_KEY);
                if ("voiceNotes".equals(string) && this.isAudio) {
                    setRecordPermission();
                }
                if (string == null || !"voiceNotes".equals(string)) {
                    return;
                }
                this.intent = null;
                return;
            }
            List<Note> list2 = this.mDataSets;
            if (list2 == null || list2.size() != 0) {
                return;
            }
            initPreview();
            return;
        }
        Logger.w("activity is Destroyed");
    }

    /* JADX INFO: renamed from: lambda$initData$13$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m113lambda$initData$13$comzuinotesmainhomeMainActivity(List list) {
        updateViewByResult(list == null || list.size() == 0);
        this.mSearchAdapter.setDataSet(list);
    }

    /* JADX INFO: renamed from: lambda$initData$14$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m114lambda$initData$14$comzuinotesmainhomeMainActivity(Integer num) {
        Logger.d("syncStatus:" + num);
        if (num.intValue() != SyncStatus.SYNC_SWITCH_ON.getCode()) {
            ((ActivityMainBinding) this.binding).cloudServiceJump.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createNotes(Intent intent) {
        Logger.d("createNotes.....");
        if (intent == null || intent.getIntExtra(INTENT_DONE_FLAG, 0) == 1) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (this.mDataSets.size() != 0) {
            Note note = this.mDataSets.get(0);
            if (note.getData() == null) {
                return;
            }
            if (note.getData().isEmpty() && (extras == null || !"voiceNotes".equals(extras.getString(Constants.SHORTCUT_VOICE_KEY)))) {
                return;
            }
        }
        if (extras != null) {
            String string = extras.getString(Constants.SHORTCUT_VOICE_KEY);
            String string2 = extras.getString(Constants.SHORTCUT_CREATE_NEW_KEY);
            Logger.d("newNotes: " + string2 + ";  voiceNotes: " + string);
            if ("voiceNotes".equals(string)) {
                Logger.d("createVoiceNotes...");
                this.isAudio = true;
                if (!this.mDataSets.isEmpty() && this.mDataSets.get(0) != null && isNoteEmpty(this.mDataSets.get(0))) {
                    removeEmptyNote();
                }
                newContainer(6);
            } else if ("createNewNotes".equals(string2)) {
                Logger.d("createNewNotes...");
                newContainer(5);
            }
            if (intent != null) {
                intent.putExtra(INTENT_DONE_FLAG, 1);
            }
        }
    }

    private void updateLeftList(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 8) {
                    ((ActivityMainBinding) this.binding).searchLayout.setVisibility(0);
                }
                if (((ActivityMainBinding) this.binding).leftLayout.getVisibility() == 0) {
                    ((ActivityMainBinding) this.binding).leftLayout.setVisibility(8);
                }
            } else {
                if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
                    ((ActivityMainBinding) this.binding).searchLayout.setVisibility(8);
                }
                if (((ActivityMainBinding) this.binding).leftLayout.getVisibility() == 8) {
                    ((ActivityMainBinding) this.binding).leftLayout.setVisibility(0);
                }
            }
            ((ActivityMainBinding) this.binding).searchLayout.setVisibility(z2 ? 0 : 8);
            ((ActivityMainBinding) this.binding).searchEditView.setFocusable(z2);
            ((ActivityMainBinding) this.binding).searchEditView.setFocusableInTouchMode(z2);
            ((ActivityMainBinding) this.binding).searchEditView.setCursorVisible(z2);
            ((ActivityMainBinding) this.binding).leftLayout.setVisibility(z2 ? 8 : 0);
            return;
        }
        if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
            ((ActivityMainBinding) this.binding).searchLayout.setVisibility(8);
        }
        if (((ActivityMainBinding) this.binding).leftLayout.getVisibility() == 0) {
            ((ActivityMainBinding) this.binding).leftLayout.setVisibility(8);
        }
        List<Note> list = this.mDataSets;
        if (list == null || list.size() == 0) {
            this.mPreviewFragment.emptyPreview(false);
        }
    }

    private void setRecordPermission() {
        if (!PermissionLauncher.INSTANCE.isPermissionsGranted(this, PermissionLauncher.INSTANCE.getPermissionsRecordAudio())) {
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsRecordAudio(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda37
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    this.f$0.m133lambda$setRecordPermission$15$comzuinotesmainhomeMainActivity((PermissionLauncher.Result) obj);
                }
            });
        } else if (!DeviceUtils.isRegionRow() && ConfigManager.getInstance(this).getCtaDialogShow() != 2) {
            this.mPreviewFragment.showNetworkPremissionDialog();
        } else {
            this.mPreviewFragment.startVoiceRecord();
        }
    }

    /* JADX INFO: renamed from: lambda$setRecordPermission$15$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m133lambda$setRecordPermission$15$comzuinotesmainhomeMainActivity(PermissionLauncher.Result result) {
        Logger.d("request permission");
        if (result.isGrantedAll()) {
            if (!DeviceUtils.isRegionRow() && ConfigManager.getInstance(this).getCtaDialogShow() != 2) {
                this.mPreviewFragment.showNetworkPremissionDialog();
                return;
            } else {
                this.mPreviewFragment.startVoiceRecord();
                return;
            }
        }
        Utils.showToast(this, getString(R.string.voice_record_permission_denied));
    }

    private void setNotificationPermission() {
        if (MemoAppDataUtils.INSTANCE.isStyluspenExists(this) && MemoAppDataUtils.INSTANCE.isNeedDataImport() && MemoAppDataUtils.INSTANCE.isPrimaryUser(this) && ScreenUtils.isPad(this)) {
            Logger.i("setNotificationPermission");
            if (PermissionLauncher.INSTANCE.isPermissionsGranted(this, PermissionLauncher.INSTANCE.getPermissionsNotification())) {
                return;
            }
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsNotification(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda1
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    MainActivity.lambda$setNotificationPermission$16((PermissionLauncher.Result) obj);
                }
            });
        }
    }

    private void startRecord() {
        this.mainViewModel.getInsertNote().observe(this, new Observer() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m135lambda$startRecord$17$comzuinotesmainhomeMainActivity((Pair) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$startRecord$17$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m135lambda$startRecord$17$comzuinotesmainhomeMainActivity(Pair pair) {
        PreviewFragment previewFragment;
        Logger.d("insert note result: " + pair);
        if (pair != null) {
            int iIntValue = ((Integer) pair.getFirst()).intValue();
            Note note = (Note) pair.getSecond();
            if (note == null || TextUtils.isEmpty(note.getUuid()) || (previewFragment = this.mPreviewFragment) == null) {
                return;
            }
            previewFragment.mNoteModeManager.setStylusPenType(this.mIsStylusType);
            Intent intent = this.intent;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                Logger.d("intent: " + this.intent + "; bundle: " + extras);
                this.mPreviewFragment.setIntentFromShare(this.intent);
                this.mPreviewFragment.setDataId(note, true, null);
                if (extras != null) {
                    String string = extras.getString("fromCamera");
                    Logger.d("fromCamera: " + string);
                    if ("show".equals(string)) {
                        this.mPreviewFragment.saveData();
                        this.mPreviewFragment.mNoteModeManager.setMode(NoteMode.SHOW);
                    }
                }
                Intent intent2 = this.intent;
                if (intent2 != null && "android.intent.action.SEND".equals(intent2.getAction())) {
                    this.intent = null;
                }
            } else {
                this.mPreviewFragment.setDataId(note, true, null);
            }
            Logger.d("isFormVoiceNoteShort: " + this.isFormVoiceNoteShort);
            this.isQueryFromCreate = true;
            this.mainViewModel.queryAllNote(this.isFormVoiceNoteShort, note.getUuid());
            updateShowState(iIntValue);
        }
    }

    public int getDataCount() {
        List<Note> list = this.mDataSets;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOriginPos() {
        Logger.d("origin position is ::" + this.originPosition);
        ((ActivityMainBinding) this.binding).notesList.scrollToPosition(this.originPosition);
    }

    private int getPositionByUuid() {
        int i = -1;
        for (int i2 = 0; i2 < this.mDataSets.size(); i2++) {
            String str = this.uuid;
            if (str != null && str.equals(this.mDataSets.get(i2).getUuid())) {
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void searchItemClick(int i) {
        List<Note> list;
        if (i < this.mSearchAdapter.getItemCount()) {
            Note item = this.mSearchAdapter.getItem(i);
            if (item == null) {
                Logger.e("itemClick, note is null, position: " + i);
                return;
            }
            PreviewFragment previewFragment = this.mPreviewFragment;
            if (previewFragment != null && previewFragment.mNoteModeManager != null) {
                this.mPreviewFragment.mNoteModeManager.setStylusPenType(this.mIsStylusType);
                if (this.mPreviewFragment.mNoteModeManager.getMode() != NoteMode.SHOW && (list = this.mDataSets) != null && list.size() > 0) {
                    this.mDataSets.get(0);
                    if (hasEmptyNote(-1)) {
                        removeEmptyNote();
                    } else {
                        this.mPreviewFragment.mainSaveData();
                    }
                }
            }
            this.mSearchAdapter.setSelectItem(i);
            boolean zIsMainShowBothListAndDetail = ScreenUtils.isMainShowBothListAndDetail(this);
            this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
            int i2 = getResources().getConfiguration().orientation;
            this.mainViewModel.updateScreenConfiguration(i2);
            if (i2 != 2 || !zIsMainShowBothListAndDetail) {
                this.mainViewModel.updateIsNoteFUllScreen(false);
                this.mainViewModel.updateIsPortraitListState(false);
            }
            updatePreview(item, NoteMode.SHOW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void itemClick(int i, boolean z) {
        if (i < this.mAdapter.getItemCount()) {
            Note item = this.mAdapter.getItem(i);
            if (item == null) {
                Logger.e("itemClick, note is null, position: " + i);
                return;
            }
            if (!this.mAdapter.isEditMode()) {
                this.mAdapter.setSelectItem(i);
                Note item2 = this.mAdapter.getItem(i);
                if (item2 == null) {
                    Logger.e("itemClick, currentNote is null, position: " + i);
                    return;
                }
                boolean zEquals = "[]".equals(item2.getData());
                boolean zEquals2 = "".equals(item2.getPlain().replaceAll(Constants.NLINE_CHAR, "").replaceAll("%%", ""));
                if ((item2.isAiNoteType() || (!TextUtils.isEmpty(item2.getData()) && (!zEquals || !zEquals2))) && this.mDataSets.size() > 0) {
                    Note note = this.mDataSets.get(0);
                    if (hasEmptyNote(-1)) {
                        removeEmptyNote();
                    } else if (z && TextUtils.isEmpty(note.getTitle())) {
                        this.mPreviewFragment.mainSaveData();
                    }
                }
                if (getResources().getConfiguration().orientation == 1) {
                    if (item.isAiNoteType()) {
                        AINotesHelper.startAINotesWithID(this, item.getUuid());
                        return;
                    } else {
                        PreviewFragment previewFragment = this.mPreviewFragment;
                        if (previewFragment != null) {
                            previewFragment.setRefreshNoteWhenSelect(true);
                        }
                    }
                }
                boolean zIsMainShowBothListAndDetail = ScreenUtils.isMainShowBothListAndDetail(this);
                this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
                int i2 = getResources().getConfiguration().orientation;
                this.mainViewModel.updateScreenConfiguration(i2);
                if (i2 == 2) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    if (!zIsMainShowBothListAndDetail) {
                        this.mainViewModel.updateIsPortraitListState(false);
                    }
                } else if (i2 == 1) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    this.mainViewModel.updateIsPortraitListState(false);
                }
                if (!zEquals || !zEquals2) {
                    updatePreview(item, z ? NoteMode.EDIT : NoteMode.SHOW);
                }
            } else {
                if (this.mAdapter.mSelectedItems.contains(item) || item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    this.mAdapter.mSelectedItems.remove(item);
                } else if (item.getAiNoteStatus() != AINotesHelper.AI_NOTES_IS_RECORDING) {
                    this.mAdapter.mSelectedItems.add(item);
                }
                onItemSelected(getSelectedCount());
            }
            if (z) {
                DragChangeFragmentState.changeNoteWithDrag();
            }
            this.mAdapter.notifyDataSetChanged();
            ((ActivityMainBinding) this.binding).notesList.scrollToPosition(i);
        }
    }

    private boolean isUpdatePreview() {
        if (DeviceUtils.isPCMode() && DeviceUtils.isOrientationLand(this)) {
            return true;
        }
        if (DeviceUtils.isPhone() && DeviceUtils.isOrientationLand(this) && !isInMultiWindowMode()) {
            return true;
        }
        return DeviceUtils.isPad() && DeviceUtils.isOrientationLand(this);
    }

    private void showVoiceReminder(boolean z) {
        if (!Utils.getStringFromSharedPreferences(SHOW_VOICE_REMINDER_FLAG, SHOW_VOICE_REMINDER).equals(SHOW_VOICE_REMINDER) || ((ActivityMainBinding) this.binding).btnAddNote.getVisibility() != 0 || this.mAdapter.isEditMode() || !z || com.zui.notes.utils.DeviceUtils.isRegionRow()) {
            ((ActivityMainBinding) this.binding).tvVoiceReminder.setVisibility(8);
            return;
        }
        ((ActivityMainBinding) this.binding).tvVoiceReminder.setVisibility(0);
        CountDownTimer countDownTimerVoiceReminderTimer = TimeUtils.voiceReminderTimer(((ActivityMainBinding) this.binding).tvVoiceReminder);
        this.voiceReminderTimer = countDownTimerVoiceReminderTimer;
        countDownTimerVoiceReminderTimer.start();
    }

    private void updatePreview(Note note, NoteMode noteMode) {
        if (this.mPreviewFragment == null || !antiShake(this.mAdapter.getPositionByUuid(note.getUuid()))) {
            return;
        }
        if (!TextUtils.isEmpty(com.zui.notes.utils.DeviceUtils.getDeleteUuid())) {
            PreviewFragment previewFragment = this.mPreviewFragment;
            previewFragment.setDataId(note, false, previewFragment.mNoteModeManager.getMode());
        } else {
            this.mPreviewFragment.mNoteModeManager.setMode(noteMode);
            this.mPreviewFragment.setDataId(note, false, noteMode);
        }
    }

    private void updatePreview() {
        updatePreview(false);
    }

    private void updatePreview(boolean z) {
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        if (recyclerAdapter == null || this.mPreviewFragment == null) {
            return;
        }
        if (recyclerAdapter.getItemCount() <= 0) {
            this.mPreviewFragment.showEmpty(true);
            TextView textView = this.mTitle;
            if (textView != null) {
                textView.setTextSize(this.mDefaultTitleSize);
            }
            ViewGroup.LayoutParams layoutParams = ((ActivityMainBinding) this.binding).titleLayout.getLayoutParams();
            layoutParams.height = (int) this.mDefaultBarSize;
            ((ActivityMainBinding) this.binding).titleLayout.setLayoutParams(layoutParams);
            List<Note> list = this.mDataSets;
            if (list == null || list.size() != 0) {
                return;
            }
            initPreview();
            return;
        }
        Note selectNote = this.mAdapter.getSelectNote();
        if (selectNote != null) {
            Logger.d("updateView position:" + this.mAdapter.getPositionByUuid(selectNote.getUuid()));
            ((ActivityMainBinding) this.binding).notesList.scrollToPosition(this.mAdapter.getPositionByUuid(selectNote.getUuid()));
            if (z) {
                return;
            }
            this.mPreviewFragment.setDataId(selectNote, false, null);
        }
    }

    private void initPreview() {
        if (this.mPreviewFragment == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.pre_container);
            if (fragmentFindFragmentById instanceof PreviewFragment) {
                this.mPreviewFragment = (PreviewFragment) fragmentFindFragmentById;
            } else {
                PreviewFragment previewFragment = new PreviewFragment();
                this.mPreviewFragment = previewFragment;
                previewFragment.onCustomViewEmpty(this);
                fragmentTransactionBeginTransaction.add(R.id.pre_container, this.mPreviewFragment, "");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.mPreviewFragment.setOnDropFinishListener(new PreviewFragment.OnDropFinishListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda16
                    @Override // com.zui.notes.main.home.PreviewFragment.OnDropFinishListener
                    public final void onDropFinish(Note note) {
                        this.f$0.m115lambda$initPreview$18$comzuinotesmainhomeMainActivity(note);
                    }
                });
            }
            this.mPreviewFragment.setOnStopVoice(this);
        }
        setRecyclerViewDrop(this, ((ActivityMainBinding) this.binding).recyclerLayout);
    }

    /* JADX INFO: renamed from: lambda$initPreview$18$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m115lambda$initPreview$18$comzuinotesmainhomeMainActivity(Note note) {
        if (!DeviceUtils.isOrientationLand(this) || ((ActivityMainBinding) this.binding).notesList.getChildCount() <= 0) {
            return;
        }
        ((ActivityMainBinding) this.binding).notesList.scrollToPosition(0);
    }

    private void initCloudService() {
        ((ActivityMainBinding) this.binding).cloudServiceJump.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCloudServiceJumpView() {
        if (!this.account.isLogin(this) || this.cloudService.isAutoSyncOn()) {
            ((ActivityMainBinding) this.binding).cloudServiceJump.setVisibility(8);
        } else {
            this.mainViewModel.getSyncStatus(this, this.cloudService);
        }
    }

    private void doSync() {
        Logger.d("initSync ");
        this.mLoadDataService.execute(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m106lambda$doSync$20$comzuinotesmainhomeMainActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$doSync$20$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m106lambda$doSync$20$comzuinotesmainhomeMainActivity() {
        runOnUiThread(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m105lambda$doSync$19$comzuinotesmainhomeMainActivity();
            }
        });
        if (this.dataSync.isSync()) {
            return;
        }
        this.dataSync.autoSync();
    }

    /* JADX INFO: renamed from: lambda$doSync$19$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m105lambda$doSync$19$comzuinotesmainhomeMainActivity() {
        if (!isDestroyed()) {
            showLoginDialog();
            this.dataSync.showServerFullDialog(this, true);
        } else {
            Logger.w("activity is Destroyed");
        }
    }

    private boolean showEmptyView(boolean z) {
        ((ActivityMainBinding) this.binding).notesList.setVisibility(z ? 8 : 0);
        ((ActivityMainBinding) this.binding).mainEmptyView.setVisibility(z ? 0 : 8);
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setVisibility(z ? 8 : 0);
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSearchMenu.setEnabled(!z);
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            previewFragment.showEmpty(z);
        }
        AnimationDrawable animationDrawable = this.mAnimationDrawable;
        if (animationDrawable != null && z) {
            animationDrawable.start();
        }
        updateMainTitleVisible();
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSelectedCount() {
        return this.mAdapter.mSelectedItems.size();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.clear();
        Logger.i("onSaveInstanceState......");
        this.isAudio = false;
        bundle.putBoolean(EDIT_MODE, this.mAdapter.isEditMode());
        if (this.mAdapter.isEditMode()) {
            bundle.putParcelableArrayList(SELECTED_LIST_ITEMS, new ArrayList<>(this.mAdapter.mSelectedItems));
        }
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            boolean zIsImportPic = previewFragment.isImportPic();
            this.mPreviewFragment.saveData(false);
            Logger.d("importPic: " + zIsImportPic + "; isVoicing: " + this.mPreviewFragment.isVoicing);
            if (!zIsImportPic && !this.mPreviewFragment.isVoicing) {
                this.mPreviewFragment.mNoteModeManager.setMode(this.mPreviewFragment.mNoteModeManager.getMode());
            }
            this.mPreviewFragment.setImportPic(false);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        Logger.i("onRestoreInstanceState");
        this.isAudio = false;
        boolean z = bundle.getBoolean(EDIT_MODE);
        startActionMode(z);
        if (z) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(SELECTED_LIST_ITEMS);
            if (parcelableArrayList != null) {
                this.mAdapter.mSelectedItems.clear();
                this.mAdapter.mSelectedItems.addAll(parcelableArrayList);
            }
            this.mAdapter.notifyDataSetChanged();
            onItemSelected(getSelectedCount());
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onItemSelected(int i) {
        ((ActivityMainBinding) this.binding).editBarLayout.tvEditTitle.setText(String.format(getResources().getString(R.string.selected_some), Integer.valueOf(i)));
        if (i == 1) {
            ((ActivityMainBinding) this.binding).editBarLayout.tvEditTitle.setText(String.format(getResources().getString(R.string.selected_some), Integer.valueOf(i)));
        }
        if (i > 0) {
            ((ActivityMainBinding) this.binding).rlBottomDelete.setClickable(true);
            ((ActivityMainBinding) this.binding).tvBottomDelete.setTextColor(ApplicationContext.context.getResources().getColor(R.color.tv_bottom_delete_text_color));
        } else {
            ((ActivityMainBinding) this.binding).rlBottomDelete.setClickable(false);
            ((ActivityMainBinding) this.binding).tvBottomDelete.setTextColor(ApplicationContext.context.getResources().getColor(R.color.tv_bottom_delete_text_color_disable));
            ((ActivityMainBinding) this.binding).editBarLayout.tvEditTitle.setText(getResources().getString(R.string.choose_item));
        }
        if (i == this.mAdapter.getItemCount()) {
            ((ActivityMainBinding) this.binding).editBarLayout.tvSelectAll.setText(getResources().getString(R.string.deselect));
        } else {
            ((ActivityMainBinding) this.binding).editBarLayout.tvSelectAll.setText(getResources().getString(R.string.select_all));
        }
        this.mAdapter.notifyDataSetChanged();
    }

    private void selectAll() {
        this.mAdapter.mSelectedItems.clear();
        int itemCount = this.mAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (this.mAdapter.getItem(i) != null && this.mAdapter.getItem(i).getAiNoteStatus() != AINotesHelper.AI_NOTES_IS_RECORDING) {
                this.mAdapter.mSelectedItems.add(this.mAdapter.getItem(i));
            }
        }
    }

    private void deSelectAll() {
        this.mAdapter.mSelectedItems.clear();
    }

    private void goToSettingActivity() {
        MessageDialog.Builder builder;
        Logger.d("goToSettingActivity");
        final ConfigManager configManager = new ConfigManager(this);
        if (configManager.getCtaDialogShow() != 2) {
            if (ModeNightUtils.isModeNight()) {
                builder = new MessageDialog.Builder(this, R.style.Theme_Zui_MessageDialog_Dark);
            } else {
                builder = new MessageDialog.Builder(this);
            }
            builder.setMessageDialogType(0).setCancelable(false).setTitle(R.string.permission_group_1_title_2).setMessage(R.string.permission_group_1_text_2).setPositiveButton(R.string.permissionAgree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m107lambda$goToSettingActivity$21$comzuinotesmainhomeMainActivity(configManager, dialogInterface, i);
                }
            }).setNegativeButton(R.string.permissionDisagree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda32
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MainActivity.lambda$goToSettingActivity$22(dialogInterface, i);
                }
            });
            this.mAccessNetDialog = builder.show();
            builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.home.MainActivity.9
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getAction() != 4) {
                        return false;
                    }
                    MainActivity.this.mAccessNetDialog.dismiss();
                    return false;
                }
            });
            return;
        }
        ARouter.getInstance().build(ARouterPath.SETTINGS_HOME).navigation();
    }

    /* JADX INFO: renamed from: lambda$goToSettingActivity$21$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m107lambda$goToSettingActivity$21$comzuinotesmainhomeMainActivity(ConfigManager configManager, DialogInterface dialogInterface, int i) {
        acceptCta(configManager);
        ARouter.getInstance().build(ARouterPath.SETTINGS_HOME).navigation();
    }

    private void newContainer(int i) {
        if (i == 6) {
            newContainer(i, false);
        } else {
            newContainer(i, true);
        }
        Logger.d("Create note by insertType: " + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void newContainer(final int i, boolean z) {
        if (!this.isFirstEnter) {
            Logger.d("createNewContainer");
            if (FastClickUtil.isFastClickAddNote()) {
                return;
            }
            if (hasEmptyNote(i) && isPreviewFragmentEmpty()) {
                Logger.d("no need create new Note");
                PreviewFragment previewFragment = this.mPreviewFragment;
                if (previewFragment == null || previewFragment.mNoteModeManager == null || this.mIsStylusType == this.mPreviewFragment.mNoteModeManager.getStylusPenType()) {
                    return;
                }
                this.mPreviewFragment.mNoteModeManager.setStylusPenType(this.mIsStylusType);
                return;
            }
            PreviewFragment previewFragment2 = this.mPreviewFragment;
            if (previewFragment2 != null && previewFragment2.mNoteModeManager == null) {
                this.mPreviewFragment.mNoteModeManager = new NoteModeManager();
                this.mPreviewFragment.mNoteModeManager.setMode(NoteMode.EDIT);
            }
            PreviewFragment previewFragment3 = this.mPreviewFragment;
            if (previewFragment3 != null) {
                previewFragment3.isNeedCursorVisible = z;
            }
            if (i == 6) {
                getWindow().addFlags(131072);
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((ActivityMainBinding) this.binding).notesList.getLayoutManager();
            if (staggeredGridLayoutManager != null && staggeredGridLayoutManager.findFirstVisibleItemPositions(null) != null) {
                this.originPosition = staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0];
            }
            this.mainViewModel.insertNote(new Note(true), i);
            return;
        }
        if (this.dataObtainedCallback == null) {
            this.dataObtainedCallback = new onDataObtainedCallback() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda15
                @Override // com.zui.notes.main.home.MainActivity.onDataObtainedCallback
                public final void dataObtained() {
                    this.f$0.m120lambda$newContainer$23$comzuinotesmainhomeMainActivity(i);
                }
            };
        }
    }

    /* JADX INFO: renamed from: lambda$newContainer$23$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m120lambda$newContainer$23$comzuinotesmainhomeMainActivity(int i) {
        Logger.i("newContainer dataObtainedCallback");
        newContainer(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPreviewFragmentEmpty() {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment == null) {
            return true;
        }
        return !previewFragment.isPreviewNotEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasEmptyNote(int i) {
        List<Note> list = this.mDataSets;
        if (list == null) {
            return false;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            Note note = this.mDataSets.get(size);
            if (isNoteEmpty(note)) {
                PreviewFragment previewFragment = this.mPreviewFragment;
                if (previewFragment != null && i >= 0) {
                    previewFragment.setDataId(note, true, null);
                    updateShowState(i);
                }
                Logger.i("has EmptyNote::: " + note.getUuid());
                return true;
            }
        }
        return false;
    }

    private boolean isNoteEmpty(Note note) {
        boolean z = !note.isAiNoteType() && (TextUtils.isEmpty(note.getData()) || "[]".equals(note.getData()) || ("".equals(note.getPlain().replaceAll(Constants.NLINE_CHAR, "").replaceAll("%%", "")) && this.isCustomViewEmpty)) && TextUtils.isEmpty(note.getTitle()) && note.getInkFiles().isEmpty() && note.getImgFiles().isEmpty() && note.getVoiceFiles().isEmpty();
        if (z) {
            Logger.w("isNoteEmpty true uuid " + note.getUuid() + "isCustomViewEmpty " + this.isCustomViewEmpty);
        }
        return z;
    }

    public void removeEmptyNote() {
        removeEmptyNote(false, false);
    }

    public void removeEmptyNote(boolean z, boolean z2) {
        Logger.i("removeEmptyNote");
        if (this.mDataSets == null) {
            return;
        }
        HashSet<Note> hashSet = new HashSet<>();
        for (int size = this.mDataSets.size() - 1; size >= 0; size--) {
            Note note = this.mDataSets.get(size);
            if (isNoteEmpty(note)) {
                this.mDataSets.remove(note);
                Logger.i("remove note, uuid: " + note.getUuid());
                hashSet.add(note);
            }
        }
        deleteItems(hashSet, false, z, z2);
        this.mAdapter.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (FastClickUtil.isFastClick()) {
            Logger.d("click button too frequent,discard this operation");
            return;
        }
        int id = view.getId();
        if (id == R.id.cloud_service_jump) {
            CloudServiceHelper.jumpToCloudService(getApplicationContext());
            return;
        }
        if (id == R.id.imv_setting) {
            if (this.mAdapter.isEditMode()) {
                startActionMode(false);
            }
            if (DeviceUtils.isRegionRow()) {
                ARouter.getInstance().build(ARouterPath.SETTINGS_HOME).navigation();
            } else {
                goToSettingActivity();
            }
            homeClickOperation(new HashMap<>(), "3");
            return;
        }
        if (id == R.id.iv_cancel_edit) {
            startActionMode(false);
            updatePreview();
            updateMainTitleVisible();
            return;
        }
        if (id == R.id.iv_search_menu) {
            clearHideKeyboardFlag();
            saveDataInSearch();
            this.isSearching = true;
            this.mSearchAdapter.setDataSet(null);
            ((ActivityMainBinding) this.binding).searchEditView.post(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m121lambda$onClick$24$comzuinotesmainhomeMainActivity();
                }
            });
            this.mSearchAdapter.isSearchActivity(true);
            this.mSearchAdapter.setCanSwipe(false);
            updateLeftList(true, this.isSearching);
            ((ActivityMainBinding) this.binding).searchEditView.requestFocus();
            ((ActivityMainBinding) this.binding).searchEditView.post(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m122lambda$onClick$25$comzuinotesmainhomeMainActivity();
                }
            });
            homeClickOperation(new HashMap<>(), "2");
            return;
        }
        if (id == R.id.iv_switch_menu) {
            switchLayoutManager();
            return;
        }
        if (id == R.id.rl_bottom_delete) {
            int size = this.mAdapter.mSelectedItems.size();
            String string = getResources().getString(R.string.confirm_delete_file);
            if (size > 1) {
                string = getResources().getString(R.string.confirm_delete_items, Integer.valueOf(size));
            }
            this.deleteType = "1";
            showDeleteDialog(string, "1");
            return;
        }
        if (id == R.id.tv_select_all) {
            if (getSelectedCount() == this.mAdapter.getItemCount()) {
                deSelectAll();
            } else {
                selectAll();
            }
            onItemSelected(getSelectedCount());
            return;
        }
        if (id == R.id.search_cancel) {
            hideSearchAdapter();
        } else if (id == R.id.search_clear) {
            ((ActivityMainBinding) this.binding).searchEditView.post(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m123lambda$onClick$26$comzuinotesmainhomeMainActivity();
                }
            });
        } else {
            Logger.e("found an unknowed id");
        }
    }

    /* JADX INFO: renamed from: lambda$onClick$24$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m121lambda$onClick$24$comzuinotesmainhomeMainActivity() {
        ((ActivityMainBinding) this.binding).searchEditView.setText("");
    }

    /* JADX INFO: renamed from: lambda$onClick$25$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m122lambda$onClick$25$comzuinotesmainhomeMainActivity() {
        ContextHelperKt.showInputMethod(this, ((ActivityMainBinding) this.binding).searchEditView);
    }

    /* JADX INFO: renamed from: lambda$onClick$26$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m123lambda$onClick$26$comzuinotesmainhomeMainActivity() {
        ((ActivityMainBinding) this.binding).searchEditView.setText("");
    }

    private void clearHideKeyboardFlag() {
        getWindow().clearFlags(131072);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.mPreviewFragment.setInterceptTouchEventIfQuickCreateNewNotes(false);
        }
        this.mPreviewFragment.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.mPreviewFragment.dispatchKeyEvent(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    private void switchLayoutManager() {
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        if (recyclerAdapter == null) {
            return;
        }
        ((ActivityMainBinding) this.binding).notesList.setAdapter(null);
        if (recyclerAdapter.mIsLinearManager) {
            Utils.save2SharedPreferences(RECYCLER_VIEW_LAYOUT_MANAGER, STAGGERED_GRID_LAYOUT_MANAGER);
            setLayoutManager(STAGGERED_GRID_LAYOUT_MANAGER);
            ((ActivityMainBinding) this.binding).notesList.setAdapter(this.mAdapter);
            homeClickOperation(new HashMap<>(), NoteBigDataEvent.EIGHT);
            return;
        }
        Utils.save2SharedPreferences(RECYCLER_VIEW_LAYOUT_MANAGER, LINEAR_LAYOUT_MANAGER);
        setLayoutManager(LINEAR_LAYOUT_MANAGER);
        ((ActivityMainBinding) this.binding).notesList.setAdapter(this.mAdapter);
        homeClickOperation(new HashMap<>(), NoteBigDataEvent.SEVEN);
    }

    private void setLayoutManager(String str) {
        if (str.equals(LINEAR_LAYOUT_MANAGER)) {
            ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.list_staggered_icon));
            ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setContentDescription(getResources().getString(R.string.cvaa_swich_menu_to_intert));
            this.mAdapter.setLayoutManager(true);
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(1, 1);
            staggeredGridLayoutManager.setGapStrategy(0);
            ((ActivityMainBinding) this.binding).notesList.setLayoutManager(staggeredGridLayoutManager);
            ((ActivityMainBinding) this.binding).notesList.removeItemDecoration(this.gridItemDecoration);
            return;
        }
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.list_linear_icon));
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setContentDescription(getResources().getString(R.string.cvaa_swich_menu_to_list));
        this.mAdapter.setLayoutManager(false);
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = new StaggeredGridLayoutManager(2, 1);
        this.layoutManager2 = staggeredGridLayoutManager2;
        staggeredGridLayoutManager2.setGapStrategy(0);
        ((ActivityMainBinding) this.binding).notesList.setLayoutManager(this.layoutManager2);
        if (!this.mAdapter.hasStableIds()) {
            this.mAdapter.setHasStableIds(true);
        }
        ((ActivityMainBinding) this.binding).notesList.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.zui.notes.main.home.MainActivity.10
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                int[] iArr = new int[2];
                MainActivity.this.layoutManager2.findFirstCompletelyVisibleItemPositions(iArr);
                if (i != 0) {
                    return;
                }
                if (iArr[0] == 1 || iArr[1] == 1) {
                    MainActivity.this.layoutManager2.invalidateSpanAssignments();
                }
            }
        });
        ((ActivityMainBinding) this.binding).notesList.addItemDecoration(this.gridItemDecoration);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        Button button;
        super.onMultiWindowModeChanged(z);
        if (!z && DeviceUtils.isOrientationLand(this) && (button = ((ActivityMainBinding) this.binding).btnAddNote) != null) {
            button.setVisibility(this.mAdapter.isEditMode() ? 8 : 0);
        }
        if (z) {
            return;
        }
        Logger.d("isInMultiWindowMode " + z);
        if (this.isSearching) {
            ((ActivityMainBinding) this.binding).searchEditView.requestFocus();
            ContextHelperKt.showInputMethod(this, ((ActivityMainBinding) this.binding).searchEditView);
        }
    }

    public class HomeReceiver extends BroadcastReceiver {
        public HomeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra(Constants.SYSTEM_DIALOG_REASON_KEY);
                if (Constants.HOME_KEY.equals(stringExtra) || Constants.RECENT_KEY.equals(stringExtra)) {
                    Logger.d("MainActivity -> HomeReceiver onReceive::press home or recents");
                    MainActivity.this.mPreviewFragment.stopVoice();
                    return;
                }
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                Logger.d("MainActivity -> HomeReceiver onReceive::screen off");
                MainActivity.this.mPreviewFragment.stopVoice();
            }
        }
    }

    public class NotesPcModeReceiver extends BroadcastReceiver {
        public NotesPcModeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Logger.w("NotesPcModeReceiver -> " + action);
            if (action.equals(Constants.ACTION_EXIT_PC_MODE)) {
                MainActivity.this.restartActivity();
                Logger.w("Restart MainActivity for exit PcMode");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 19) {
                keyboardUpAndDown(true);
                return true;
            }
            if (i == 20) {
                keyboardUpAndDown(false);
                return true;
            }
            return super.onKeyDown(i, keyEvent);
        }
        this.mPreviewFragment.stopVoice();
        if (getResources().getConfiguration().orientation == 1 && ((ActivityMainBinding) this.binding).preContainer.getVisibility() == 0) {
            this.mPreviewFragment.backMainList();
            return true;
        }
        if (getResources().getConfiguration().orientation == 1 && this.isSearching) {
            this.isSearching = false;
            this.mSearchAdapter.isSearchActivity(false);
            ((ActivityMainBinding) this.binding).searchEmptyView.setVisibility(8);
            ((ActivityMainBinding) this.binding).searchEmptyImg.setVisibility(8);
            updateConfigurationUI();
            return true;
        }
        this.mPreviewFragment.keyBack();
        this.mPreviewFragment.hideEditBottomBarFloat();
        if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
            this.isSearching = false;
            ((ActivityMainBinding) this.binding).searchLayout.setVisibility(8);
            ((ActivityMainBinding) this.binding).leftLayout.setVisibility(0);
            this.mPreviewFragment.setKeyboardEnableByMode();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void keyboardUpAndDown(boolean z) {
        if (!DeviceUtils.isOrientationLand(this) || this.mPreviewFragment == null) {
            return;
        }
        RecyclerAdapter recyclerAdapter = this.mAdapter;
        Note selectNoteBeforeId = z ? recyclerAdapter.getSelectNoteBeforeId() : recyclerAdapter.getSelectNoteAfterId();
        if (selectNoteBeforeId == null) {
            Logger.e("keyboardUpAndDown note is null");
            return;
        }
        int iIndexOf = this.mDataSets.indexOf(selectNoteBeforeId);
        if (iIndexOf >= 0) {
            if (antiShake(iIndexOf)) {
                this.mPreviewFragment.setDataId(selectNoteBeforeId, false, null);
            }
            int lastSelectPosition = this.mAdapter.getLastSelectPosition();
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((ActivityMainBinding) this.binding).notesList.getLayoutManager();
            if (staggeredGridLayoutManager != null) {
                int i = staggeredGridLayoutManager.findLastVisibleItemPositions(null)[0];
                if (lastSelectPosition <= staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0] || lastSelectPosition >= i) {
                    ((ActivityMainBinding) this.binding).notesList.scrollToPosition(lastSelectPosition);
                }
            }
            this.mAdapter.notifyDataSetChanged();
            return;
        }
        showEmptyView(true);
    }

    private boolean antiShake(int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mCurrentIndex = i;
        if (this.mAntiShakeTimer == 0) {
            this.mAntiShakeTimer = jElapsedRealtime;
            this.mShakeIndex = i;
            this.timer.start();
            return true;
        }
        this.timer.cancel();
        this.timer.start();
        if (jElapsedRealtime - this.mAntiShakeTimer > KeyboardChangeListener.MIN_KEYBOARD_HEIGHT) {
            this.mAntiShakeTimer = 0L;
            return true;
        }
        this.mAntiShakeTimer = jElapsedRealtime;
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment == null || !previewFragment.handleBackPressed()) {
            if (this.mainViewModel.getScreenConfiguration().getValue() == null) {
                Logger.e("onBackPressed: screenConfiguration is null", new NullPointerException());
                return;
            }
            boolean zEquals = Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue());
            int iIntValue = this.mainViewModel.getScreenConfiguration().getValue().intValue();
            boolean zEquals2 = Boolean.TRUE.equals(this.mainViewModel.isMainShowBothListAndDetail().getValue());
            boolean zEquals3 = Boolean.TRUE.equals(this.mainViewModel.isPortraitListState().getValue());
            if (iIntValue == 2) {
                if (zEquals2) {
                    if (zEquals) {
                        this.mainViewModel.updateIsNoteFUllScreen(false);
                        return;
                    }
                } else if (!zEquals3) {
                    this.mainViewModel.updateIsPortraitListState(true);
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                    return;
                }
            } else if (!zEquals3) {
                this.mainViewModel.updateIsPortraitListState(true);
                this.mainViewModel.updateIsNoteFUllScreen(false);
                return;
            }
            if (this.mAdapter.isEditMode()) {
                startActionMode(false);
            } else {
                super.onBackPressed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startActionMode(boolean z) {
        ((ActivityMainBinding) this.binding).recyclerLayout.setCanOverScroll(!z);
        ((ActivityMainBinding) this.binding).editBarLayout.getRoot().setVisibility(z ? 0 : 8);
        ((ActivityMainBinding) this.binding).titleBarLayout.getRoot().setVisibility(z ? 8 : 0);
        ((ActivityMainBinding) this.binding).titleLayout.setVisibility(z ? 4 : 0);
        ((ActivityMainBinding) this.binding).btnAddNote.setVisibility(z ? 8 : 0);
        this.mAdapter.setEditMode(z);
        if (!z) {
            this.mAdapter.mSelectedItems.clear();
        }
        ((ActivityMainBinding) this.binding).rlBottomDelete.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAiNoteDialog() {
        this.aiDeleteDialog = new ActionDialog.Builder(this).setMessageTitle(getResources().getString(R.string.ai_notes_delete_tips_dialog)).setPositiveButton(getString(R.string.ai_notes_delete_tips), new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    private void showDeleteDialog(String str, final String str2) {
        MessageDialog.Builder builder;
        if (ModeNightUtils.isModeNight()) {
            builder = new MessageDialog.Builder(this, R.style.Theme_Zui_MessageDialog_Dark);
        } else {
            builder = new MessageDialog.Builder(this);
        }
        MessageDialog messageDialogShow = builder.setTitle(str).setNegativeButton(getString(R.string.cancel), (DialogInterface.OnClickListener) null).setPositiveButton(getString(R.string.delete), new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda31
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m134lambda$showDeleteDialog$28$comzuinotesmainhomeMainActivity(str2, dialogInterface, i);
            }
        }).show();
        this.deleteActionDialog = messageDialogShow;
        messageDialogShow.setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: renamed from: lambda$showDeleteDialog$28$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m134lambda$showDeleteDialog$28$comzuinotesmainhomeMainActivity(String str, DialogInterface dialogInterface, int i) {
        HashMap map = new HashMap();
        map.put("type", str);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO113, map);
        Logger.d("notesBigData zno113 deleteNotes: " + map);
        deleteItems(this.mAdapter.mSelectedItems, true);
        updatePreview();
        startActionMode(false);
    }

    private void deleteItems(HashSet<Note> hashSet, boolean z) {
        deleteItems(hashSet, z, false, false);
    }

    private void deleteItems(HashSet<Note> hashSet, boolean z, boolean z2, boolean z3) {
        int i;
        Logger.d("deleteItems!");
        if (hashSet == null || hashSet.isEmpty()) {
            Logger.i("mSelectedItems is empty!!!");
            return;
        }
        Note selectNote = this.mAdapter.getSelectNote();
        if (z3 && (i = this.originPosition) >= 0 && i < this.mDataSets.size()) {
            this.mAdapter.setmLastSelectPosition(this.originPosition);
            this.mAdapter.setLastSelectNoteId(this.mDataSets.get(this.originPosition).getUuid());
        }
        boolean zContains = hashSet.contains(selectNote);
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        boolean z4 = false;
        for (Note note : hashSet) {
            if (note.isAiNoteType()) {
                arrayList4.add(note.getUuid());
                Logger.d("dle ai note, uuid: " + note.getUuid() + "; note type: " + note.getAiNotesType());
            } else {
                if (!z4 && isNoteEmpty(note)) {
                    z4 = true;
                }
                if (!TextUtils.isEmpty(note.getImgFolder())) {
                    arrayList.add(note.getImgFolder());
                }
                if (!TextUtils.isEmpty(note.getVoiceFolder())) {
                    arrayList2.add(note.getVoiceFolder());
                }
                arrayList3.add(note.getId());
                arrayList5.add(note.getUuid());
                Logger.d("delete note, imgFolder: " + note.getImgFolder() + "; id is: " + note.getId());
            }
        }
        if (arrayList.size() > 0) {
            deleteImageFolders(arrayList);
        }
        if (arrayList2.size() > 0) {
            deleteVoiceFolders(arrayList2);
        }
        this.mainViewModel.deleteNoteByIds(arrayList3, arrayList4, z2);
        if (!zContains && !z4) {
            NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.context);
        }
        List<Note> list = this.mDataSets;
        if (list == null || list.isEmpty()) {
            Logger.i("mDataSets is empty!!!");
        } else {
            this.mDataSets.removeIf(new Predicate() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda29
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return arrayList3.contains(((Note) obj).getId());
                }
            });
            this.mDataSets.removeIf(new Predicate() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda30
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return arrayList4.contains(((Note) obj).getAiNotesId());
                }
            });
            if (!TextUtils.isEmpty(com.zui.notes.utils.DeviceUtils.getDeleteUuid()) && arrayList5.contains(com.zui.notes.utils.DeviceUtils.getDeleteUuid())) {
                com.zui.notes.utils.DeviceUtils.setDeleteUuid("");
                this.mPreviewFragment.setSyncDeleteFromOther(false);
            }
        }
        if (this.mPreviewFragment.isVoicing && zContains) {
            this.mPreviewFragment.backMainList();
        }
        this.mAdapter.notifyDataSetChanged();
        List<Note> list2 = this.mDataSets;
        if (list2 == null || list2.size() == 0) {
            this.mPreviewFragment.mNoteModeManager.setMode(NoteMode.SHOW);
            showEmptyView(true);
        } else {
            showEmptyView(false);
        }
        Logger.i("deleteItems :: delete " + arrayList3.size() + "; aiNotesSize: " + arrayList4.size() + " notes successfully");
        if (z) {
            Toast.makeText(this, getResources().getString(R.string.delete_success), 0).show();
        }
        if (this.mPreviewFragment.isVoicing && !zContains) {
            Logger.i("voicing and delete not current note");
        } else {
            this.mPreviewFragment.mNoteModeManager.setMode(NoteMode.SHOW);
        }
        if (zContains) {
            ConfigManager.getInstance(MainApplication.getInstance()).setImageSpanSizeType(ImageSpan.ImageSpanSizeType.type2Num(ImageSpan.ImageSpanSizeType.DEFAULT));
        }
        NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.context);
        this.mainViewModel.syncData();
    }

    private void deleteImageFolders(ArrayList<String> arrayList) {
        Intent intent = new Intent(this, (Class<?>) NotesService.class);
        intent.putExtra(NotesService.ACTION_NAME, 2);
        intent.putStringArrayListExtra(NotesService.ACTION_PARAM_IMAGE_FOLDERS, arrayList);
        if (Build.VERSION.SDK_INT >= 26) {
            if (Utils.appRunForeground(getApplicationContext())) {
                startForegroundService(intent);
                return;
            }
            return;
        }
        startService(intent);
    }

    private void deleteVoiceFolders(ArrayList<String> arrayList) {
        Intent intent = new Intent(this, (Class<?>) NotesService.class);
        intent.putExtra(NotesService.ACTION_NAME, 3);
        intent.putStringArrayListExtra(NotesService.ACTION_PARAM_VOICE_FOLDERS, arrayList);
        if (Build.VERSION.SDK_INT >= 26) {
            if (Utils.appRunForeground(getApplicationContext())) {
                startForegroundService(intent);
                return;
            }
            return;
        }
        startService(intent);
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        MessageDialog messageDialog;
        super.onResume();
        Logger.i("onResume");
        DarkModeUtils.setForcedDark(false);
        if (Boolean.TRUE.equals((Boolean) SPUtils.get(ApplicationContext.context, Constants.IS_CREATE_FROM_OFF_SCREEN, false))) {
            SPUtils.put(this, Constants.IS_CREATE_FROM_OFF_SCREEN, false);
        }
        boolean zIsmIsPicOrPhoto = this.mPreviewFragment.ismIsPicOrPhoto();
        if (!ScreenUtils.isPad(this) && this.mPreviewFragment.mNoteModeManager.getMode() != NoteMode.EDIT && !zIsmIsPicOrPhoto && !this.isUpdateListToNote) {
            phoneShow();
        }
        this.mPreviewFragment.setmIsPicOrPhoto(false);
        if (MemoAppDataUtils.INSTANCE.isNeedQueryData()) {
            this.mainViewModel.queryAllNote();
            MemoAppDataUtils.INSTANCE.setNeedQueryData(false);
        }
        updateMainEmptyViewMarginTop(ScreenUtils.getScreenHeight(this));
        updateNoteLayoutMargin();
        updateCloudServiceJumpView();
        if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
            ImeUtilsKt.showIme(this, ((ActivityMainBinding) this.binding).searchEditView);
            String strTrim = ((ActivityMainBinding) this.binding).searchEditView.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim) && strTrim.length() < 20) {
                this.mSearchAdapter.setFilterKey(strTrim);
                ((ActivityMainBinding) this.binding).searchClear.setVisibility(0);
                this.mainViewModel.queryViaSearchKey(strTrim);
            }
        }
        updateMainTitleVisible();
        selectAllTVAutoVisible();
        this.mAdapter.notifyDataSetChanged();
        if (!DeviceUtils.isRegionRow()) {
            if (ConfigManager.getInstance(this).getCtaDialogShow() != 0 && (messageDialog = this.mPermissionDialog) != null && messageDialog.isShowing()) {
                this.mPermissionDialog.dismiss();
                this.mPermissionDialog = null;
            }
            if (ConfigManager.getInstance(this).getCtaDialogShow() != 0) {
                showGuide(this, null);
            }
            if (!isDestroyed()) {
                showLoginDialog();
                this.dataSync.showServerFullDialog(this, true);
            }
        } else {
            new Thread(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda26
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m129lambda$onResume$31$comzuinotesmainhomeMainActivity();
                }
            }).start();
        }
        this.mPreviewFragment.setInterceptTouchEventIfQuickCreateNewNotes(false);
        Logger.i("onResume finished");
    }

    /* JADX INFO: renamed from: lambda$onResume$31$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m129lambda$onResume$31$comzuinotesmainhomeMainActivity() {
        try {
            Thread.sleep(500L);
            Logger.d("show Guide start after 500ms");
            showGuide(this, null);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void setRecyclerViewDrop(Activity activity, View view) {
        new DragBlockHelper.ViewDragOutSideHelper(activity, view, this.mainViewModel.getDataSync(), this.mainViewModel.getDbRepository()).setListenerTextDragFromOut(view);
    }

    public void acceptCta(ConfigManager configManager) {
        configManager.setCtaDialogShow(2);
        if (PermissionUtils.requestPhoneStatePermission(this)) {
            return;
        }
        initSync();
    }

    private void updateMainTitleVisible() {
        ((ActivityMainBinding) this.binding).titleBarLayout.titleBarLayout.post(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m136lambda$updateMainTitleVisible$32$comzuinotesmainhomeMainActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateMainTitleVisible$32$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m136lambda$updateMainTitleVisible$32$comzuinotesmainhomeMainActivity() {
        if (((ActivityMainBinding) this.binding).tvMainTitle.getMeasuredWidth() + ((ActivityMainBinding) this.binding).tvMainTitle.getLeft() > ((ActivityMainBinding) this.binding).titleBarLayout.titleBarLayout.getLeft()) {
            if (((ActivityMainBinding) this.binding).tvMainTitle.getVisibility() == 0) {
                ((ActivityMainBinding) this.binding).tvMainTitle.setVisibility(8);
            }
        } else if (((ActivityMainBinding) this.binding).tvMainTitle.getVisibility() == 8) {
            ((ActivityMainBinding) this.binding).tvMainTitle.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        Logger.i("onPause start");
        setOnScreenFlag(false);
        AnimationDrawable animationDrawable = this.mAnimationDrawable;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
            ImeUtilsKt.hideIme(this, ((ActivityMainBinding) this.binding).searchEditView);
            AnimationDrawable animationDrawable2 = this.searchAnimationDrawable;
            if (animationDrawable2 != null) {
                animationDrawable2.stop();
            }
        }
        this.isFirstEnter = false;
        super.onPause();
        Logger.i("onPause finished");
    }

    private void updateMainEmptyViewMarginTop(int i) {
        int dimensionPixelSize;
        boolean z;
        int screenHeight2 = ScreenUtils.getScreenHeight2(this);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((ActivityMainBinding) this.binding).mainEmptyView.getLayoutParams();
        if (!isInMultiWindowMode() || i > screenHeight2 / 2) {
            dimensionPixelSize = 0;
            z = false;
        } else {
            z = true;
            Logger.d("current height = " + i);
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.empty_layout_multi_window_margin_bottom);
        }
        Logger.d("set mainEmptyView margin = " + dimensionPixelSize + " isHalfHeight = " + z);
        if (z) {
            marginLayoutParams.setMargins(0, 0, 0, dimensionPixelSize);
        } else {
            marginLayoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        }
        ((ActivityMainBinding) this.binding).mainEmptyView.setLayoutParams(marginLayoutParams);
    }

    private void registerReceiver() {
        if (this.mChangeDataReceiver == null) {
            this.mChangeDataReceiver = new ChangeDataReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction(Constants.ACTION_SCROLL_LIST_TO_HEAD);
            intentFilter.addAction("com.zui.notes.UPDATE_LIST");
            intentFilter.addAction("com.lenovo.lsf.action.LENOVOUSER_STATUS");
            intentFilter.addAction("com.zui.notes.AUTO_SYNC_STATUS_CHAGNED");
            intentFilter.addAction(Constants.INPUT_DEVICE_STATE_CHANGED);
            registerReceiver(this.mChangeDataReceiver, intentFilter);
        }
        if (this.mHomeReceiver == null) {
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.SCREEN_OFF");
            intentFilter2.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            HomeReceiver homeReceiver = new HomeReceiver();
            this.mHomeReceiver = homeReceiver;
            registerReceiver(homeReceiver, intentFilter2);
        }
        if (this.mNotesPcModeReceiver == null) {
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction(Constants.ACTION_ENTER_PC_MODE);
            intentFilter3.addAction(Constants.ACTION_EXIT_PC_MODE);
            NotesPcModeReceiver notesPcModeReceiver = new NotesPcModeReceiver();
            this.mNotesPcModeReceiver = notesPcModeReceiver;
            registerReceiver(notesPcModeReceiver, intentFilter3);
        }
    }

    private void unregisterReceiver() {
        ChangeDataReceiver changeDataReceiver = this.mChangeDataReceiver;
        if (changeDataReceiver != null) {
            unregisterReceiver(changeDataReceiver);
            this.mChangeDataReceiver = null;
        }
        HomeReceiver homeReceiver = this.mHomeReceiver;
        if (homeReceiver != null) {
            unregisterReceiver(homeReceiver);
            this.mHomeReceiver = null;
        }
        NotesPcModeReceiver notesPcModeReceiver = this.mNotesPcModeReceiver;
        if (notesPcModeReceiver != null) {
            unregisterReceiver(notesPcModeReceiver);
            this.mNotesPcModeReceiver = null;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        Utils.save2SharedPreferences(SHOW_VOICE_REMINDER_FLAG, NO_SHOW_VOICE_REMINDER);
        ((ActivityMainBinding) this.binding).tvVoiceReminder.setVisibility(8);
        if (AINotesHelper.isAINotesInstalled(this)) {
            homeClickOperation(new HashMap<>(), NoteBigDataEvent.SIX);
            AINotesHelper.startAINotesWithID(this, null);
            return true;
        }
        Toast.makeText(this, "Package com.lenovo.levoice_notes not install!", 0).show();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == R.id.btn_add_note) {
            boolean z = motionEvent.getToolType(0) == 2;
            this.mIsStylusType = z;
            updateNoteManagerPenType(z);
            Logger.e("songye");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNoteManagerPenType(boolean z) {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment == null || previewFragment.mNoteModeManager == null) {
            return;
        }
        this.mPreviewFragment.mNoteModeManager.setStylusPenType(z);
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Logger.d("onDestroy");
        MemoAppDataUtils.INSTANCE.dismissTipsDialog();
        CountDownTimer countDownTimer = this.voiceReminderTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        ExecutorService executorService = this.mLoadDataService;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        unregisterReceiver();
        this.isSearching = false;
        this.isUpdateListToNote = false;
        LiveDataBus.getInstance(Constants.CREATE_NOTE_SCREEN_OFF).removeObserver(this.noteScreenOffObserver);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            previewFragment.onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Logger.d("Received response for permission request.");
        if (i == 5) {
            if (iArr.length == 1 && iArr[0] == 0) {
                Logger.d("READ_PHONE_STATE permission has now been granted.");
                if (DeviceUtils.isRegionRow()) {
                    return;
                }
                initSync();
                return;
            }
            Logger.d("READ_PHONE_STATE permission was NOT granted.");
            return;
        }
        if (i == 1001) {
            Logger.d("voice == > " + this.isAudio);
            startRecord();
            return;
        }
        if (i == 8) {
            if (iArr[0] == 0) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CALL");
                intent.setData(Uri.parse("tel:" + Utils.getPhoneNumber()));
                startActivity(intent);
                return;
            }
            return;
        }
        if (i == 9) {
            if (iArr.length <= 0 || iArr[0] != -1) {
                return;
            }
            Utils.showToast(this, getString(R.string.voice_record_permission_denied));
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    private void initScrollChangeListener() {
        this.mTitle = (TextView) findViewById(R.id.tv_main_title);
        final boolean zIsOrientationLand2 = DeviceUtils.isOrientationLand2(this);
        WindowManager windowManager = getWindowManager();
        if (windowManager == null) {
            Logger.e("windowManager is null");
            return;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            Logger.e("defaultDisplay is null");
            return;
        }
        final DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        float dimension = getResources().getDimension(R.dimen.title_layout_height);
        this.mDefaultTitleSize = Utils.getContext().getResources().getDimensionPixelSize(R.dimen.tv_first_title_text_size) / displayMetrics.density;
        this.mDefaultBarSize = (dimension + 16.0f) - ((((ActivityMainBinding) this.binding).notesList.computeVerticalScrollOffset() * 16.0f) / 100.0f);
        if (((ActivityMainBinding) this.binding).notesList != null) {
            ((ActivityMainBinding) this.binding).notesList.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.zui.notes.main.home.MainActivity.12
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    float dimensionPixelSize = Utils.getContext().getResources().getDimensionPixelSize(R.dimen.tv_first_title_text_size) / displayMetrics.density;
                    if (DeviceUtils.isPhone() && zIsOrientationLand2) {
                        MainActivity.this.mTitle.setTextSize(dimensionPixelSize);
                        return;
                    }
                    float f = dimensionPixelSize - 8.0f;
                    float dimension2 = MainActivity.this.getResources().getDimension(R.dimen.title_layout_height);
                    float fComputeVerticalScrollOffset = ((ActivityMainBinding) MainActivity.this.binding).notesList.computeVerticalScrollOffset() / 100.0f;
                    if (fComputeVerticalScrollOffset <= 1.0f) {
                        dimensionPixelSize = f + (8.0f - (fComputeVerticalScrollOffset * 8.0f));
                        dimension2 += 16.0f - (fComputeVerticalScrollOffset * 16.0f);
                    } else if (fComputeVerticalScrollOffset > 1.0f) {
                        dimension2 = MainActivity.this.getResources().getDimension(R.dimen.title_layout_height);
                        dimensionPixelSize = f;
                    }
                    MainActivity.this.mTitle.setTextSize(dimensionPixelSize);
                    ViewGroup.LayoutParams layoutParams = ((ActivityMainBinding) MainActivity.this.binding).titleLayout.getLayoutParams();
                    layoutParams.height = (int) dimension2;
                    ((ActivityMainBinding) MainActivity.this.binding).titleLayout.setLayoutParams(layoutParams);
                }
            });
        }
    }

    protected void showCtaPromptDialog() {
        Logger.d("showCtaPromptDialog: ");
        ConfigManager configManager = ConfigManager.getInstance(this);
        Logger.d("getCtaDialogShow : " + configManager.getCtaDialogShow());
        if (configManager.getCtaDialogShow() == 0) {
            MessageDialog messageDialog = this.mPermissionDialog;
            if (messageDialog != null) {
                messageDialog.show();
            } else {
                permissionDialog(configManager);
            }
        }
    }

    protected void permissionDialog(final ConfigManager configManager) {
        Logger.i("permissionDialog: ");
        final HashMap map = new HashMap();
        ModeNightUtils.isModeNight();
        MessageDialog.Builder builder = new MessageDialog.Builder(this);
        builder.setMessageDialogType(3).setTitle(R.string.permission_title).addGroup(R.string.permission_group_1, 0).setCancelable(false).addPairedItem2Group(0, getString(R.string.permission_group_1_title_1), getString(R.string.permission_group_1_text_1), ContextCompat.getDrawable(this, R.drawable.ic_mic_new)).addPairedItem2Group(0, getString(R.string.permission_group_1_title_2), getString(R.string.permission_group_1_text_2), ContextCompat.getDrawable(this, R.drawable.ic_network_new)).addPairedItem2Group(0, getString(R.string.permission_group_1_title_3), getString(R.string.permission_group_1_text_3), ContextCompat.getDrawable(this, R.drawable.ic_sms_new));
        builder.setPositiveButton(R.string.permissionAgree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m131lambda$permissionDialog$33$comzuinotesmainhomeMainActivity(configManager, map, dialogInterface, i);
            }
        });
        builder.setNegativeButton(R.string.permissionDisagree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda22
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m132lambda$permissionDialog$34$comzuinotesmainhomeMainActivity(configManager, map, dialogInterface, i);
            }
        });
        builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda34
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return MainActivity.lambda$permissionDialog$35(dialogInterface, i, keyEvent);
            }
        });
        MessageDialog messageDialogCreate = builder.create();
        this.mPermissionDialog = messageDialogCreate;
        messageDialogCreate.show();
    }

    /* JADX INFO: renamed from: lambda$permissionDialog$33$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m131lambda$permissionDialog$33$comzuinotesmainhomeMainActivity(ConfigManager configManager, HashMap map, DialogInterface dialogInterface, int i) {
        showGuide(this, null);
        acceptCta(configManager);
        map.put("status", "1");
        sendEvent(map);
        this.mPermissionDialog = null;
    }

    /* JADX INFO: renamed from: lambda$permissionDialog$34$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m132lambda$permissionDialog$34$comzuinotesmainhomeMainActivity(ConfigManager configManager, HashMap map, DialogInterface dialogInterface, int i) {
        showGuide(this, null);
        configManager.setCtaDialogShow(1);
        map.put("status", "0");
        sendEvent(map);
        this.mPermissionDialog = null;
    }

    private void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO126, map);
        Logger.d("notesBigData zno126 permission: " + map);
    }

    public void showGuide(Context context, Boolean bool) {
        if (Objects.equals(Utils.getStringFromSharedPreferences(Constants.LANDING_PAGE_FLAG, "0"), "0") || Boolean.TRUE.equals(bool)) {
            Intent intent = new Intent(context, (Class<?>) GuideActivity.class);
            ActivityResultLauncher<Intent> activityResultLauncher = this.guideLauncher;
            if (activityResultLauncher != null) {
                activityResultLauncher.launch(intent);
                return;
            }
            return;
        }
        MemoAppDataUtils.INSTANCE.showDataImportTipsDialog(context);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainActivity$13, reason: invalid class name */
    class AnonymousClass13 implements Runnable {
        AnonymousClass13() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MainActivity.this.cloudService.init(MainActivity.this.getApplicationContext());
                MainActivity.this.account.init(MainActivity.this.getApplicationContext());
                MainActivity.this.dataSync.init();
                MainActivity.this.runOnUiThread(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$13$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m137lambda$run$0$comzuinotesmainhomeMainActivity$13();
                    }
                });
                CommonPrefsUtils.getInstance(ApplicationContext.context).setSyncFromCreate(true);
                MainActivity.this.dataSync.autoSync();
            } catch (Exception e) {
                Logger.e(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-zui-notes-main-home-MainActivity$13, reason: not valid java name */
        /* synthetic */ void m137lambda$run$0$comzuinotesmainhomeMainActivity$13() {
            MainActivity.this.showLoginDialog();
            MainActivity.this.dataSync.showServerFullDialog(MainActivity.this.getApplicationContext(), true);
        }
    }

    protected void initSync() {
        Logger.i("initSync");
        CoroutinesHelper.INSTANCE.launch(this, new AnonymousClass13());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoginDialog() {
        if (CloudUtils.INSTANCE.isSupportCloud(this)) {
            CommonPrefsUtils commonPrefsUtils = CommonPrefsUtils.getInstance(this);
            if (commonPrefsUtils.getLoginDialogShow() == 1 && commonPrefsUtils.getLoginDialogShowed() == 0) {
                this.account.showLoginDialog(this);
                commonPrefsUtils.setLoginDialogShow(1);
            }
        }
    }

    @Override // com.zui.notes.main.home.PreviewFragment.onStopRecordVoice
    public void onStopVoice(boolean z) {
        if (z) {
            this.isAudio = false;
        } else {
            this.isAudio = z;
        }
        Logger.d("voice == > " + this.isAudio);
    }

    @Override // com.zui.notes.main.home.PreviewFragment.onCustomViewEmpty
    public void setCustomViewEmpty(boolean z) {
        this.isCustomViewEmpty = z;
    }

    public class ChangeDataReceiver extends BroadcastReceiver {
        public ChangeDataReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("intent.getAction(): " + intent.getAction());
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "com.lenovo.lsf.action.LENOVOUSER_STATUS":
                    String stringExtra = intent.getStringExtra("status");
                    Logger.d(String.format("Login changed status is %s", stringExtra));
                    if (ConfigManager.getInstance(context).getInternetAccess() && !TextUtils.isEmpty(stringExtra)) {
                        MainActivity.this.account.onLoginStatusChanged(context, stringExtra);
                        break;
                    }
                    break;
                case "lenovo.intent.action.INPUT_DEVICE_STATE_CHANGED":
                    Logger.d("DEVICE_TYPE : " + intent.getIntExtra(Constants.DEVICE_TYPE, -1) + " LENOVO_DEVICE_TYPE : " + intent.getIntExtra(Constants.LENOVO_DEVICE_TYPE, -1));
                    if (intent.getIntExtra(Constants.DEVICE_TYPE, -1) == 0) {
                        int intExtra = intent.getIntExtra(Constants.DEVICE_STATE, -1);
                        if (intExtra != 0) {
                            if (intExtra == 1) {
                                FloatingViewUtils.getInstance().setWritingEnable(false);
                                break;
                            }
                        } else {
                            FloatingViewUtils.getInstance().setWritingEnable(Utils.isWritingEnable(context));
                            break;
                        }
                    } else if (intent.getIntExtra(Constants.LENOVO_DEVICE_TYPE, -1) == 3) {
                        int intExtra2 = intent.getIntExtra(Constants.DEVICE_STATE, -1);
                        if (intExtra2 == 0 || intExtra2 == 2) {
                            MainActivity.this.mPreviewFragment.updateBluetoothStatus();
                            break;
                        }
                    }
                    break;
                case "com.zui.notes.AUTO_SYNC_STATUS_CHAGNED":
                    MainActivity.this.updateCloudServiceJumpView();
                    break;
                case "com.zui.notes.UPDATE_LIST":
                    MainActivity.this.mainViewModel.queryAllNote();
                    NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.context);
                    break;
                case "android.intent.action.TIME_SET":
                    if (MainActivity.this.mAdapter != null) {
                        MainActivity.this.mAdapter.notifyDataSetChanged();
                        MainActivity.this.mPreviewFragment.updateTime();
                        break;
                    }
                    break;
                case "com.zui.notes.SCROLL_LIST_TO_HEAD":
                    if (((ActivityMainBinding) MainActivity.this.binding).notesList != null && ((ActivityMainBinding) MainActivity.this.binding).notesList.getChildCount() > 0) {
                        ((ActivityMainBinding) MainActivity.this.binding).notesList.scrollToPosition(0);
                        break;
                    }
                    break;
            }
        }
    }

    public void saveDataWhenIdle() {
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            previewFragment.saveDataWhenIdle();
        }
    }

    protected void restartActivity() {
        this.mPreviewFragment.endEditing();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.isSearching && z) {
            Logger.d("onWindowFocusChanged " + z);
            ((ActivityMainBinding) this.binding).searchEditView.post(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m130lambda$onWindowFocusChanged$36$comzuinotesmainhomeMainActivity();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onWindowFocusChanged$36$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m130lambda$onWindowFocusChanged$36$comzuinotesmainhomeMainActivity() {
        ((ActivityMainBinding) this.binding).searchEditView.requestFocus();
        ContextHelperKt.showInputMethod(this, ((ActivityMainBinding) this.binding).searchEditView);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        RecyclerAdapter recyclerAdapter;
        MessageDialog messageDialog;
        MessageDialog messageDialog2;
        super.onConfigurationChanged(configuration);
        Logger.d("onConfigurationChanged: " + configuration.orientation);
        if (this.oldOrientation != configuration.orientation) {
            this.oldOrientation = configuration.orientation;
            ((ActivityMainBinding) this.binding).notesList.setAdapter(null);
            ((ActivityMainBinding) this.binding).notesList.setAdapter(this.mAdapter);
        }
        updateMainEmptyViewMarginTop(DisplayUtils.dp2px(this, configuration.screenHeightDp));
        MessageDialog messageDialog3 = this.deleteActionDialog;
        boolean z = false;
        if (messageDialog3 != null && messageDialog3.isShowing()) {
            this.mUiMode = configuration.uiMode;
            this.deleteActionDialog.dismiss();
            this.deleteActionDialog = null;
            int size = this.mAdapter.mSelectedItems.size();
            String string = getResources().getString(R.string.confirm_delete_file);
            if (size > 1) {
                string = getResources().getString(R.string.confirm_delete_items, Integer.valueOf(size));
            }
            showDeleteDialog(string, this.deleteType);
        }
        ActionDialog actionDialog = this.aiDeleteDialog;
        if (actionDialog != null && actionDialog.isShowing()) {
            this.aiDeleteDialog.dismiss();
            showAiNoteDialog();
        }
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        if (!DeviceUtils.isRegionRow() && (messageDialog2 = this.mPermissionDialog) != null && messageDialog2.isShowing() && this.mModeNight != zIsModeNight) {
            this.mPermissionDialog.dismiss();
            this.mPermissionDialog = null;
            showCtaPromptDialog();
        }
        this.mModeNight = zIsModeNight;
        if (!DeviceUtils.isRegionRow() && (messageDialog = this.mAccessNetDialog) != null && messageDialog.isShowing()) {
            this.mAccessNetDialog.dismiss();
            this.mAccessNetDialog = null;
            goToSettingActivity();
        }
        this.account.showDarkLoginDialog(this);
        setDarkModeOrBrightMode();
        boolean zIsMainShowBothListAndDetail = ScreenUtils.isMainShowBothListAndDetail(this);
        if (this.mainViewModel.getScreenConfiguration().getValue() == null) {
            Logger.e("onConfigurationChanged: preScreenConfiguration is null.", new NullPointerException());
            return;
        }
        boolean zEquals = Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue());
        int iIntValue = this.mainViewModel.getScreenConfiguration().getValue().intValue();
        boolean zEquals2 = Boolean.TRUE.equals(this.mainViewModel.isMainShowBothListAndDetail().getValue());
        boolean zEquals3 = Boolean.TRUE.equals(this.mainViewModel.isPortraitListState().getValue());
        List<Note> list = this.mDataSets;
        if (list == null || list.size() == 0) {
            if (DeviceUtils.isOrientationLand(this)) {
                this.mPreviewFragment.emptyPreview(true);
            } else {
                this.mPreviewFragment.emptyPreview(false);
            }
        }
        if (configuration.orientation == 2) {
            if (configuration.orientation != iIntValue && zEquals3 && zEquals) {
                this.mainViewModel.updateIsNoteFUllScreen(false);
            }
        } else if (configuration.orientation != iIntValue && zEquals) {
            this.mainViewModel.updateIsPortraitListState(false);
        }
        Logger.d(String.format("MainActivity onConfigurationChanged newConfig:%s, ScreenUtils.isMainShowBothListAndDetail:%s", Integer.valueOf(configuration.orientation), Boolean.valueOf(zIsMainShowBothListAndDetail)));
        Logger.d(String.format("MainActivity onConfigurationChanged preIsNoteFUllScreen:%s, preScreenConfiguration:%s, preIsMainShowBothListAndDetail:%s, preIsPortraitListState:%s", Boolean.valueOf(zEquals), Integer.valueOf(iIntValue), Boolean.valueOf(zEquals2), Boolean.valueOf(zEquals3)));
        this.mainViewModel.updateIsMainShowBothListAndDetail(zIsMainShowBothListAndDetail);
        this.mainViewModel.updateScreenConfiguration(configuration.orientation);
        if (this.mAdapter != null && ((ActivityMainBinding) this.binding).notesList != null) {
            this.mAdapter.notifyDataSetChanged();
        }
        if (this.layoutManager2 != null && (recyclerAdapter = this.mAdapter) != null && !recyclerAdapter.mIsLinearManager) {
            ((ActivityMainBinding) this.binding).notesList.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.MainActivity$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m124lambda$onConfigurationChanged$37$comzuinotesmainhomeMainActivity();
                }
            }, 400L);
        }
        ViewGroup.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams != null) {
            layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.dp_70);
        }
        RecyclerAdapter recyclerAdapter2 = this.mAdapter;
        if (recyclerAdapter2 != null && recyclerAdapter2.mSelectedItems.size() > 0) {
            z = true;
        }
        if (!this.isFromWidget && !this.isSearching && !z) {
            updatePreview();
        }
        if (DeviceUtils.isOrientationLand(this) && ScreenUtils.isPad(this)) {
            initPreview();
        }
        updateMainTitleVisible();
        updateNoteLayoutMargin();
        setDarkStatusIcon(true);
        setStatusBarBg(R.color.title_bar_background);
        setNavigationBar(R.color.navigationbar_color);
        selectAllTVAutoVisible();
        if (configuration.orientation == 2) {
            if (configuration.orientation != iIntValue || isInMultiWindowMode()) {
                NoteGraffitiHelper.getInstance().checkOpenedPartGraffitiViewIsVisible();
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onConfigurationChanged$37$com-zui-notes-main-home-MainActivity, reason: not valid java name */
    /* synthetic */ void m124lambda$onConfigurationChanged$37$comzuinotesmainhomeMainActivity() {
        this.layoutManager2.invalidateSpanAssignments();
    }

    private void setDarkModeOrBrightMode() {
        View decorView = getWindow().getDecorView();
        if (decorView != null) {
            decorView.setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.list_background));
        }
        ((ActivityMainBinding) this.binding).mainLayout.setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.list_background));
        ((ActivityMainBinding) this.binding).leftLayout.setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.list_background));
        ((ActivityMainBinding) this.binding).tvMainTitle.setTextColor(ApplicationContext.context.getResources().getColor(R.color.title_bar_text_color));
        ((ActivityMainBinding) this.binding).titleBarLayout.getRoot().setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.title_bar_background));
        ((ActivityMainBinding) this.binding).titleBarLayout.ivSearchMenu.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.menu_search));
        if (LINEAR_LAYOUT_MANAGER.equals(Utils.getStringFromSharedPreferences(RECYCLER_VIEW_LAYOUT_MANAGER, LINEAR_LAYOUT_MANAGER))) {
            ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.list_staggered_icon));
        } else {
            ((ActivityMainBinding) this.binding).titleBarLayout.ivSwitchMenu.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.list_linear_icon));
        }
        ((ActivityMainBinding) this.binding).titleBarLayout.imvSetting.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.setting));
        ((ActivityMainBinding) this.binding).cloudServiceJump.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.bg_cloud_sync));
        ((ActivityMainBinding) this.binding).openSync.setTextColor(ApplicationContext.context.getResources().getColor(R.color.not_sync_tips_c));
        ((ActivityMainBinding) this.binding).tvActivityMainNoData.setTextColor(ApplicationContext.context.getResources().getColor(R.color.tv_activity_main_no_data_text_color));
        ((ActivityMainBinding) this.binding).searchTitleBar.setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.title_bar_background));
        ((ActivityMainBinding) this.binding).searchText.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.search_edit_bg));
        ((ActivityMainBinding) this.binding).searchList.setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.list_background));
        ((ActivityMainBinding) this.binding).searchCancel.setTextColor(ApplicationContext.context.getResources().getColor(R.color.btn_search_activity_cancel));
        ((ActivityMainBinding) this.binding).searchEditView.setTextColor(ApplicationContext.context.getResources().getColor(R.color.title_bar_text_color));
        ((ActivityMainBinding) this.binding).searchEditView.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.search_edit_bg_other, getTheme()));
        ((ActivityMainBinding) this.binding).searchEmptyView.setTextColor(ApplicationContext.context.getResources().getColor(R.color.search_no_data_text));
        ((ActivityMainBinding) this.binding).iconSearch.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.icon_edit_text_search));
        ((ActivityMainBinding) this.binding).searchClear.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.btn_search_clear));
        ((ActivityMainBinding) this.binding).divider.setBackground(ApplicationContext.context.getResources().getDrawable(R.color.land_divider_bg));
        ((ActivityMainBinding) this.binding).rlBottomDelete.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.btn_bottom_delete));
        if (getSelectedCount() > 0) {
            ((ActivityMainBinding) this.binding).tvBottomDelete.setTextColor(ApplicationContext.context.getResources().getColor(R.color.tv_bottom_delete_text_color));
        } else {
            ((ActivityMainBinding) this.binding).tvBottomDelete.setTextColor(ApplicationContext.context.getResources().getColor(R.color.tv_bottom_delete_text_color_disable));
        }
        ((ActivityMainBinding) this.binding).deleteLine.setBackground(ApplicationContext.context.getResources().getDrawable(R.color.view_bottom_delete_bg));
        ((ActivityMainBinding) this.binding).editBarLayout.getRoot().setBackgroundColor(ApplicationContext.context.getResources().getColor(R.color.title_bar_background));
        ((ActivityMainBinding) this.binding).editBarLayout.ivCancelEdit.setImageDrawable(ApplicationContext.context.getDrawable(R.drawable.cancel_edit));
        ((ActivityMainBinding) this.binding).editBarLayout.tvEditTitle.setTextColor(ApplicationContext.context.getResources().getColor(R.color.edit_title_text_color_u));
        ((ActivityMainBinding) this.binding).editBarLayout.tvSelectAll.setTextColor(ApplicationContext.context.getResources().getColorStateList(R.color.action_text_selectall));
        if (this.mSearchAdapter != null) {
            ((ActivityMainBinding) this.binding).searchList.setAdapter(this.mSearchAdapter);
        }
        AlertDialog importDialog = MemoAppDataUtils.INSTANCE.getImportDialog();
        if (importDialog == null || !importDialog.isShowing()) {
            return;
        }
        importDialog.dismiss();
        MemoAppDataUtils.INSTANCE.initDataImportTipsDialog(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewByResult(boolean z) {
        if (TextUtils.isEmpty(((ActivityMainBinding) this.binding).searchEditView.getText().toString().trim())) {
            return;
        }
        ((ActivityMainBinding) this.binding).searchEmptyView.setVisibility(z ? 0 : 8);
        ((ActivityMainBinding) this.binding).searchEmptyImg.setVisibility(z ? 0 : 8);
        ((ActivityMainBinding) this.binding).searchList.setVisibility(z ? 8 : 0);
        AnimationDrawable animationDrawable = this.searchAnimationDrawable;
        if (animationDrawable == null) {
            return;
        }
        if (z) {
            animationDrawable.start();
        } else {
            animationDrawable.stop();
        }
    }

    private class SearchTextWatcher implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        private SearchTextWatcher() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (MainActivity.this.hasTextInput || ((ActivityMainBinding) MainActivity.this.binding).searchEditView.getText().toString().trim().length() <= 0) {
                return;
            }
            MainActivity.this.hasTextInput = true;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString().trim())) {
                MainActivity.this.mSearchAdapter.setFilterKey(null);
                ((ActivityMainBinding) MainActivity.this.binding).searchClear.setVisibility(4);
                ((ActivityMainBinding) MainActivity.this.binding).searchList.setVisibility(8);
                ((ActivityMainBinding) MainActivity.this.binding).searchEmptyView.setVisibility(8);
                ((ActivityMainBinding) MainActivity.this.binding).searchEmptyImg.setVisibility(8);
                return;
            }
            if (editable.length() < 20) {
                MainActivity.this.mSearchAdapter.setFilterKey(editable.toString());
                ((ActivityMainBinding) MainActivity.this.binding).searchClear.setVisibility(0);
                MainActivity.this.mainViewModel.queryViaSearchKey(editable.toString());
                return;
            }
            MainActivity.this.updateViewByResult(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateNoteLayoutMargin() {
        T value = LiveDataBus.getInstance(Constants.ACTION_FULL_SCREEN_NOTE).getValue();
        if ((value instanceof Event) && ((Event) value).type == 0 && (((ActivityMainBinding) this.binding).preContainer.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) ((ActivityMainBinding) this.binding).preContainer.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen.dp_12), 0, 0, 0);
            ((ActivityMainBinding) this.binding).preContainer.requestLayout();
        }
    }

    private void syncStyluspenData() {
        MemoAppDataUtils.INSTANCE.setNeedDataImport(false);
        Intent intent = this.intent;
        if (intent != null && "android.intent.action.MAIN".equals(intent.getAction())) {
            MemoAppDataUtils.INSTANCE.setNeedDataImport(true);
        }
        setNotificationPermission();
    }

    public void handleWidgetToMainList() {
        this.mPreviewFragment.stopVoice();
        if (getResources().getConfiguration().orientation == 1 && ((ActivityMainBinding) this.binding).preContainer.getVisibility() == 0) {
            this.mPreviewFragment.backMainList();
            return;
        }
        if (getResources().getConfiguration().orientation == 1 && this.isSearching) {
            this.isSearching = false;
            this.mSearchAdapter.isSearchActivity(false);
            ((ActivityMainBinding) this.binding).searchEmptyView.setVisibility(8);
            ((ActivityMainBinding) this.binding).searchEmptyImg.setVisibility(8);
            updateConfigurationUI();
            return;
        }
        this.mPreviewFragment.keyBack();
        this.mPreviewFragment.hideEditBottomBarFloat();
        if (((ActivityMainBinding) this.binding).searchLayout.getVisibility() == 0) {
            this.isSearching = false;
            ((ActivityMainBinding) this.binding).searchLayout.setVisibility(8);
            ((ActivityMainBinding) this.binding).leftLayout.setVisibility(0);
            this.mPreviewFragment.setKeyboardEnableByMode();
        }
        if (getResources().getConfiguration().orientation == 2) {
            boolean zEquals = Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue());
            if (Boolean.TRUE.equals(this.mainViewModel.isMainShowBothListAndDetail().getValue())) {
                if (zEquals) {
                    this.mainViewModel.updateIsNoteFUllScreen(false);
                }
            } else {
                PreviewFragment previewFragment = this.mPreviewFragment;
                if (previewFragment != null) {
                    previewFragment.backMainList();
                }
            }
        }
    }

    private void setOnScreenFlag(boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            Logger.d("setOnScreenFlag:" + z);
            setShowWhenLocked(z);
            setTurnScreenOn(z);
        }
    }
}
