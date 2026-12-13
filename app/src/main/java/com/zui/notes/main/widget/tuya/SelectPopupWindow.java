package com.zui.notes.main.widget.tuya;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.transition.Fade;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.lenovo.api.stylusdraw.data.MenuAction;
import com.zui.notes.main.R;
import com.zui.notes.utils.Logger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SelectPopupWindow extends PopupWindow {
    private static final long EXIT_TRANSITION_DURATION = 150;
    private static final int POPUPMENU_COPY_ID = 1;
    private static final int POPUPMENU_COPY_TEXT_ID = 3;
    private static final int POPUPMENU_DELETE_ID = 2;
    private static final int POPUPMENU_SAVE_ID = 4;
    private static final int POPUPMENU_SHARE_ID = 5;
    private OnActionClickListener actionClickListener;
    private ImageView btnOverflow;
    private TextView copyBtn;
    private TextView copyTextBtn;
    private TextView deleteBtn;
    private boolean isMove;
    private View leftCopy;
    private View leftCopyText;
    private View leftDelete;
    private View leftSave;
    private View leftShare;
    private LinearLayout linearLayout;
    private Context mContext;
    private float mLastX;
    private float mLastY;
    private PopupMenu mPopupMenu;
    private TextView saveBtn;
    private TextView shareBtn;
    private LinearLayout textLinear;

    public interface OnActionClickListener {
        void onActionClick(MenuAction menuAction, boolean z);
    }

    public SelectPopupWindow(Context context) {
        super(context);
        this.mContext = context;
        LinearLayout linearLayout = (LinearLayout) View.inflate(context, R.layout.select_pop_menu, null);
        this.linearLayout = linearLayout;
        setContentView(linearLayout);
        setBackgroundDrawable(new BitmapDrawable());
        initView();
        initListener();
    }

    private void initView() {
        this.textLinear = (LinearLayout) this.linearLayout.findViewById(R.id.text_linear);
        this.copyBtn = (TextView) this.linearLayout.findViewById(R.id.select_copy);
        this.deleteBtn = (TextView) this.linearLayout.findViewById(R.id.select_delete);
        this.copyTextBtn = (TextView) this.linearLayout.findViewById(R.id.select_copy_text);
        this.saveBtn = (TextView) this.linearLayout.findViewById(R.id.select_save);
        this.shareBtn = (TextView) this.linearLayout.findViewById(R.id.select_share);
        this.leftCopy = this.linearLayout.findViewById(R.id.view_left_save);
        this.leftDelete = this.linearLayout.findViewById(R.id.view_left_save);
        this.leftCopyText = this.linearLayout.findViewById(R.id.view_left_save);
        this.leftSave = this.linearLayout.findViewById(R.id.view_left_save);
        this.leftShare = this.linearLayout.findViewById(R.id.view_left_share);
        ImageView imageView = (ImageView) this.linearLayout.findViewById(R.id.iv_pop_menu);
        this.btnOverflow = imageView;
        if (imageView != null) {
            initPopMenu();
        }
    }

    private void initPopMenu() {
        PopupMenu popupMenu = new PopupMenu(new ContextThemeWrapper(this.mContext, R.style.pic_long_click_style), this.btnOverflow);
        this.mPopupMenu = popupMenu;
        popupMenu.setGravity(GravityCompat.END);
        LinearLayout linearLayout = this.textLinear;
        if (linearLayout != null) {
            linearLayout.post(new Runnable() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m376lambda$initPopMenu$0$comzuinotesmainwidgettuyaSelectPopupWindow();
                }
            });
        }
        initPopMenuListener();
    }

    /* JADX INFO: renamed from: lambda$initPopMenu$0$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m376lambda$initPopMenu$0$comzuinotesmainwidgettuyaSelectPopupWindow() {
        Layout layout;
        Layout layout2;
        Layout layout3;
        Layout layout4;
        Layout layout5 = this.copyTextBtn.getLayout();
        if (layout5 != null && layout5.getLineCount() > 1) {
            this.btnOverflow.setVisibility(0);
            this.shareBtn.setVisibility(8);
            this.leftShare.setVisibility(8);
            if (this.saveBtn.getVisibility() == 0 && (layout4 = this.saveBtn.getLayout()) != null && layout4.getLineCount() > 1) {
                this.saveBtn.setVisibility(8);
                this.leftSave.setVisibility(8);
                this.mPopupMenu.getMenu().add(0, 4, 3, R.string.string_save);
            }
            if (this.copyTextBtn.getVisibility() == 0 && (layout3 = this.copyTextBtn.getLayout()) != null && layout3.getLineCount() > 1) {
                this.copyTextBtn.setVisibility(8);
                this.leftCopyText.setVisibility(8);
                this.mPopupMenu.getMenu().add(0, 3, 2, R.string.menu_action_copy_as_text);
                this.mPopupMenu.getMenu().add(0, 5, 4, R.string.share);
            }
            if (this.deleteBtn.getVisibility() == 0 && (layout2 = this.deleteBtn.getLayout()) != null && layout2.getLineCount() > 1) {
                this.deleteBtn.setVisibility(8);
                this.leftDelete.setVisibility(8);
                this.mPopupMenu.getMenu().add(0, 2, 1, R.string.delete);
            }
            if (this.copyBtn.getVisibility() != 0 || (layout = this.copyBtn.getLayout()) == null || layout.getLineCount() <= 1) {
                return;
            }
            this.copyBtn.setVisibility(8);
            this.leftCopy.setVisibility(8);
            this.mPopupMenu.getMenu().add(0, 1, 0, R.string.menu_action_copy);
            return;
        }
        this.btnOverflow.setVisibility(8);
    }

    private void initPopMenuListener() {
        this.btnOverflow.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m377lambda$initPopMenuListener$1$comzuinotesmainwidgettuyaSelectPopupWindow(view);
            }
        });
        this.mPopupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda6
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f$0.m378lambda$initPopMenuListener$2$comzuinotesmainwidgettuyaSelectPopupWindow(menuItem);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initPopMenuListener$1$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m377lambda$initPopMenuListener$1$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        this.mPopupMenu.show();
    }

    /* JADX INFO: renamed from: lambda$initPopMenuListener$2$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ boolean m378lambda$initPopMenuListener$2$comzuinotesmainwidgettuyaSelectPopupWindow(MenuItem menuItem) {
        OnActionClickListener onActionClickListener;
        int itemId = menuItem.getItemId();
        Logger.i("on menu item click, itemId: " + itemId);
        if (itemId == 1) {
            OnActionClickListener onActionClickListener2 = this.actionClickListener;
            if (onActionClickListener2 != null) {
                onActionClickListener2.onActionClick(MenuAction.COPY, false);
            }
        } else if (itemId == 2) {
            OnActionClickListener onActionClickListener3 = this.actionClickListener;
            if (onActionClickListener3 != null) {
                onActionClickListener3.onActionClick(MenuAction.DELETE, false);
            }
        } else if (itemId == 3) {
            OnActionClickListener onActionClickListener4 = this.actionClickListener;
            if (onActionClickListener4 != null) {
                onActionClickListener4.onActionClick(MenuAction.CONVERSION, false);
            }
        } else if (itemId == 4) {
            OnActionClickListener onActionClickListener5 = this.actionClickListener;
            if (onActionClickListener5 != null) {
                onActionClickListener5.onActionClick(MenuAction.SAVE, false);
            }
        } else if (itemId == 5 && (onActionClickListener = this.actionClickListener) != null) {
            onActionClickListener.onActionClick(MenuAction.SHARE, false);
        }
        dismiss();
        return false;
    }

    private void initListener() {
        TextView textView = this.copyBtn;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m371lambda$initListener$3$comzuinotesmainwidgettuyaSelectPopupWindow(view);
                }
            });
        }
        TextView textView2 = this.deleteBtn;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m372lambda$initListener$4$comzuinotesmainwidgettuyaSelectPopupWindow(view);
                }
            });
        }
        TextView textView3 = this.copyTextBtn;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m373lambda$initListener$5$comzuinotesmainwidgettuyaSelectPopupWindow(view);
                }
            });
        }
        TextView textView4 = this.saveBtn;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m374lambda$initListener$6$comzuinotesmainwidgettuyaSelectPopupWindow(view);
                }
            });
        }
        TextView textView5 = this.shareBtn;
        if (textView5 != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.widget.tuya.SelectPopupWindow$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m375lambda$initListener$7$comzuinotesmainwidgettuyaSelectPopupWindow(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$initListener$3$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m371lambda$initListener$3$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        OnActionClickListener onActionClickListener = this.actionClickListener;
        if (onActionClickListener != null) {
            onActionClickListener.onActionClick(MenuAction.COPY, false);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$initListener$4$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m372lambda$initListener$4$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        OnActionClickListener onActionClickListener = this.actionClickListener;
        if (onActionClickListener != null) {
            onActionClickListener.onActionClick(MenuAction.DELETE, false);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$initListener$5$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m373lambda$initListener$5$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        OnActionClickListener onActionClickListener = this.actionClickListener;
        if (onActionClickListener != null) {
            onActionClickListener.onActionClick(MenuAction.CONVERSION, false);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$initListener$6$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m374lambda$initListener$6$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        OnActionClickListener onActionClickListener = this.actionClickListener;
        if (onActionClickListener != null) {
            onActionClickListener.onActionClick(MenuAction.SAVE, false);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$initListener$7$com-zui-notes-main-widget-tuya-SelectPopupWindow, reason: not valid java name */
    /* synthetic */ void m375lambda$initListener$7$comzuinotesmainwidgettuyaSelectPopupWindow(View view) {
        dismiss();
        OnActionClickListener onActionClickListener = this.actionClickListener;
        if (onActionClickListener != null) {
            onActionClickListener.onActionClick(MenuAction.SHARE, false);
        }
    }

    public void updatePopMenu(List<MenuAction> list) {
        TextView textView;
        boolean zIsShowing = isShowing();
        Logger.d("showing:" + zIsShowing);
        if (zIsShowing) {
            Logger.d("dismiss();");
            dismiss();
            return;
        }
        Logger.d("showAtLocation");
        Iterator<MenuAction> it = list.iterator();
        while (it.hasNext()) {
            int i = AnonymousClass1.$SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[it.next().ordinal()];
            if (i == 1) {
                TextView textView2 = this.copyBtn;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            } else if (i == 2) {
                TextView textView3 = this.copyTextBtn;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            } else if (i == 3) {
                TextView textView4 = this.deleteBtn;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
            } else if (i == 4) {
                TextView textView5 = this.saveBtn;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
            } else if (i == 5 && (textView = this.shareBtn) != null) {
                textView.setVisibility(0);
            }
        }
        initPopMenu();
    }

    /* JADX INFO: renamed from: com.zui.notes.main.widget.tuya.SelectPopupWindow$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction;

        static {
            int[] iArr = new int[MenuAction.values().length];
            $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction = iArr;
            try {
                iArr[MenuAction.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.CONVERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.SAVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.SHARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        PopupMenu popupMenu = this.mPopupMenu;
        if (popupMenu != null) {
            popupMenu.dismiss();
        }
        Logger.d("dismiss();");
    }

    public void setMoveAlpha(MotionEvent motionEvent, boolean z) {
        if (!z) {
            dismiss();
            return;
        }
        if (motionEvent.getAction() == 0) {
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.isMove = false;
        } else if (motionEvent.getAction() == 2 && (Math.abs(this.mLastX - motionEvent.getX()) > 8.0f || Math.abs(this.mLastY - motionEvent.getY()) > 8.0f)) {
            this.isMove = true;
        }
        if (this.isMove) {
            setExitTransition(new Fade().setDuration(150L));
            dismiss();
        } else {
            setExitTransition(null);
        }
    }

    public void setActionClickListener(OnActionClickListener onActionClickListener) {
        this.actionClickListener = onActionClickListener;
    }
}
