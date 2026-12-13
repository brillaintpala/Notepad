package com.zui.notes.main.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.EditActivity;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import com.zui.notes.utils.SettingsUtils;
import com.zui.notes.utils.SystemProps;
import java.util.HashMap;
import zui.util.CommonUtils;

/* JADX INFO: loaded from: classes2.dex */
public class FloatingViewUtils {
    private static final float DEFAULT_FLOATINGVIEW_WIDTH = 605.0f;
    private static final float FLOAT_VIEW_TRANSPARENT = 0.3f;
    private static final int INPUT_TYPE_HIGHLIGHTER = 1;
    private static final int INPUT_TYPE_PEN = 0;
    private static final int TOOLBAR_GAP = 50;
    private static final int WRITE_DISABLE = 153;
    private static final int WRITE_ENABLE = 255;
    public static boolean isEditActivity = false;
    private CheckBox autoShapeBtn;
    private ImageView back;
    private View colorLeftDivider;
    private View colorRightDivider;
    private Activity context;
    private int direction;
    private int dpToInt;
    private View dragView;
    private int dragViewWidth;
    private View floatView;
    private boolean floatWindowView;
    private boolean isScreenOffEditActivity;
    private boolean isShowWrite;
    private ImageView keyboard;
    private LayoutInflater layoutInflater;
    private WindowManager.LayoutParams layoutParams;
    private OnToolbarListener listener;
    private int longSide;
    private ImageView mBottomLlEditActivityIvCheck;
    private boolean mIsPerformLongClick;
    private boolean mModeNight;
    private ImageView mPhoneEditActivityIvCheck;
    private ImageView mPortraitEditActivityIvCheck;
    private CheckBox[] mToolsCheckbox;
    private int magrinScreenLeft;
    private ImageView next;
    private View nextRightDivider;
    private CheckBox noteColor;
    private ImageView noteMore;
    private OnTouchCallBack onTouchCallBack;
    private CheckBox penBtn;
    private boolean penFlag;
    private CheckBox rubberBtn;
    private boolean rubberFlag;
    private int screenHeight;
    private int screenWidth;
    private CheckBox selectLoopBtn;
    private int shortSide;
    private View showFloatView;
    private View[] spacerIcons;
    private View[] spacerLines;
    private LinearLayout toolbar;
    private int viewGravity;
    private boolean visibilityFlag;
    private WindowManager windowManager;
    private CheckBox writingBtn;
    private boolean writingIsChecked;

    public interface OnToolbarListener {
        void onAutoShapeChangeListener(View view, boolean z);

        void onAutoShapeClickListener(View view, boolean z);

        void onBackClickListener(View view);

        void onColorClickListener(View view);

        void onKeyboardListener(View view);

        void onLoopClickListener(View view);

        void onMoreClickListener(View view);

        void onNextClickListener(View view);

        void onPenClickListener(View view, boolean z);

        void onRubberClickListener(View view, boolean z);

        void onWritingChangeListener(View view, boolean z);

        void onWritingListener(View view);
    }

    public interface OnTouchCallBack {
        void onToolbarTouch();

        void selectLoop();
    }

    public void updateView() {
    }

    public boolean isShowWrite() {
        if (CommonUtils.isPadProduct()) {
            return this.isShowWrite;
        }
        return false;
    }

    public Context getThemeContext() {
        if (isEditActivity && !ModeNightUtils.isModeNight()) {
            Activity activity = this.context;
            if ((activity instanceof EditActivity) && ((EditActivity) activity).isScreenOff()) {
                return Utils.getDarkContext(this.context);
            }
        }
        if (isEditActivity) {
            return this.context;
        }
        return ApplicationContext.context;
    }

    public void setShowWrite(boolean z) {
        this.isShowWrite = z;
    }

    private FloatingViewUtils() {
        this.penFlag = false;
        this.floatWindowView = false;
        this.rubberFlag = false;
        this.visibilityFlag = false;
        this.isScreenOffEditActivity = false;
        this.writingIsChecked = false;
        this.isShowWrite = true;
    }

    public void updateToolbarWidth(int i) {
        WindowManager.LayoutParams layoutParams;
        if (this.windowManager == null || this.showFloatView == null || (layoutParams = this.layoutParams) == null) {
            return;
        }
        layoutParams.x = 0;
        this.layoutParams.width = i;
        if (this.floatView.isAttachedToWindow()) {
            this.windowManager.updateViewLayout(this.floatView, this.layoutParams);
        }
    }

