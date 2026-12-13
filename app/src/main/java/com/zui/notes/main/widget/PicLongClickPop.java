package com.zui.notes.main.widget;

import android.content.Context;
import android.text.Layout;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.utils.DensityUtil;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class PicLongClickPop extends PopupWindow {
    private final int POPUPMENU_BIG_IMG_ID;
    private final int POPUPMENU_DELETE_IMG_ID;
    private final int POPUPMENU_ORIGIN_IMG_ID;
    private final int POPUPMENU_SMALL_IMG_ID;
    private View bigImg;
    private TextView btnBigImg;
    private TextView btnDelete;
    private TextView btnOriginImg;
    private ImageView btnOverflow;
    private TextView btnSave;
    private TextView btnSmallImg;
    private View deleteImg;
    private Context mContext;
    private int mHeight;
    private PopClickListener mPopClickListener;
    public PopupMenu mPopupMenu;
    private int mWidth;
    private final View.OnClickListener onClickListener;
    private View originImg;
    private int sizeType;
    private View smallImg;

    public interface PopClickListener {
        void onBigImgClick();

        void onDeleteClick();

        void onOriImgClick();

        void onSaveClick();

        void onSmallImgClick();
    }

    public PicLongClickPop(Context context) {
        this.POPUPMENU_BIG_IMG_ID = 1;
        this.POPUPMENU_SMALL_IMG_ID = 2;
        this.POPUPMENU_ORIGIN_IMG_ID = 3;
        this.POPUPMENU_DELETE_IMG_ID = 4;
        this.onClickListener = new View.OnClickListener() { // from class: com.zui.notes.main.widget.PicLongClickPop.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int id = view.getId();
                if (id == R.id.tv_pic_save) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onSaveClick();
                    }
                } else if (id == R.id.tv_small_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onSmallImgClick();
                    }
                } else if (id == R.id.tv_big_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onBigImgClick();
                    }
                } else if (id == R.id.tv_origin_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onOriImgClick();
                    }
                } else if (id == R.id.tv_pic_delete && PicLongClickPop.this.mPopClickListener != null) {
                    PicLongClickPop.this.mPopClickListener.onDeleteClick();
                }
                PicLongClickPop.this.dismiss();
            }
        };
        this.sizeType = ImageSpan.ImageSpanSizeType.DEFAULT.getNum();
        this.mContext = context;
        initView();
        initListener();
    }

    public PicLongClickPop(Context context, int i) {
        this.POPUPMENU_BIG_IMG_ID = 1;
        this.POPUPMENU_SMALL_IMG_ID = 2;
        this.POPUPMENU_ORIGIN_IMG_ID = 3;
        this.POPUPMENU_DELETE_IMG_ID = 4;
        this.onClickListener = new View.OnClickListener() { // from class: com.zui.notes.main.widget.PicLongClickPop.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int id = view.getId();
                if (id == R.id.tv_pic_save) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onSaveClick();
                    }
                } else if (id == R.id.tv_small_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onSmallImgClick();
                    }
                } else if (id == R.id.tv_big_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onBigImgClick();
                    }
                } else if (id == R.id.tv_origin_pic) {
                    if (PicLongClickPop.this.mPopClickListener != null) {
                        PicLongClickPop.this.mPopClickListener.onOriImgClick();
                    }
                } else if (id == R.id.tv_pic_delete && PicLongClickPop.this.mPopClickListener != null) {
                    PicLongClickPop.this.mPopClickListener.onDeleteClick();
                }
                PicLongClickPop.this.dismiss();
            }
        };
        ImageSpan.ImageSpanSizeType.DEFAULT.getNum();
        this.mContext = context;
        this.sizeType = i;
        initView();
        initListener();
    }

    private void initView() {
        LayoutInflater layoutInflater = (LayoutInflater) this.mContext.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            View viewInflate = layoutInflater.inflate(R.layout.pop_window_picture_long_click, (ViewGroup) null);
            setContentView(viewInflate);
            int iDip2px = DensityUtil.dip2px(this.mContext, 50.0f);
            this.mHeight = iDip2px;
            setHeight(iDip2px);
            setOutsideTouchable(true);
            setFocusable(false);
            setTouchable(true);
            this.btnSave = (TextView) viewInflate.findViewById(R.id.tv_pic_save);
            this.btnSmallImg = (TextView) viewInflate.findViewById(R.id.tv_small_pic);
            this.btnBigImg = (TextView) viewInflate.findViewById(R.id.tv_big_pic);
            this.btnOriginImg = (TextView) viewInflate.findViewById(R.id.tv_origin_pic);
            this.smallImg = viewInflate.findViewById(R.id.view_left_small);
            this.bigImg = viewInflate.findViewById(R.id.view_left_big);
            this.originImg = viewInflate.findViewById(R.id.view_left_origin);
            this.deleteImg = viewInflate.findViewById(R.id.view_left_delete);
            this.btnDelete = (TextView) viewInflate.findViewById(R.id.tv_pic_delete);
            this.btnOverflow = (ImageView) viewInflate.findViewById(R.id.tv_pop_menu);
            setCurrentImageType(this.sizeType);
            initPopMenu();
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            setWidth(-2);
            this.mWidth = viewInflate.getMeasuredWidth();
        }
    }

    public int getmWidth() {
        return this.mWidth;
    }

    public int getmHeight() {
        return this.mHeight;
    }

    private void initListener() {
        this.btnSave.setOnClickListener(this.onClickListener);
        this.btnSmallImg.setOnClickListener(this.onClickListener);
        this.btnBigImg.setOnClickListener(this.onClickListener);
        this.btnOriginImg.setOnClickListener(this.onClickListener);
        this.btnDelete.setOnClickListener(this.onClickListener);
        this.btnOverflow.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.PicLongClickPop$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m360lambda$initListener$0$comzuinotesmainwidgetPicLongClickPop(view);
            }
        });
        this.mPopupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.zui.notes.main.widget.PicLongClickPop$$ExternalSyntheticLambda1
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f$0.m361lambda$initListener$1$comzuinotesmainwidgetPicLongClickPop(menuItem);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initListener$0$com-zui-notes-main-widget-PicLongClickPop, reason: not valid java name */
    /* synthetic */ void m360lambda$initListener$0$comzuinotesmainwidgetPicLongClickPop(View view) {
        this.mPopupMenu.show();
    }

    /* JADX INFO: renamed from: lambda$initListener$1$com-zui-notes-main-widget-PicLongClickPop, reason: not valid java name */
    /* synthetic */ boolean m361lambda$initListener$1$comzuinotesmainwidgetPicLongClickPop(MenuItem menuItem) {
        PopClickListener popClickListener;
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            PopClickListener popClickListener2 = this.mPopClickListener;
            if (popClickListener2 != null) {
                popClickListener2.onBigImgClick();
            }
        } else if (itemId == 2) {
            PopClickListener popClickListener3 = this.mPopClickListener;
            if (popClickListener3 != null) {
                popClickListener3.onSmallImgClick();
            }
        } else if (itemId == 3) {
            PopClickListener popClickListener4 = this.mPopClickListener;
            if (popClickListener4 != null) {
                popClickListener4.onOriImgClick();
            }
        } else if (itemId == 4 && (popClickListener = this.mPopClickListener) != null) {
            popClickListener.onDeleteClick();
        }
        dismiss();
        return false;
    }

    private void initPopMenu() {
        PopupMenu popupMenu = new PopupMenu(new ContextThemeWrapper(this.mContext, R.style.pic_long_click_style), this.btnOverflow);
        this.mPopupMenu = popupMenu;
        popupMenu.setGravity(GravityCompat.END);
        TextView textView = this.btnSave;
        if (textView != null) {
            textView.post(new Runnable() { // from class: com.zui.notes.main.widget.PicLongClickPop$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m362lambda$initPopMenu$2$comzuinotesmainwidgetPicLongClickPop();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$initPopMenu$2$com-zui-notes-main-widget-PicLongClickPop, reason: not valid java name */
    /* synthetic */ void m362lambda$initPopMenu$2$comzuinotesmainwidgetPicLongClickPop() {
        Layout layout;
        Layout layout2;
        Layout layout3;
        Layout layout4 = this.btnDelete.getLayout();
        if (layout4 == null || layout4.getLineCount() <= 1) {
            return;
        }
        this.btnOverflow.setVisibility(0);
        this.btnDelete.setVisibility(8);
        this.deleteImg.setVisibility(8);
        this.mPopupMenu.getMenu().add(0, 4, 3, R.string.string_delete);
        if (this.btnOriginImg.getVisibility() == 0 && (layout3 = this.btnOriginImg.getLayout()) != null && layout3.getLineCount() > 1) {
            this.btnOriginImg.setVisibility(8);
            this.originImg.setVisibility(8);
            this.mPopupMenu.getMenu().add(0, 3, 2, R.string.string_origin_image);
        }
        if (this.btnBigImg.getVisibility() == 0 && (layout2 = this.btnBigImg.getLayout()) != null && layout2.getLineCount() > 1) {
            this.btnBigImg.setVisibility(8);
            this.bigImg.setVisibility(8);
            this.mPopupMenu.getMenu().add(0, 1, 1, R.string.string_big_image);
        }
        if (this.btnSmallImg.getVisibility() != 0 || (layout = this.btnSmallImg.getLayout()) == null || layout.getLineCount() <= 1) {
            return;
        }
        this.btnSmallImg.setVisibility(8);
        this.smallImg.setVisibility(8);
        this.mPopupMenu.getMenu().add(0, 2, 0, R.string.string_small_image);
    }

    public void setOnPopClickListener(PopClickListener popClickListener) {
        this.mPopClickListener = popClickListener;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.widget.PicLongClickPop$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType;

        static {
            int[] iArr = new int[ImageSpan.ImageSpanSizeType.values().length];
            $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType = iArr;
            try {
                iArr[ImageSpan.ImageSpanSizeType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.MIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setCurrentImageType(int i) {
        int i2 = AnonymousClass2.$SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.num2Type(i).ordinal()];
        if (i2 == 1) {
            TextView textView = this.btnOriginImg;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = this.originImg;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 == 2) {
            TextView textView2 = this.btnBigImg;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View view2 = this.bigImg;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 == 3) {
            TextView textView3 = this.btnSmallImg;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View view3 = this.smallImg;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        Logger.d("PicLongClickPop: image type error");
    }
}
