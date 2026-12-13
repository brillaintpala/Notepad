package com.zui.notes.main.ui.guide.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.entity.NoteImage;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.ConvertJson2TextSpan;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.widget.SwipeLayout;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerAdapter extends RecyclerView.Adapter<SwipeViewHolder> {
    private static final int MAX_KEY_HIHTIGHT_SEARCH = 100;
    private Bitmap defaultBitmap;
    private Handler mComputeKeyHLStrHandler;
    private final Context mContext;
    private List<Note> mDataSet;
    private OnItemClickListener mItemClickListener;
    private OnItemLongClickListener mItemLongClickListener;
    private OnItemSlideClickListener mItemSlideClickListener;
    private OnDragOnListener mOnDragOnListener;
    private Handler mUpdateUIHandler;
    public boolean mIsLinearManager = false;
    public HashSet<Note> mSelectedItems = new HashSet<>();
    private boolean isSearchActivity = false;
    private boolean mActionMode = false;
    private boolean mCanSwipe = true;
    private String[] mFilterKeys = null;
    private int mLastSelectPosition = -1;
    private String mSelectNoteId = "";
    private HandlerThread mComputeKeyHLStrThread = new HandlerThread("computeKeyHLStrThread");

    public interface OnDragOnListener {
        void onItemDragOn(int i);
    }

    public interface OnItemClickListener {
        void onItemClick(int i);

        void onTouch(boolean z);
    }

    public interface OnItemLongClickListener {
        boolean onItemLongClick(int i);
    }

    public interface OnItemSlideClickListener {
        void onItemSlideClick(int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public RecyclerAdapter(Context context, List<Note> list) {
        this.mContext = context;
        startThread();
        Looper looper = this.mComputeKeyHLStrThread.getLooper();
        if (looper != null) {
            this.mComputeKeyHLStrHandler = new Handler(looper) { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    KeyHighlightObj keyHighlightObj = (KeyHighlightObj) message.obj;
                    if (keyHighlightObj != null) {
                        RecyclerAdapter.this.setKeyHighlightInThread(keyHighlightObj.mTextView, keyHighlightObj.mText);
                    }
                }
            };
        }
        this.mUpdateUIHandler = new Handler(Looper.getMainLooper()) { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                KeyHighlightObj keyHighlightObj = (KeyHighlightObj) message.obj;
                if (keyHighlightObj != null) {
                    keyHighlightObj.mTextView.setText(keyHighlightObj.mSpannable);
                }
            }
        };
        if (list == null) {
            this.mDataSet = new ArrayList();
        } else {
            this.mDataSet = list;
        }
        setDefaultBitmap(AppCompatResources.getDrawable(context, R.drawable.ic_image));
    }

    private void startThread() {
        HandlerThread handlerThread = this.mComputeKeyHLStrThread;
        if (handlerThread != null) {
            handlerThread.start();
        }
    }

    public void setDataSet(List<Note> list) {
        if (list == null) {
            this.mDataSet = new ArrayList();
        } else {
            this.mDataSet = list;
        }
        notifyDataSetChanged();
    }

    public void setCanSwipe(boolean z) {
        this.mCanSwipe = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Note> list = this.mDataSet;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String getUuid(int i) {
        Note item = getItem(i);
        return item == null ? "" : item.getUuid();
    }

    public void setmLastSelectPosition(int i) {
        this.mLastSelectPosition = i;
    }

    public void setLastSelectNoteId(String str) {
        this.mSelectNoteId = str;
    }

    public Note getSelectNote() {
        for (int i = 0; i < this.mDataSet.size(); i++) {
            Note note = this.mDataSet.get(i);
            if (!TextUtils.isEmpty(this.mSelectNoteId) && this.mSelectNoteId.equals(note.getUuid())) {
                this.mLastSelectPosition = i;
                this.mSelectNoteId = getUuid(i);
                return note;
            }
        }
        this.mLastSelectPosition = 0;
        this.mSelectNoteId = getUuid(0);
        return getItem(this.mLastSelectPosition);
    }

    public Note getSelectNoteBeforeId() {
        List<Note> list;
        if ((this.mLastSelectPosition == -1 && getItemCount() > 0) || (this.mLastSelectPosition - 1 < 0 && getItemCount() > 0)) {
            return getItem(this.mLastSelectPosition);
        }
        int i = this.mLastSelectPosition - 1;
        this.mLastSelectPosition = i;
        if (i < 0 || (list = this.mDataSet) == null || i > list.size() - 1) {
            this.mLastSelectPosition = -1;
            return null;
        }
        Note item = getItem(i);
        if (item != null) {
            this.mSelectNoteId = item.getUuid();
        }
        return item;
    }

    public int getPositionByUuid(String str) {
        if (!TextUtils.isEmpty(str) && this.mDataSet != null) {
            for (int i = 0; i < this.mDataSet.size(); i++) {
                if (str.equals(this.mDataSet.get(i).getUuid())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public Note getNoteByUuid(String str) {
        return getItem(getPositionByUuid(str));
    }

    public Note getSelectNoteAfterId() {
        List<Note> list;
        if ((this.mLastSelectPosition == -1 && getItemCount() > 0) || (this.mLastSelectPosition + 1 >= getItemCount() && getItemCount() > 0)) {
            return getItem(this.mLastSelectPosition);
        }
        int i = this.mLastSelectPosition + 1;
        this.mLastSelectPosition = i;
        if (i < 0 || (list = this.mDataSet) == null || i > list.size() - 1) {
            this.mLastSelectPosition = -1;
            return null;
        }
        Note item = getItem(i);
        if (item != null) {
            this.mSelectNoteId = item.getUuid();
        }
        return item;
    }

    public int getLastSelectPosition() {
        return this.mLastSelectPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SwipeViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new FullViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.swipe_full_layout, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SwipeViewHolder swipeViewHolder, int i) {
        swipeViewHolder.onBindViewHolder(i);
    }

    private static final class KeyHighlightObj {
        public SpannableStringBuilder mSpannable;
        public String mText;
        public TextView mTextView;

        private KeyHighlightObj() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyHighlight(TextView textView, String str) {
        Message messageObtain = Message.obtain();
        KeyHighlightObj keyHighlightObj = new KeyHighlightObj();
        keyHighlightObj.mTextView = textView;
        keyHighlightObj.mText = str;
        messageObtain.obj = keyHighlightObj;
        this.mComputeKeyHLStrHandler.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyHighlightInThread(TextView textView, String str) {
        int iIndexOf;
        Logger.d("setKeyHighlight text = " + str);
        if (str == null) {
            return;
        }
        String upperCase = str.toUpperCase(Locale.getDefault());
        HashMap map = new HashMap();
        for (String str2 : this.mFilterKeys) {
            String upperCase2 = str2.toUpperCase(Locale.getDefault());
            if (upperCase.contains(upperCase2)) {
                int length = str2.length();
                int i = 0;
                while (i < str.length() && -1 != (iIndexOf = upperCase.indexOf(upperCase2, i))) {
                    map.put(Integer.valueOf(iIndexOf), Integer.valueOf(length));
                    i = iIndexOf + length;
                    if (i > 100) {
                        break;
                    }
                }
            }
        }
        if (map.isEmpty()) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Iterator it = map.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Integer num = (Integer) it.next();
                Integer num2 = (Integer) map.get(num);
                if (num2 != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.mContext.getResources().getColor(R.color.search_highlight_color, null)), num.intValue(), num.intValue() + num2.intValue(), 33);
                }
            } else {
                KeyHighlightObj keyHighlightObj = new KeyHighlightObj();
                keyHighlightObj.mText = str;
                keyHighlightObj.mTextView = textView;
                keyHighlightObj.mSpannable = spannableStringBuilder;
                Message messageObtain = Message.obtain();
                messageObtain.obj = keyHighlightObj;
                this.mUpdateUIHandler.sendMessage(messageObtain);
                return;
            }
        }
    }

    public void setFilterKey(String str) {
        Logger.d("setFilterKey");
        if (str == null || str.isEmpty()) {
            return;
        }
        this.mFilterKeys = str.split(" ");
    }

    public boolean isEditMode() {
        return this.mActionMode;
    }

    public void setEditMode(boolean z) {
        if (z != this.mActionMode) {
            this.mActionMode = z;
            notifyDataSetChanged();
        }
    }

    public void setLayoutManager(boolean z) {
        this.mIsLinearManager = z;
    }

    public void isSearchActivity(boolean z) {
        if (z != this.isSearchActivity) {
            this.isSearchActivity = z;
            notifyDataSetChanged();
        }
    }

    public OnItemClickListener getOnItemClickListener() {
        return this.mItemClickListener;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mItemClickListener = onItemClickListener;
    }

    public void setOnDragOnListener(OnDragOnListener onDragOnListener) {
        this.mOnDragOnListener = onDragOnListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.mItemLongClickListener = onItemLongClickListener;
    }

    public void setOnItemSlideClickListener(OnItemSlideClickListener onItemSlideClickListener) {
        this.mItemSlideClickListener = onItemSlideClickListener;
    }

    public Note getItem(int i) {
        Logger.d("getItem position: " + i);
        if (i < 0 || i >= this.mDataSet.size()) {
            return null;
        }
        return this.mDataSet.get(i);
    }

    public void addSelectedNote(Note note) {
        if (note != null) {
            this.mSelectedItems.add(note);
        } else {
            Logger.e("addSelectedNote note is null!");
        }
    }

    private void setDefaultBitmap(Drawable drawable) {
        if (drawable != null) {
            this.defaultBitmap = ((BitmapDrawable) drawable).getBitmap();
        }
    }

    public void setSelectItem(int i) {
        Logger.d("setSelectItem");
        Logger.d("last pos: " + getLastSelectPosition() + " current pos: " + i);
        notifyItemChanged(getLastSelectPosition());
        notifyItemChanged(i);
        this.mSelectNoteId = getUuid(i);
        this.mLastSelectPosition = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextLineVisibility(String str, TextView textView, Boolean bool) {
        Logger.d("setTextLineVisibility");
        if (str == null) {
            textView.setVisibility(8);
        } else if (bool != null && bool.booleanValue()) {
            textView.setTextColor(ApplicationContext.context.getColor(R.color.ev_edit_activity_check_text_color));
        } else {
            textView.setTextColor(ApplicationContext.context.getColor(R.color.edit_content_text_color_u));
        }
        textView.setVisibility(0);
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckBoxVisibility(Boolean bool, View view) {
        Logger.d("setCheckBoxVisibility");
        if (bool != null) {
            if (bool.booleanValue()) {
                view.setBackground(AppCompatResources.getDrawable(ApplicationContext.context, R.drawable.checkbox_pressed));
            } else {
                view.setBackground(AppCompatResources.getDrawable(ApplicationContext.context, R.drawable.checkbox_normal));
            }
            view.setVisibility(0);
            return;
        }
        view.setVisibility(8);
    }

    class FullViewHolder extends SwipeViewHolder {
        View firstCheckBox;
        TextView getTv_content_two;
        private boolean hasImg;
        ImageView ivAiNoteState;
        ImageView ivAiNoteType;
        ImageView iv_voice;
        ImageView pic_first;
        ImageView pic_second;
        ImageView pic_third;
        View recycler_view_safeSpace;
        View secondCheckBox;
        TextView tv_content_one;
        TextView tv_title;

        FullViewHolder(View view) {
            super(view);
            Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(this.swipeLayout);
            MainActivity mainActivity = activityFromView instanceof MainActivity ? (MainActivity) activityFromView : null;
            DragBlockHelper.ViewDragInSideHelper viewDragInSideHelper = new DragBlockHelper.ViewDragInSideHelper();
            viewDragInSideHelper.initConfigureView(this.swipeLayout);
            viewDragInSideHelper.setListenerTextDragFromInSide(this.swipeLayout, new Runnable() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$FullViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m292lambda$new$0$comzuinotesmainuiguideadapterRecyclerAdapter$FullViewHolder();
                }
            }, mainActivity != null ? mainActivity.getMainViewModel() : null);
            this.pic_first = (ImageView) view.findViewById(R.id.item_picture_first);
            this.pic_second = (ImageView) view.findViewById(R.id.item_picture_second);
            this.pic_third = (ImageView) view.findViewById(R.id.item_picture_third);
            this.tv_title = (TextView) view.findViewById(R.id.item_tv_title);
            this.tv_content_one = (TextView) view.findViewById(R.id.item_tv_content_one);
            this.getTv_content_two = (TextView) view.findViewById(R.id.item_tv_content_two);
            this.iv_voice = (ImageView) view.findViewById(R.id.item_iv_voice);
            this.ivAiNoteType = (ImageView) view.findViewById(R.id.ai_note_type_iv);
            this.ivAiNoteState = (ImageView) view.findViewById(R.id.ai_note_state);
            this.recycler_view_safeSpace = view.findViewById(R.id.recycler_view_safeSpace);
            this.firstCheckBox = view.findViewById(R.id.firstCheckbox);
            this.secondCheckBox = view.findViewById(R.id.secondCheckbox);
        }

        /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$FullViewHolder, reason: not valid java name */
        /* synthetic */ void m292lambda$new$0$comzuinotesmainuiguideadapterRecyclerAdapter$FullViewHolder() {
            Object tag = this.swipeLayout.getTag(R.id.swipe_layout);
            if (!(tag instanceof Integer) || RecyclerAdapter.this.mOnDragOnListener == null) {
                return;
            }
            Integer num = (Integer) tag;
            Note item = RecyclerAdapter.this.getItem(num.intValue());
            if (item != null && !item.isAiNoteType()) {
                RecyclerAdapter.this.mOnDragOnListener.onItemDragOn(num.intValue());
            }
            RecyclerAdapter recyclerAdapter = RecyclerAdapter.this;
            recyclerAdapter.mSelectNoteId = recyclerAdapter.getUuid(num.intValue());
            RecyclerAdapter.this.mLastSelectPosition = num.intValue();
        }

        @Override // com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.SwipeViewHolder
        public void onBindViewHolder(int i) {
            this.swipeLayout.setTag(R.id.swipe_layout, Integer.valueOf(i));
            Logger.d("onBindViewHolder");
            super.onBindViewHolder(i);
            if (i == RecyclerAdapter.this.mDataSet.size() - 1) {
                this.recycler_view_safeSpace.setVisibility(0);
            } else {
                this.recycler_view_safeSpace.setVisibility(8);
            }
            Note item = RecyclerAdapter.this.getItem(i);
            if (RecyclerAdapter.this.isSearchActivity) {
                this.itemLayout.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.item_click_status));
            }
            this.tv_title.setVisibility(0);
            this.tv_title.setTextColor(ApplicationContext.context.getResources().getColor(R.color.edit_title_text_color_u));
            this.tv_content_one.setTextColor(ApplicationContext.context.getResources().getColor(R.color.edit_content_text_color_u));
            this.getTv_content_two.setTextColor(ApplicationContext.context.getResources().getColor(R.color.edit_content_text_color_u));
            if (item != null) {
                String[] strArrSplit = TextUtils.isEmpty(item.getImgFiles()) ? new String[0] : item.getImgFiles().split(",");
                String[] strArrSplit2 = TextUtils.isEmpty(item.getInkFiles()) ? new String[0] : item.getInkFiles().split(",");
                if (TextUtils.isEmpty(item.getTitle()) && !hasTxt(item.getData()) && ((strArrSplit.length > 0 && !strArrSplit[0].isEmpty()) || (strArrSplit2.length > 0 && !strArrSplit2[0].isEmpty()))) {
                    if (strArrSplit2.length > 0 && !strArrSplit2[0].isEmpty()) {
                        this.tv_title.setText(R.string.tu_ya_title);
                    } else {
                        this.tv_title.setText(R.string.no_title);
                    }
                } else if (TextUtils.isEmpty(item.getTitle()) || TextUtils.isEmpty(item.getTitle().trim())) {
                    this.tv_title.setText(R.string.new_note);
                } else {
                    this.tv_title.setText(item.getTitle().trim());
                }
                dealAiNoteType(item);
                if ((!isHasVoice(item.getData()) || !DeviceUtils.isPhone() || RecyclerAdapter.this.mIsLinearManager || !RecyclerAdapter.this.mActionMode) && isHasVoice(item.getData())) {
                    this.iv_voice.setVisibility(0);
                } else {
                    this.iv_voice.setVisibility(8);
                }
                this.tv_content_one.setVisibility(8);
                this.getTv_content_two.setVisibility(8);
                this.firstCheckBox.setVisibility(8);
                this.secondCheckBox.setVisibility(8);
                if (RecyclerAdapter.this.mFilterKeys != null) {
                    RecyclerAdapter.this.setKeyHighlight(this.tv_title, item.getTitle());
                }
                ArrayList arrayList = new ArrayList();
                setTextByJson(item);
                if (this.hasImg) {
                    RecyclerAdapter.this.findImgs(item, arrayList);
                }
                this.pic_first.setVisibility(8);
                this.pic_second.setVisibility(8);
                this.pic_third.setVisibility(8);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 == 0) {
                        this.pic_first.setScaleType(((NoteImage) arrayList.get(0)).getType() == 1 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY);
                        this.pic_first.setVisibility(0);
                        loadHomeListNoteImage(RecyclerAdapter.this.mContext, (NoteImage) arrayList.get(0), this.pic_first);
                    } else if (i2 == 1) {
                        if (RecyclerAdapter.this.mIsLinearManager) {
                            this.pic_second.setScaleType(((NoteImage) arrayList.get(1)).getType() == 1 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY);
                            this.pic_second.setVisibility(0);
                            loadHomeListNoteImage(RecyclerAdapter.this.mContext, (NoteImage) arrayList.get(1), this.pic_second);
                        }
                    } else if (i2 == 2 && RecyclerAdapter.this.mIsLinearManager) {
                        this.pic_third.setScaleType(((NoteImage) arrayList.get(2)).getType() == 1 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY);
                        this.pic_third.setVisibility(0);
                        loadHomeListNoteImage(RecyclerAdapter.this.mContext, (NoteImage) arrayList.get(2), this.pic_third);
                    }
                }
            }
        }

        public void loadHomeListNoteImage(final Context context, final NoteImage noteImage, final ImageView imageView) {
            try {
                final boolean z = noteImage.getType() == 4;
                final DiskCacheStrategy diskCacheStrategy = z ? DiskCacheStrategy.NONE : DiskCacheStrategy.RESOURCE;
                imageView.post(new Runnable() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$FullViewHolder$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m291lambda$loadHomeListNoteImage$1$comzuinotesmainuiguideadapterRecyclerAdapter$FullViewHolder(context, noteImage, imageView, diskCacheStrategy, z);
                    }
                });
            } catch (Exception e) {
                Logger.e("glide load error " + e.getMessage());
            }
        }

        /* JADX INFO: renamed from: lambda$loadHomeListNoteImage$1$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$FullViewHolder, reason: not valid java name */
        /* synthetic */ void m291lambda$loadHomeListNoteImage$1$comzuinotesmainuiguideadapterRecyclerAdapter$FullViewHolder(Context context, NoteImage noteImage, final ImageView imageView, DiskCacheStrategy diskCacheStrategy, boolean z) {
            if (isActivityDestroyed(context)) {
                return;
            }
            Glide.with(context).load(noteImage.getPath()).dontAnimate().override(imageView.getMeasuredWidth(), imageView.getMeasuredHeight()).diskCacheStrategy(diskCacheStrategy).skipMemoryCache(z).into(new SimpleTarget<Drawable>() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.FullViewHolder.1
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }

                public void onResourceReady(Drawable drawable, Transition<? super Drawable> transition) {
                    imageView.setImageDrawable(drawable);
                }
            });
        }

        private boolean isActivityDestroyed(Context context) {
            if (context == null) {
                Logger.w("context is null");
                return true;
            }
            if (!(context instanceof Activity)) {
                Logger.w("context is not a Activity");
                return true;
            }
            Activity activity = (Activity) context;
            return activity.isFinishing() || activity.isDestroyed();
        }

        private void dealAiNoteType(Note note) {
            if (note.isAiNoteType()) {
                this.ivAiNoteType.setVisibility(0);
                if (note.getAiNotesType() == 1) {
                    this.ivAiNoteType.setImageResource(R.drawable.icon_ai_note_online_call);
                } else if (note.getAiNotesType() == 2) {
                    this.ivAiNoteType.setImageResource(R.drawable.icon_ai_note_listening);
                } else {
                    this.ivAiNoteType.setImageResource(R.drawable.icon_ai_note_offline_meeting);
                }
                if (note.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_PAUSE) {
                    this.ivAiNoteState.setImageResource(R.drawable.ic_ai_notes_play);
                    this.ivAiNoteState.setVisibility(0);
                    return;
                } else if (note.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    this.ivAiNoteState.setImageResource(R.drawable.ic_ai_notes_pause);
                    this.ivAiNoteState.setVisibility(0);
                    return;
                } else {
                    this.ivAiNoteState.setVisibility(8);
                    return;
                }
            }
            this.ivAiNoteType.setVisibility(8);
            this.ivAiNoteState.setVisibility(8);
        }

        private boolean isHasVoice(String str) {
            Logger.d("isHasVoice, data: " + str);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if ((obj instanceof JSONObject) && ((JSONObject) obj).getInt("type") == 3) {
                        return true;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return false;
        }

        private void setTextByJson(Note note) {
            Logger.d("setTextByJson");
            String data = note.getData();
            if (data == null || data.length() == 0) {
                Logger.e("setTextByJson :: json is empty!");
                return;
            }
            try {
                this.hasImg = hasImage(data);
                Logger.d("json is : " + data + ",has img:" + this.hasImg);
                ConvertJson2TextSpan convertJson2TextSpan = new ConvertJson2TextSpan(data);
                if (note.isAiNoteType()) {
                    convertJson2TextSpan.shortConvertAiNote();
                } else {
                    convertJson2TextSpan.shortConvert();
                }
                String firstLineText = convertJson2TextSpan.getFirstLineText();
                String secondLineText = convertJson2TextSpan.getSecondLineText();
                if (!TextUtils.isEmpty(firstLineText) && firstLineText.endsWith(String.valueOf(Constants.N_CHAR))) {
                    firstLineText = firstLineText.substring(0, firstLineText.length() - 1);
                }
                if (!TextUtils.isEmpty(secondLineText) && secondLineText.endsWith(String.valueOf(Constants.N_CHAR))) {
                    secondLineText = secondLineText.substring(0, secondLineText.length() - 1);
                }
                ArrayList<Boolean> todoSpanStatus = convertJson2TextSpan.getTodoSpanStatus();
                RecyclerAdapter.this.setTextLineVisibility(converterFirstTxt(firstLineText.replace(" ", ""), hasMultiTxt(data), this.hasImg), this.tv_content_one, todoSpanStatus.get(0));
                RecyclerAdapter.this.setCheckBoxVisibility(todoSpanStatus.get(0), this.firstCheckBox);
                if (todoSpanStatus.size() > 1 && !this.hasImg) {
                    RecyclerAdapter.this.setTextLineVisibility(secondLineText.replace(" ", ""), this.getTv_content_two, todoSpanStatus.get(1));
                    RecyclerAdapter.this.setCheckBoxVisibility(todoSpanStatus.get(1), this.secondCheckBox);
                }
                if (RecyclerAdapter.this.mFilterKeys == null || RecyclerAdapter.this.mFilterKeys.length <= 0) {
                    return;
                }
                RecyclerAdapter.this.setKeyHighlight(this.tv_content_one, firstLineText);
                RecyclerAdapter.this.setKeyHighlight(this.getTv_content_two, secondLineText);
            } catch (Exception e) {
                Logger.d("Exception : " + e);
                Logger.e(e.getMessage());
            }
        }

        private String converterFirstTxt(String str, boolean z, boolean z2) {
            return (z2 && z) ? str + Constants.ELLIPSIS : str;
        }

        private boolean hasImage(String str) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() < 1) {
                    return false;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof JSONObject) {
                        int i2 = ((JSONObject) obj).getInt("type");
                        if (i2 == 1 || i2 == 4) {
                            return true;
                        }
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj;
                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                            if (jSONArray2.getJSONObject(i3).getInt("type") == 1) {
                                return true;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            } catch (JSONException e) {
                Logger.e("check has img err" + e.getMessage());
            }
            return false;
        }

        private boolean hasMultiTxt(String str) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() < 1) {
                    return false;
                }
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    Object obj = jSONArray.get(i2);
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i3 = jSONObject.getInt("type");
                        if (i3 == 0) {
                            String string = jSONObject.getString("text");
                            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string.replaceAll(Constants.NLINE_CHAR, "").trim())) {
                                i++;
                            }
                        }
                        if (i3 == 2) {
                            i++;
                        }
                    }
                }
                return i > 1;
            } catch (JSONException e) {
                Logger.e("check has multi txt err" + e.getMessage());
                return false;
            }
        }

        private boolean hasTxt(String str) {
            JSONObject jSONObject;
            int i;
            try {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() < 1) {
                    return false;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    Object obj = jSONArray.get(i2);
                    if ((obj instanceof JSONObject) && (((i = (jSONObject = (JSONObject) obj).getInt("type")) == 0 && !TextUtils.isEmpty(jSONObject.getString("text").trim())) || i == 2)) {
                        return true;
                    }
                }
            } catch (JSONException e) {
                Logger.e("check has multi txt err" + e.getMessage());
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findImgs(Note note, List<NoteImage> list) {
        String str;
        if (note.getData().length() == 0) {
            Logger.d("findImgs :: data is empty!");
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(note.getData());
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i2 = jSONObject.getInt("type");
                    if (i2 == 1) {
                        String imageAbsolutePath = ImageUtils.getImageAbsolutePath(jSONObject.getString("name"), jSONObject.getString("folder"));
                        File file = new File(imageAbsolutePath);
                        if (file.exists() && file.length() > 0) {
                            list.add(new NoteImage(i2, imageAbsolutePath));
                        }
                    }
                    if (i2 == 4) {
                        String string = jSONObject.getString("name");
                        if (DeviceUtils.isNightMode()) {
                            str = string + "nightsmall";
                        } else {
                            str = string + "small";
                        }
                        Logger.d("name : " + str);
                        String strCreateIINKImgName = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsolutePath(str, jSONObject.getString("folder")));
                        File file2 = new File(strCreateIINKImgName);
                        if (file2.exists() && file2.length() > 0) {
                            list.add(new NoteImage(i2, strCreateIINKImgName));
                        }
                    }
                    if (list.size() >= 3) {
                        return;
                    }
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                        int i4 = jSONObject2.getInt("type");
                        if (i4 == 1) {
                            String imageAbsolutePath2 = ImageUtils.getImageAbsolutePath(jSONObject2.getString("name"), jSONObject2.getString("folder"));
                            File file3 = new File(imageAbsolutePath2);
                            if (file3.exists() && file3.length() > 0) {
                                list.add(new NoteImage(i4, imageAbsolutePath2));
                            }
                            if (list.size() >= 3) {
                                return;
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        } catch (Exception e) {
            Logger.e("convert() error :: " + e.getMessage());
            e.printStackTrace();
        }
    }

    class SwipeViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkbox;
        ViewGroup itemLayout;
        RelativeLayout slideDeleteLayout;
        ImageView slide_delete;
        SwipeLayout swipeLayout;
        TextView tv_time;

        public SwipeViewHolder(View view) {
            SwipeLayout swipeLayout;
            super(view);
            Logger.d("SwipeViewHolder");
            this.swipeLayout = (SwipeLayout) view.findViewById(R.id.swipe_layout);
            this.itemLayout = (ViewGroup) view.findViewById(R.id.item_layout);
            this.checkbox = (CheckBox) view.findViewById(R.id.item_edit_checkbox);
            this.tv_time = (TextView) view.findViewById(R.id.item_tv_time);
            this.slide_delete = (ImageView) view.findViewById(R.id.item_slide_delete);
            this.slideDeleteLayout = (RelativeLayout) view.findViewById(R.id.item_slide_delete_layout);
            if (RecyclerAdapter.this.isSearchActivity && (swipeLayout = this.swipeLayout) != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) swipeLayout.getLayoutParams();
                layoutParams.setMarginEnd(RecyclerAdapter.this.mContext.getResources().getDimensionPixelSize(R.dimen.children_item_left_margin_horizontal));
                this.swipeLayout.setLayoutParams(layoutParams);
            }
            ViewGroup viewGroup = this.itemLayout;
            if (viewGroup != null) {
                viewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter.SwipeViewHolder.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (RecyclerAdapter.this.mItemClickListener != null) {
                            RecyclerAdapter.this.mItemClickListener.onTouch(motionEvent.getToolType(0) == 2);
                        }
                        return false;
                    }
                });
                this.itemLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$SwipeViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f$0.m293lambda$new$0$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(view2);
                    }
                });
                this.itemLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$SwipeViewHolder$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return this.f$0.m294lambda$new$1$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(view2);
                    }
                });
            }
            ImageView imageView = this.slide_delete;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$SwipeViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f$0.m295lambda$new$2$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(view2);
                    }
                });
            }
            RelativeLayout relativeLayout = this.slideDeleteLayout;
            if (relativeLayout != null) {
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$SwipeViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f$0.m296lambda$new$3$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(view2);
                    }
                });
            }
            CheckBox checkBox = this.checkbox;
            if (checkBox != null) {
                checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.ui.guide.adapter.RecyclerAdapter$SwipeViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f$0.m297lambda$new$4$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(view2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$SwipeViewHolder, reason: not valid java name */
        /* synthetic */ void m293lambda$new$0$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(View view) {
            if (RecyclerAdapter.this.mItemClickListener != null) {
                int layoutPosition = getLayoutPosition();
                RecyclerAdapter.this.mItemClickListener.onItemClick(layoutPosition);
                if (RecyclerAdapter.this.isEditMode()) {
                    return;
                }
                RecyclerAdapter.this.mLastSelectPosition = layoutPosition;
            }
        }

        /* JADX INFO: renamed from: lambda$new$1$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$SwipeViewHolder, reason: not valid java name */
        /* synthetic */ boolean m294lambda$new$1$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(View view) {
            if (RecyclerAdapter.this.mItemLongClickListener != null) {
                return RecyclerAdapter.this.mItemLongClickListener.onItemLongClick(getLayoutPosition());
            }
            return false;
        }

        /* JADX INFO: renamed from: lambda$new$2$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$SwipeViewHolder, reason: not valid java name */
        /* synthetic */ void m295lambda$new$2$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(View view) {
            if (RecyclerAdapter.this.mItemSlideClickListener != null) {
                RecyclerAdapter.this.mItemSlideClickListener.onItemSlideClick(getLayoutPosition());
            }
        }

        /* JADX INFO: renamed from: lambda$new$3$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$SwipeViewHolder, reason: not valid java name */
        /* synthetic */ void m296lambda$new$3$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(View view) {
            if (RecyclerAdapter.this.mItemSlideClickListener != null) {
                RecyclerAdapter.this.mItemSlideClickListener.onItemSlideClick(getLayoutPosition());
            }
        }

        /* JADX INFO: renamed from: lambda$new$4$com-zui-notes-main-ui-guide-adapter-RecyclerAdapter$SwipeViewHolder, reason: not valid java name */
        /* synthetic */ void m297lambda$new$4$comzuinotesmainuiguideadapterRecyclerAdapter$SwipeViewHolder(View view) {
            if (RecyclerAdapter.this.mItemClickListener != null) {
                RecyclerAdapter.this.mItemClickListener.onItemClick(getLayoutPosition());
            }
        }

        public void onBindViewHolder(int i) {
            Logger.d("onBindViewHolder");
            this.checkbox.setVisibility(RecyclerAdapter.this.mActionMode ? 0 : 8);
            this.tv_time.setTextColor(ApplicationContext.context.getResources().getColor(R.color.item_time_text_color));
            String uuid = RecyclerAdapter.this.getUuid(i);
            if (!TextUtils.isEmpty(uuid) && uuid.equals(RecyclerAdapter.this.mSelectNoteId) && !RecyclerAdapter.this.isEditMode()) {
                this.swipeLayout.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.item_selected_bg));
            } else {
                this.swipeLayout.setBackground(ApplicationContext.context.getResources().getDrawable(R.drawable.item_bg));
            }
            if (RecyclerAdapter.this.mActionMode) {
                this.checkbox.setChecked(RecyclerAdapter.this.mSelectedItems.contains(RecyclerAdapter.this.getItem(i)));
            }
            boolean z = true;
            this.swipeLayout.setSwipeEnabled(RecyclerAdapter.this.mCanSwipe && !RecyclerAdapter.this.mActionMode);
            Note item = RecyclerAdapter.this.getItem(i);
            if (item != null) {
                this.checkbox.setEnabled((RecyclerAdapter.this.mActionMode && item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) ? false : true);
                CheckBox checkBox = this.checkbox;
                if (RecyclerAdapter.this.mActionMode && item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    z = false;
                }
                checkBox.setClickable(z);
                if (RecyclerAdapter.this.mActionMode && item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    this.checkbox.setChecked(false);
                }
                if (item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    this.slideDeleteLayout.setBackgroundResource(R.drawable.sel_item_not_delete_bg);
                    this.slide_delete.setAlpha(0.5f);
                } else {
                    this.slideDeleteLayout.setBackgroundResource(R.drawable.sel_item_delete_bg);
                    this.slide_delete.setAlpha(1.0f);
                }
                this.tv_time.setText(Utils.getListModifiedTime(item.getModifiedTime()));
                return;
            }
            Logger.w("NoteInfo is null");
        }
    }
}