    private void initView(Context context) {
        this.layoutInflater = LayoutInflater.from(context);
        if (ScreenUtils.isLargeScreenMode(context) && ScreenUtils.getScreenMin(context, this.screenWidth) && this.screenWidth > this.dpToInt) {
            this.floatView = this.layoutInflater.inflate(R.layout.layout_toolbar, (ViewGroup) null);
            this.floatWindowView = false;
            Logger.d("Current layout is layout_toolbar");
        } else {
            this.floatView = this.layoutInflater.inflate(R.layout.layout_toolbar_float_window, (ViewGroup) null);
            this.floatWindowView = true;
            Logger.d("Current layout is layout_toolbar_float_window");
        }
        Logger.d("initView floatWindowView = " + this.floatWindowView);
        View view = this.floatView;
        if (view == null) {
            Logger.e("showFloatingWindow floatView is null");
            return;
        }
        if (!this.floatWindowView) {
            view.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils.1
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    Logger.e("onSystemUiVisibilityChange visibility = " + i);
                    View view2 = FloatingViewUtils.this.floatView;
                    if (FloatingViewUtils.this.floatWindowView || view2 == null || !view2.isAttachedToWindow() || FloatingViewUtils.this.direction != 48) {
                        return;
                    }
                    FloatingViewUtils.this.updateViewPosition(true);
                }
            });
        }
        LinearLayout linearLayout = (LinearLayout) this.floatView.findViewById(R.id.note_toolbar);
        this.toolbar = linearLayout;
        if (this.floatWindowView) {
            this.floatView.setBackground(getThemeContext().getResources().getDrawable(R.drawable.note_toolbar_shape_phone));
        } else if (linearLayout != null) {
            linearLayout.setBackground(getThemeContext().getDrawable(R.drawable.note_toolbar_shape));
        }
        this.dragView = this.floatView.findViewById(R.id.note_toolbar_drag_view);
        this.penBtn = (CheckBox) this.floatView.findViewById(R.id.toolbar_pen);
        this.rubberBtn = (CheckBox) this.floatView.findViewById(R.id.toolbar_rubber);
        this.selectLoopBtn = (CheckBox) this.floatView.findViewById(R.id.select_loop);
        this.autoShapeBtn = (CheckBox) this.floatView.findViewById(R.id.autoshape);
        this.writingBtn = (CheckBox) this.floatView.findViewById(R.id.writing);
        this.noteColor = (CheckBox) this.floatView.findViewById(R.id.color_normal);
        this.back = (ImageView) this.floatView.findViewById(R.id.note_back);
        setBackEnable(false);
        this.next = (ImageView) this.floatView.findViewById(R.id.note_next);
        setNextEnable(false);
        this.keyboard = (ImageView) this.floatView.findViewById(R.id.note_keyboard);
        this.noteMore = (ImageView) this.floatView.findViewById(R.id.note_more);
        this.colorLeftDivider = this.floatView.findViewById(R.id.divider_color_left);
        this.colorRightDivider = this.floatView.findViewById(R.id.divider_color_right);
        this.nextRightDivider = this.floatView.findViewById(R.id.divider_next_right);
        this.mToolsCheckbox = new CheckBox[]{this.penBtn, this.rubberBtn, this.selectLoopBtn, this.autoShapeBtn, this.writingBtn};
        this.spacerIcons = new View[]{this.floatView.findViewById(R.id.spacer_icon_one), this.floatView.findViewById(R.id.spacer_icon_two), this.floatView.findViewById(R.id.spacer_icon_three), this.floatView.findViewById(R.id.spacer_icon_four), this.floatView.findViewById(R.id.spacer_icon_five), this.floatView.findViewById(R.id.spacer_icon_six)};
        this.spacerLines = new View[]{this.floatView.findViewById(R.id.spacer_line_one), this.floatView.findViewById(R.id.spacer_line_two), this.floatView.findViewById(R.id.spacer_line_three), this.floatView.findViewById(R.id.spacer_line_four), this.floatView.findViewById(R.id.spacer_line_five), this.floatView.findViewById(R.id.spacer_line_six)};
    }

    public static FloatingViewUtils getInstance() {
        Logger.i("getInstance isEditActivity " + isEditActivity);
        if (isEditActivity) {
            if (InstanceHolder.sInstanceEditActivity == null) {
                FloatingViewUtils unused = InstanceHolder.sInstanceEditActivity = new FloatingViewUtils();
            }
            return InstanceHolder.sInstanceEditActivity;
        }
        if (InstanceHolder.sInstanceEditActivity != null) {
            FloatingViewUtils unused2 = InstanceHolder.sInstanceEditActivity = null;
        }
        return InstanceHolder.sInstance;
    }

    public void init(Activity activity) {
        synchronized (this) {
            this.context = activity;
            if (this.windowManager != null) {
                return;
            }
            this.windowManager = (WindowManager) activity.getSystemService("window");
            this.dpToInt = (int) TypedValue.applyDimension(1, DEFAULT_FLOATINGVIEW_WIDTH, activity.getResources().getDisplayMetrics());
            this.screenWidth = activity.getResources().getDisplayMetrics().widthPixels;
            this.screenHeight = activity.getResources().getDisplayMetrics().heightPixels;
            this.mModeNight = ModeNightUtils.isModeNight();
            Logger.i("FloatingViewUtils screenWidth = " + this.screenWidth + " ,screenHeight = " + this.screenHeight + " dpToInt = " + this.dpToInt);
            this.longSide = getDimension(R.dimen.floatview_normal_width);
            this.shortSide = getDimension(R.dimen.floatview_normal_height);
            this.dragViewWidth = getDimension(R.dimen.floatview_drag_width);
            this.visibilityFlag = false;
            initView(activity);
            initData();
            initListener();
        }
    }

    private void initListener() {
        this.penBtn.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m321lambda$initListener$0$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.penBtn.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m322lambda$initListener$1$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.autoShapeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m332lambda$initListener$2$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.autoShapeBtn.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m333lambda$initListener$3$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.rubberBtn.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m334lambda$initListener$4$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.rubberBtn.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m335lambda$initListener$5$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.noteMore.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m336lambda$initListener$6$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.noteMore.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m337lambda$initListener$7$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.noteColor.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m338lambda$initListener$8$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.back.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m339lambda$initListener$9$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.back.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m323lambda$initListener$10$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.next.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m324lambda$initListener$11$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.next.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m325lambda$initListener$12$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.selectLoopBtn.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m326lambda$initListener$13$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.selectLoopBtn.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m327lambda$initListener$14$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.writingBtn.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m328lambda$initListener$15$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.writingBtn.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m329lambda$initListener$16$comzuinotesmainutilsFloatingViewUtils(view, motionEvent);
            }
        });
        this.keyboard.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m330lambda$initListener$17$comzuinotesmainutilsFloatingViewUtils(view);
            }
        });
        this.autoShapeBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m331lambda$initListener$18$comzuinotesmainutilsFloatingViewUtils(compoundButton, z);
            }
        });
        this.writingBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.zui.notes.main.utils.FloatingViewUtils$$ExternalSyntheticLambda10
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.onWritingChange(compoundButton, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initListener$0$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m321lambda$initListener$0$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onPenClickListener(view, true);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$1$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m322lambda$initListener$1$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onPenClickListener(view, true);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$2$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m332lambda$initListener$2$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onAutoShapeClickListener(view, true);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$3$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m333lambda$initListener$3$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onAutoShapeClickListener(view, true);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$4$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m334lambda$initListener$4$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onRubberClickListener(view, true);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$5$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m335lambda$initListener$5$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onRubberClickListener(view, true);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$6$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m336lambda$initListener$6$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onMoreClickListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$7$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m337lambda$initListener$7$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onMoreClickListener(view);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$8$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m338lambda$initListener$8$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onColorClickListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$9$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m339lambda$initListener$9$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onBackClickListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$10$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m323lambda$initListener$10$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onBackClickListener(view);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$11$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m324lambda$initListener$11$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onNextClickListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$12$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m325lambda$initListener$12$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onNextClickListener(view);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$13$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m326lambda$initListener$13$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onLoopClickListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$14$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m327lambda$initListener$14$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        this.listener.onLoopClickListener(view);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$15$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m328lambda$initListener$15$comzuinotesmainutilsFloatingViewUtils(View view) {
        Logger.d("writingBtn onClick");
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onWritingListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$16$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ boolean m329lambda$initListener$16$comzuinotesmainutilsFloatingViewUtils(View view, MotionEvent motionEvent) {
        if (!isWritingChecked() || motionEvent.getActionMasked() != 3) {
            return false;
        }
        onWritingChange((CompoundButton) view, false);
        return true;
    }

    /* JADX INFO: renamed from: lambda$initListener$17$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m330lambda$initListener$17$comzuinotesmainutilsFloatingViewUtils(View view) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onKeyboardListener(view);
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$18$com-zui-notes-main-utils-FloatingViewUtils, reason: not valid java name */
    /* synthetic */ void m331lambda$initListener$18$comzuinotesmainutilsFloatingViewUtils(CompoundButton compoundButton, boolean z) {
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onAutoShapeChangeListener(compoundButton, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWritingChange(CompoundButton compoundButton, boolean z) {
        this.writingIsChecked = z;
        Logger.d("writingBtn onCheckedChanged isChecked: " + z);
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            onToolbarListener.onWritingChangeListener(compoundButton, z);
            if (z) {
                this.penBtn.setChecked(false);
                this.rubberBtn.setChecked(false);
                this.selectLoopBtn.setChecked(false);
                this.autoShapeBtn.setChecked(false);
                this.penFlag = false;
                this.rubberFlag = false;
                return;
            }
            if (this.penBtn.isChecked() || this.rubberBtn.isChecked() || this.selectLoopBtn.isChecked() || this.autoShapeBtn.isChecked()) {
                return;
            }
            this.listener.onPenClickListener(this.penBtn, true);
        }
    }

    public boolean getWritingIsChecked() {
        return this.writingIsChecked;
    }

    private void initData() {
        setWritingEnable(Utils.isWritingEnable(this.context));
    }

    public void setEnable(View view, boolean z) {
        if (view != null) {
            if (z) {
                view.getBackground().setAlpha(255);
            } else {
                view.getBackground().setAlpha(WRITE_DISABLE);
            }
            view.setEnabled(z);
        }
    }

    public void setContext(Activity activity) {
        synchronized (this) {
            this.context = activity;
            if (activity == null) {
                Logger.e("setContext is null", new Throwable("set null context"));
            }
        }
    }

    private int getDimension(int i) {
        return (int) this.context.getResources().getDimension(i);
    }

    public void dealPenInWhenGraffiti(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            changeFloatAlpha(false);
        } else {
            changeFloatAlpha(checkInFloatView((int) motionEvent.getRawX(), (int) motionEvent.getRawY()));
        }
    }

    private boolean checkInFloatView(int i, int i2) {
        if (this.floatView != null) {
            return getFloatViewRect().contains(i, i2);
        }
        return false;
    }

    public Rect getFloatViewRect() {
        Rect rect = new Rect();
        View view = this.floatView;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            rect.left = iArr[0];
            rect.top = iArr[1];
            rect.right = rect.left + this.floatView.getWidth();
            rect.bottom = rect.top + this.floatView.getHeight();
        }
        return rect;
    }

    private void changeFloatAlpha(boolean z) {
        View view = this.floatView;
        if (view != null) {
            float f = z ? FLOAT_VIEW_TRANSPARENT : 1.0f;
            if (view.getAlpha() != f) {
                Logger.i("setAlpha: " + f + "; isInFloatView: " + z);
                this.floatView.setAlpha(f);
            }
        }
    }

    public void showFloatingWindow() {
        View view = this.floatView;
        if (view == null) {
            Logger.d("floatView is null");
            return;
        }
        this.showFloatView = view;
        if (view.getParent() != null) {
            if (this.floatView.getVisibility() == 8) {
                this.floatView.setVisibility(0);
                return;
            }
            return;
        }
        if (this.floatView.isAttachedToWindow()) {
            Logger.e("floatView isAttachedToWindow");
            this.windowManager.removeView(this.floatView);
        }
        if (!this.floatWindowView) {
            this.floatView.setOnTouchListener(new FloatingOnTouchListener());
        } else {
            this.floatView.setOnTouchListener(null);
        }
        this.layoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            this.layoutParams.type = 2;
        }
        updateToolbarParams(!this.floatWindowView);
        this.layoutParams.flags = 552;
        this.layoutParams.format = 1;
        updateViewPosition(false);
        Logger.d("layoutParams ==> " + this.layoutParams);
        if (this.floatWindowView) {
            if (this.toolbar.getOrientation() != 0) {
                this.toolbar.setOrientation(0);
            }
            setViewGravity(80);
        }
        try {
            this.windowManager.addView(this.floatView, this.layoutParams);
        } catch (Exception e) {
            Logger.e("exception: " + e.getMessage());
        }
        Logger.i("showFloatingWindow addView current theme is dark " + ModeNightUtils.isModeNight());
    }

    private void updateToolbarParams(boolean z) {
        if (z) {
            this.layoutParams.gravity = 51;
            this.layoutParams.x = (this.screenWidth - this.longSide) / 2;
            int navigationBarHeight = ScreenUtils.getNavigationBarHeight(this.context);
            int statusBarHeight = ScreenUtils.setStatusBarHeight(this.context);
            boolean zIsHasNavigationBar = CommonUtils.isHasNavigationBar();
            if (zIsHasNavigationBar) {
                this.layoutParams.y = ((this.screenHeight - this.shortSide) - 50) - statusBarHeight;
            } else {
                this.layoutParams.y = (((this.screenHeight - this.shortSide) - 50) - navigationBarHeight) - statusBarHeight;
            }
            Logger.d("isHasNavigationBar=" + zIsHasNavigationBar + ", screenHeight=" + this.screenHeight + ", shortSide=" + this.shortSide + ", TOOLBAR_GAP=50, navigationBarHeight=" + navigationBarHeight + ", statusBarHeight=" + statusBarHeight + ", layoutParams.y=" + this.layoutParams.y);
            setViewGravity(80);
            if (this.direction == 0) {
                this.direction = 80;
            }
            this.layoutParams.width = -2;
            this.layoutParams.height = -2;
            return;
        }
        this.layoutParams.gravity = 80;
        this.layoutParams.width = -1;
        this.layoutParams.height = -2;
    }

    public void unInit() {
        hideFloatWindow();
        synchronized (this) {
            this.context = null;
            this.windowManager = null;
        }
        Logger.i("unInit FloatingViewUtils");
    }

    public void hideFloatWindow() {
        if (this.showFloatView != null) {
            View view = this.floatView;
            if (view != null) {
                if (view.isAttachedToWindow()) {
                    this.windowManager.removeViewImmediate(this.floatView);
                } else {
                    this.floatView.setVisibility(8);
                }
            }
            this.showFloatView = null;
        }
        if (this.visibilityFlag) {
            this.visibilityFlag = false;
        }
        Logger.d("hideFloatWindow");
    }

    public boolean isCreatFloatWindow() {
        if (this.windowManager != null) {
            return (this.showFloatView != null || (this.floatView != null && this.visibilityFlag)) && this.layoutParams != null;
        }
        return false;
    }

    public void setPenClickListener(View.OnClickListener onClickListener) {
        CheckBox checkBox = this.penBtn;
        if (checkBox == null) {
            Logger.e("setPenClickListener pen is null");
        } else {
            checkBox.setOnClickListener(onClickListener);
        }
    }

    public void selectToolbar(int i) {
        if (!isCreatFloatWindow()) {
            Logger.i("selectToolbar isCreatFloatWindow is false,return!");
            return;
        }
        if (i == R.id.toolbar_pen) {
            this.penBtn.setChecked(true);
            this.rubberBtn.setChecked(false);
            this.selectLoopBtn.setChecked(false);
            this.autoShapeBtn.setChecked(false);
            this.writingBtn.setChecked(false);
            this.penFlag = true;
            this.rubberFlag = false;
            return;
        }
        if (i == R.id.toolbar_rubber) {
            this.penBtn.setChecked(false);
            this.rubberBtn.setChecked(true);
            this.selectLoopBtn.setChecked(false);
            this.autoShapeBtn.setChecked(false);
            this.writingBtn.setChecked(false);
            this.penFlag = false;
            this.rubberFlag = true;
            return;
        }
        if (i == R.id.select_loop) {
            this.penBtn.setChecked(false);
            this.rubberBtn.setChecked(false);
            this.selectLoopBtn.setChecked(true);
            this.autoShapeBtn.setChecked(false);
            this.writingBtn.setChecked(false);
            this.penFlag = false;
            this.rubberFlag = false;
            return;
        }
        if (i == R.id.autoshape) {
            this.penBtn.setChecked(false);
            this.rubberBtn.setChecked(false);
            this.selectLoopBtn.setChecked(false);
            this.autoShapeBtn.setChecked(true);
            this.writingBtn.setChecked(false);
            this.penFlag = false;
            this.rubberFlag = false;
            return;
        }
        if (i == R.id.writing) {
            this.penBtn.setChecked(false);
            this.rubberBtn.setChecked(false);
            this.selectLoopBtn.setChecked(false);
            this.autoShapeBtn.setChecked(false);
            this.writingBtn.setChecked(true);
            this.penFlag = false;
            this.rubberFlag = false;
        }
    }

    public boolean getSelectToolbar(int i) {
        return i == R.id.autoshape;
    }

    public void setPenSelected() {
        if (this.penBtn != null) {
            selectToolbar(R.id.toolbar_pen);
        }
    }

    public void setWritingEnable(boolean z) {
        CheckBox checkBox = this.writingBtn;
        if (checkBox != null) {
            checkBox.setEnabled(z);
        }
    }

    public void setWritingChecked(boolean z) {
        CheckBox checkBox = this.writingBtn;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
    }

    public boolean isWritingChecked() {
        CheckBox checkBox = this.writingBtn;
        if (checkBox != null) {
            return checkBox.isChecked();
        }
        return false;
    }

    public void setColorBackground(LayerDrawable layerDrawable) {
        CheckBox checkBox = this.noteColor;
        if (checkBox != null) {
            checkBox.setBackground(layerDrawable);
        }
    }

    public void setRubberBackground(Drawable drawable) {
        CheckBox checkBox = this.rubberBtn;
        if (checkBox != null) {
            checkBox.setBackground(drawable);
        }
    }

    public void setPenSelect(boolean z) {
        if (!isCreatFloatWindow()) {
            Logger.i("setPenSelect isCreatFloatWindow is false,return!");
            return;
        }
        if (z) {
            CheckBox checkBox = this.noteColor;
            if (checkBox != null) {
                checkBox.setBackground(ApplicationContext.context.getDrawable(R.drawable.color_ischeck_toolbar));
            }
            CheckBox checkBox2 = this.penBtn;
            if (checkBox2 != null) {
                checkBox2.setChecked(false);
            }
            CheckBox checkBox3 = this.rubberBtn;
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
            }
            CheckBox checkBox4 = this.selectLoopBtn;
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
        }
    }

    public void setPenBackground(Drawable drawable) {
        CheckBox checkBox = this.penBtn;
        if (checkBox != null) {
            checkBox.setBackground(drawable);
        }
    }

    public void setRubberCheck(boolean z) {
        CheckBox checkBox = this.rubberBtn;
        if (checkBox != null) {
            checkBox.setChecked(z);
        }
    }

    public void setBackEnable(boolean z) {
        ImageView imageView = this.back;
        if (imageView != null) {
            setEnable(imageView, z);
        }
    }

    public void setNextEnable(boolean z) {
        ImageView imageView = this.next;
        if (imageView != null) {
            setEnable(imageView, z);
        }
    }

    public void setWriteVisibility(int i) {
        CheckBox checkBox = this.writingBtn;
        if (checkBox != null) {
            checkBox.setVisibility(i);
        }
    }

    private class FloatingOnTouchListener implements View.OnTouchListener {
        private boolean isMoved;
        private boolean isScroll;
        private int startX;
        private int startY;
        private int x;
        private int y;

        private FloatingOnTouchListener() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0070  */
        /* JADX WARN: Code duplicated, block: B:18:0x008c  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int rawX;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.x = (int) motionEvent.getRawX();
                this.y = (int) motionEvent.getRawY();
                int[] iArr = new int[2];
                if (FloatingViewUtils.this.context != null && FloatingViewUtils.this.context.getWindow() != null && FloatingViewUtils.this.context.getWindow().getDecorView() != null) {
                    FloatingViewUtils.this.context.getWindow().getDecorView().getLocationOnScreen(iArr);
                    FloatingViewUtils.this.magrinScreenLeft = iArr[0];
                    this.isMoved = false;
                    this.isScroll = false;
                    this.startX = (int) motionEvent.getRawX();
                    this.startY = (int) motionEvent.getRawY();
                    FloatingViewUtils.this.toolbar.setVisibility(8);
                    FloatingViewUtils.this.dragView.setVisibility(0);
                    FloatingViewUtils.this.layoutParams.x = (this.startX - (FloatingViewUtils.this.dragViewWidth / 2)) - FloatingViewUtils.this.magrinScreenLeft;
                    if (DeviceUtils.isPCMode()) {
                        FloatingViewUtils.this.layoutParams.y = this.startY - (FloatingViewUtils.this.dragViewWidth / 2);
                    } else {
                        FloatingViewUtils.this.layoutParams.y = (this.startY - ScreenUtils.getStatusBarHeight(FloatingViewUtils.this.context)) - (FloatingViewUtils.this.dragViewWidth / 2);
                    }
                    FloatingViewUtils.this.windowManager.updateViewLayout(view, FloatingViewUtils.this.layoutParams);
                }
            } else if (action == 1) {
                rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                if (Math.abs(this.startX - rawX) < 1 || Math.abs(this.startY - rawY) >= 1) {
                    this.isMoved = true;
                }
                autoView(view);
                FloatingViewUtils.this.dragView.setVisibility(8);
                FloatingViewUtils.this.toolbar.setVisibility(0);
            } else if (action == 2) {
                int rawX2 = (int) motionEvent.getRawX();
                int rawY2 = (int) motionEvent.getRawY();
                int i = rawX2 - this.x;
                int i2 = rawY2 - this.y;
                this.x = rawX2;
                this.y = rawY2;
                FloatingViewUtils.this.layoutParams.x += i;
                FloatingViewUtils.this.layoutParams.y += i2;
                if (FloatingViewUtils.this.onTouchCallBack != null) {
                    FloatingViewUtils.this.onTouchCallBack.onToolbarTouch();
                }
                FloatingViewUtils.this.windowManager.updateViewLayout(view, FloatingViewUtils.this.layoutParams);
                this.isScroll = true;
            } else if (action == 3) {
                rawX = (int) motionEvent.getRawX();
                int rawY3 = (int) motionEvent.getRawY();
                if (Math.abs(this.startX - rawX) < 1) {
                    this.isMoved = true;
                } else {
                    this.isMoved = true;
                }
                autoView(view);
                FloatingViewUtils.this.dragView.setVisibility(8);
                FloatingViewUtils.this.toolbar.setVisibility(0);
            }
            return this.isMoved;
        }

        private void autoView(View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Logger.d("Float location[0] =====> " + iArr[0]);
            Logger.d("Float location[1] =====> " + iArr[1]);
            FloatingViewUtils floatingViewUtils = FloatingViewUtils.this;
            floatingViewUtils.direction = ScreenUtils.getDirection(floatingViewUtils.context, iArr[0] - FloatingViewUtils.this.magrinScreenLeft, iArr[1]);
            Logger.d("Float direction =====> " + FloatingViewUtils.this.direction);
            FloatingViewUtils.this.updateViewPosition(true);
        }
    }

    public void updateViewPosition(boolean z) {
        View floatView = getFloatView();
        if (floatView == null) {
            Logger.e("getFloatView is null");
            return;
        }
        this.screenWidth = this.context.getResources().getDisplayMetrics().widthPixels;
        if (Build.VERSION.SDK_INT >= 30) {
            this.screenHeight = this.windowManager.getCurrentWindowMetrics().getBounds().height();
        } else {
            this.screenHeight = this.context.getResources().getDisplayMetrics().heightPixels;
        }
        if (this.floatWindowView) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        int i = this.direction;
        int i2 = 50;
        if (i != 3) {
            if (i == 5) {
                this.layoutParams.x = (this.screenWidth - this.shortSide) - 50;
                this.layoutParams.y = ((this.screenHeight - this.longSide) / 2) - (SystemProps.isPCModeNew(this.context) ? 0 : ResUtils.getDimensionPixelSize(R.dimen.dp_12));
                updateViewOrientation(1);
                this.toolbar.setOrientation(1);
                setViewGravity(5);
                map.put("position", "4");
                sendEvent(map);
            } else if (i == 48) {
                this.layoutParams.x = (this.context.getResources().getDisplayMetrics().widthPixels - ((int) this.context.getResources().getDimension(R.dimen.floatview_normal_width))) / 2;
                this.layoutParams.y = 50;
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        Insets insets = this.context.getWindowManager().getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.statusBars());
                        int iAbs = 82 - Math.abs(insets.bottom - insets.top);
                        if (iAbs < 0) {
                            iAbs = 0;
                        }
                        Logger.i("top enter computer statusBarInsets offsetY = " + iAbs);
                        i2 = iAbs;
                    } catch (Exception unused) {
                    }
                }
                if (SystemProps.isPCMode()) {
                    this.layoutParams.y += ScreenUtils.getStatusBarHeight(this.context);
                    Logger.i("top enter computer layoutParams.y = " + this.layoutParams.y);
                } else {
                    this.layoutParams.y = i2;
                }
                updateViewOrientation(0);
                setViewGravity(48);
                map.put("position", "1");
                sendEvent(map);
            } else if (i == 80) {
                this.layoutParams.x = (this.context.getResources().getDisplayMetrics().widthPixels - ((int) this.context.getResources().getDimension(R.dimen.floatview_normal_width))) / 2;
                int navigationBarHeight = ScreenUtils.getNavigationBarHeight(this.context);
                int statusBarHeight = ScreenUtils.setStatusBarHeight(this.context);
                boolean zIsHasNavigationBar = CommonUtils.isHasNavigationBar();
                this.layoutParams.y = (((this.screenHeight - this.shortSide) - navigationBarHeight) - statusBarHeight) - ResUtils.getDimensionPixelSize(R.dimen.dp_5);
                Logger.i("isHasNavigationBar=" + zIsHasNavigationBar + ", screenHeight=" + this.screenHeight + ", shortSide=" + this.shortSide + ", navigationBarHeight=" + navigationBarHeight + ", statusBarHeight=" + statusBarHeight + ", layoutParams.y=" + this.layoutParams.y + ", isPCMode = " + SystemProps.isPCModeNew(this.context));
                updateViewOrientation(0);
                setViewGravity(80);
                map.put("position", "2");
                sendEvent(map);
            }
        } else {
            this.layoutParams.x = 50;
            this.layoutParams.y = (this.screenHeight - this.longSide) / 2;
            updateViewOrientation(1);
            setViewGravity(3);
            map.put("position", "3");
            sendEvent(map);
        }
        if (z && floatView.isAttachedToWindow()) {
            this.windowManager.updateViewLayout(floatView, this.layoutParams);
        }
        Rect floatViewRect = getFloatViewRect();
        Logger.d("updateViewPosition rect: " + floatViewRect.flattenToString());
        SettingsUtils.setNoteFloatViewLocation(Constants.NOTE_FLOAT_VIEW_LOCATION, floatViewRect.flattenToString());
    }

    private void updateViewOrientation(int i) {
        int dimension = (int) this.context.getResources().getDimension(R.dimen.floatview_normal_width);
        int dimension2 = (int) this.context.getResources().getDimension(R.dimen.floatview_normal_height);
        int dimension3 = (int) this.context.getResources().getDimension(R.dimen.dp_1);
        int dimension4 = (int) this.context.getResources().getDimension(R.dimen.dp_20);
        if (i == 1) {
            updateToolbarSize(dimension2, dimension, dimension4, dimension3);
        } else {
            updateToolbarSize(dimension, dimension2, dimension3, dimension4);
        }
        this.toolbar.setOrientation(i);
    }

    private void updateToolbarSize(int i, int i2, int i3, int i4) {
        int dimension = (int) this.context.getResources().getDimension(R.dimen.floatview_icon_width);
        int dimension2 = (int) this.context.getResources().getDimension(R.dimen.floatview_icon_space);
        int dimension3 = (int) this.context.getResources().getDimension(R.dimen.floatview_line_space);
        setViewSize(this.toolbar, i, i2);
        setViewsSize(i3, i4, this.colorLeftDivider, this.colorRightDivider, this.nextRightDivider);
        setViewsSize(dimension, dimension, this.penBtn, this.rubberBtn, this.selectLoopBtn, this.autoShapeBtn, this.writingBtn, this.noteColor, this.back, this.next, this.keyboard, this.noteMore);
        setViewsSize(dimension2, dimension2, this.spacerIcons);
        setViewsSize(dimension3, dimension3, this.spacerLines);
        Logger.i("Current toolBar width: " + i + ", height: " + i2);
    }

    private void setViewsSize(int i, int i2, View... viewArr) {
        for (View view : viewArr) {
            setViewSize(view, i, i2);
        }
    }

    private void setViewSize(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    private void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent("ZSL107", map);
        Logger.d("UeAnalyze ZSL107 floatBall: " + map);
    }

    public void updateDirection(boolean z) {
        if (this.direction == 0) {
            if (z) {
                this.direction = 48;
            } else {
                this.direction = 80;
            }
        }
    }

    public View getFloatView() {
        return this.showFloatView;
    }

    public int getDirection() {
        return this.direction;
    }

    public void setDirection(int i) {
        this.direction = i;
    }

    private void setFloatViewAlpha(float f, float f2) {
        Logger.d("setFloatViewAlpha x:" + f + " ;y:" + f2);
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        if (getFloatView() == null) {
            Logger.e("setFloatViewAlpha getFloatView() is null");
            return;
        }
        WindowManager.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams == null || f <= layoutParams.x || f >= this.layoutParams.x + this.layoutParams.width || f2 <= this.layoutParams.y || f2 >= this.layoutParams.y + this.layoutParams.height) {
            return;
        }
        Logger.d("setFloatViewAlpha setAlpha 0.5f");
        this.floatView.setAlpha(0.5f);
    }

    public int getViewGravity() {
        return this.viewGravity;
    }

    public void setViewGravity(int i) {
        this.viewGravity = i;
    }

    public void setOnTouchClickListener(OnTouchCallBack onTouchCallBack) {
        this.onTouchCallBack = onTouchCallBack;
    }

    private static class InstanceHolder {
        private static final FloatingViewUtils sInstance = new FloatingViewUtils();
        private static FloatingViewUtils sInstanceEditActivity = null;

        private InstanceHolder() {
        }
    }

    public boolean isPenFlag() {
        return this.penFlag;
    }

    public boolean isRubberFlag() {
        return this.rubberFlag;
    }

    public void setBottomLlEditActivityIvCheck(ImageView imageView) {
        this.mBottomLlEditActivityIvCheck = imageView;
    }

    public ImageView getBottomLlEditActivityIvCheck() {
        return this.mBottomLlEditActivityIvCheck;
    }

    public void setPortraitEditActivityIvCheck(ImageView imageView) {
        this.mPortraitEditActivityIvCheck = imageView;
    }

    public ImageView getPortraitEditActivityIvCheck() {
        return this.mPortraitEditActivityIvCheck;
    }

    public void setPhoneEditActivityIvCheck(ImageView imageView) {
        this.mPhoneEditActivityIvCheck = imageView;
    }

    public ImageView getPhoneEditActivityIvCheck() {
        return this.mPhoneEditActivityIvCheck;
    }

    public void setIsPerformLongClick(boolean z) {
        this.mIsPerformLongClick = z;
    }

    public boolean getIsPerformLongClick() {
        return this.mIsPerformLongClick;
    }

    public void setOnItemClickListener(OnToolbarListener onToolbarListener) {
        this.listener = onToolbarListener;
    }

    public void setDarkModeOrBrightMode(int i, int i2, int i3, int i4, int i5, int i6) {
        if (!isCreatFloatWindow()) {
            Logger.d("setDarkModeOrBrightMode isCreatFloatWindow is false,return!");
            return;
        }
        if (!this.floatWindowView) {
            View view = this.floatView;
            if (view != null) {
                view.setBackground(null);
            }
            this.toolbar.setBackground(getThemeContext().getResources().getDrawable(R.drawable.note_toolbar_shape));
        } else {
            LinearLayout linearLayout = this.toolbar;
            if (linearLayout != null) {
                linearLayout.setBackground(null);
            }
            this.floatView.setBackground(getThemeContext().getResources().getDrawable(R.drawable.note_toolbar_shape_phone));
        }
        if (i == 0) {
            this.penBtn.setBackground(getThemeContext().getResources().getDrawable(R.drawable.pen_ischeck_toolbar));
        } else {
            this.penBtn.setBackground(getThemeContext().getResources().getDrawable(R.drawable.marker_pen_ischeck_toolbar));
        }
        if (i6 == R.id.rubber_type_point) {
            getInstance().setRubberBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck1));
        } else {
            getInstance().setRubberBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck2));
        }
        this.selectLoopBtn.setBackground(getThemeContext().getResources().getDrawable(R.drawable.select_ischeck_toolbar));
        this.autoShapeBtn.setBackground(getThemeContext().getResources().getDrawable(R.drawable.autoshape_ischeck_toolbar));
        this.writingBtn.setBackground(getThemeContext().getResources().getDrawable(R.drawable.writing_ischeck_toolbar));
        this.noteColor.setBackground(getThemeContext().getResources().getDrawable(R.drawable.color_ischeck_toolbar));
        this.back.setBackground(getThemeContext().getResources().getDrawable(R.drawable.drawable_graffiti_undo));
        this.next.setBackground(getThemeContext().getResources().getDrawable(R.drawable.drawable_graffiti_redo));
        this.keyboard.setBackground(getThemeContext().getResources().getDrawable(R.drawable.keyboard_ischeck_toolbar));
        this.noteMore.setBackground(getThemeContext().getResources().getDrawable(R.drawable.more));
        this.dragView.setBackground(getThemeContext().getResources().getDrawable(R.drawable.ic_floatview));
        this.floatView.postInvalidate();
        this.penBtn.setChecked(i5 == 1);
        this.rubberBtn.setChecked(i5 == 2);
        this.selectLoopBtn.setChecked(i5 == 3);
        this.autoShapeBtn.setChecked(i5 == 4);
        this.writingBtn.setChecked(i5 == 5);
        CheckBox checkBox = this.noteColor;
        checkBox.setChecked(checkBox.isChecked());
        if (i5 == 4 && i4 != 0) {
            updateToolBarColor(i4);
        } else if (i == 0 && i2 != 0) {
            updateToolBarColor(i2);
        } else if (i == 1 && i3 != 0) {
            updateToolBarColor(i3);
        }
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        OnToolbarListener onToolbarListener = this.listener;
        if (onToolbarListener != null) {
            if (this.mModeNight != zIsModeNight || isEditActivity) {
                if (i5 == 1) {
                    onToolbarListener.onPenClickListener(this.penBtn, false);
                } else if (i5 == 2) {
                    onToolbarListener.onRubberClickListener(this.rubberBtn, false);
                } else if (i5 == 3) {
                    onToolbarListener.onLoopClickListener(this.selectLoopBtn);
                } else if (i5 == 4) {
                    onToolbarListener.onAutoShapeClickListener(this.autoShapeBtn, false);
                } else if (i5 == 5) {
                    onToolbarListener.onWritingListener(this.writingBtn);
                }
                this.mModeNight = zIsModeNight;
            }
        }
    }

    private void updateToolBarColor(int i) {
        Drawable drawable = this.context.getDrawable(R.drawable.color_center);
        if (drawable != null) {
            drawable.mutate();
            drawable.setTint(ContextCompat.getColor(this.context, i));
            Drawable drawable2 = getThemeContext().getDrawable(R.drawable.color_select);
            if (drawable2 != null) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable2;
                layerDrawable.setDrawableByLayerId(R.id.center_color, drawable);
                getInstance().setColorBackground(layerDrawable);
            }
        }
    }

    public int getToolsCurrentChecked() {
        CheckBox[] checkBoxArr = this.mToolsCheckbox;
        if (checkBoxArr == null || checkBoxArr.length <= 0) {
            return -1;
        }
        int i = 0;
        while (true) {
            CheckBox[] checkBoxArr2 = this.mToolsCheckbox;
            if (i >= checkBoxArr2.length) {
                return -1;
            }
            if (checkBoxArr2[i].isChecked()) {
                return i;
            }
            i++;
        }
    }

    public void setScreenOffEditActivity(boolean z) {
        this.isScreenOffEditActivity = z;
    }

    public boolean isScreenOffEditActivity() {
        return isEditActivity && this.isScreenOffEditActivity;
    }
}
