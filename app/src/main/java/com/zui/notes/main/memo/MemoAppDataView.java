package com.zui.notes.main.memo;

import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.ink.data.MemoExportUtils;
import com.ink.data.MemoView;
import com.ink.data.bean.MemoBean;
import com.ink.data.bean.MemoListBean;
import com.ink.data.interfaces.MemoDisplayCallBack;
import com.lenovo.api.stylusdraw.DoodleConfiguration;
import com.lenovo.api.stylusdraw.DoodleEditor;
import com.lenovo.api.stylusdraw.DoodleInputView;
import com.lenovo.api.stylusdraw.data.ContentRepository;
import com.lenovo.api.stylusdraw.view.DoodleDragScaleView;
import com.lenovo.api.stylusdraw.view.EditorView;
import com.myscript.iink.ContentPackage;
import com.myscript.iink.ContentPart;
import com.myscript.iink.Editor;
import com.myscript.iink.Engine;
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.utils.Logger;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoAppDataView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001=B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010!\u001a\u00020\"2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\u0010H\u0002J\u0006\u0010$\u001a\u00020\"J)\u0010%\u001a\u00020\"2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010*J'\u0010+\u001a\u00020\"2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)¢\u0006\u0002\u0010*J)\u0010,\u001a\u00020\"2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010*J\u0012\u0010-\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010.\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J(\u00101\u001a\u00020\"2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\u0006\u00106\u001a\u000203H\u0014J\u0010\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020\"H\u0002J\u000e\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u000203R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/zui/notes/main/memo/MemoAppDataView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "contentPackage", "Lcom/myscript/iink/ContentPackage;", "contentPart", "Lcom/myscript/iink/ContentPart;", "doodleEditor", "Lcom/lenovo/api/stylusdraw/DoodleEditor;", "getDoodleEditor", "()Lcom/lenovo/api/stylusdraw/DoodleEditor;", "setDoodleEditor", "(Lcom/lenovo/api/stylusdraw/DoodleEditor;)V", "filePath", "", "getFilePath", "()Ljava/lang/String;", "filePath$delegate", "Lkotlin/Lazy;", "isLoading", "", "memoNote", "Lcom/zui/notes/data/entity/MemoNote;", "memoView", "Lcom/ink/data/MemoView;", "stylusPadding", "", "stylusView", "Lcom/lenovo/api/stylusdraw/view/DoodleDragScaleView;", "view", "Landroid/view/View;", "createDoodlePackage", "", "inkFolder", "destroy", "drawData", "startImportTime", "", "callBack", "Lcom/zui/notes/main/memo/MemoAppDataView$CallBack;", "(Lcom/zui/notes/data/entity/MemoNote;Ljava/lang/Long;Lcom/zui/notes/main/memo/MemoAppDataView$CallBack;)V", "drawView", "initDoodle", "isDoodle", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSizeChanged", "w", "", "h", "oldw", "oldh", "setDoodleFolder", "engine", "Lcom/myscript/iink/Engine;", "setLayoutParams", "setViewOffset", "doodleOffY", "CallBack", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MemoAppDataView extends FrameLayout {
    private ContentPackage contentPackage;
    private ContentPart contentPart;
    private DoodleEditor doodleEditor;

    /* JADX INFO: renamed from: filePath$delegate, reason: from kotlin metadata */
    private final Lazy filePath;
    private boolean isLoading;
    private MemoNote memoNote;
    private MemoView memoView;
    private final float stylusPadding;
    private DoodleDragScaleView stylusView;
    private View view;

    /* JADX INFO: compiled from: MemoAppDataView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/zui/notes/main/memo/MemoAppDataView$CallBack;", "", "drawingCompletion", "", "memoNote", "Lcom/zui/notes/data/entity/MemoNote;", "startImportTime", "", "(Lcom/zui/notes/data/entity/MemoNote;Ljava/lang/Long;)V", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {
        void drawingCompletion(MemoNote memoNote, Long startImportTime);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoAppDataView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stylusPadding = 200.0f;
        this.isLoading = true;
        this.filePath = LazyKt.lazy(new Function0<String>() { // from class: com.zui.notes.main.memo.MemoAppDataView$filePath$2
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return MainApplication.getInstance().getFilesDir() + "/images/";
            }
        });
    }

    public final DoodleEditor getDoodleEditor() {
        return this.doodleEditor;
    }

    public final void setDoodleEditor(DoodleEditor doodleEditor) {
        this.doodleEditor = doodleEditor;
    }

    private final String getFilePath() {
        return (String) this.filePath.getValue();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        MemoNote memoNote;
        super.onConfigurationChanged(newConfig);
        if (this.isLoading || (memoNote = this.memoNote) == null) {
            return;
        }
        memoNote.loading = true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        MemoNote memoNote;
        if (!this.isLoading && (memoNote = this.memoNote) != null) {
            memoNote.loading = true;
        }
        if (oldh <= 0 || this.memoNote == null || this.isLoading) {
            return;
        }
        super.onSizeChanged(w, h, oldw, oldh);
        Logger.d("MemoAppDataView onSizeChanged  ");
    }

    public final void drawView(final MemoNote memoNote, final Long startImportTime, final CallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.memoNote = memoNote;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_memo_data, this);
        this.view = viewInflate;
        DoodleDragScaleView doodleDragScaleView = viewInflate != null ? (DoodleDragScaleView) viewInflate.findViewById(R.id.stylus_view) : null;
        this.stylusView = doodleDragScaleView;
        if (doodleDragScaleView != null) {
            doodleDragScaleView.edgeLineDisplay(false, false);
        }
        View view = this.view;
        this.memoView = view != null ? (MemoView) view.findViewById(R.id.memo_view) : null;
        if (isDoodle(memoNote)) {
            setLayoutParams();
            initDoodle(memoNote, startImportTime, callBack);
            return;
        }
        DoodleDragScaleView doodleDragScaleView2 = this.stylusView;
        if (doodleDragScaleView2 != null) {
            doodleDragScaleView2.setVisibility(8);
        }
        MemoView memoView = this.memoView;
        if (memoView != null) {
            memoView.post(new Runnable() { // from class: com.zui.notes.main.memo.MemoAppDataView$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    MemoAppDataView.m239drawView$lambda0(this.f$0, memoNote, startImportTime, callBack);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawView$lambda-0, reason: not valid java name */
    public static final void m239drawView$lambda0(MemoAppDataView this$0, MemoNote memoNote, Long l, CallBack callBack) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callBack, "$callBack");
        this$0.drawData(memoNote, l, callBack);
    }

    private final void initDoodle(final MemoNote memoNote, final Long startImportTime, final CallBack callBack) {
        Logger.d("initDoodle");
        Engine engine = MainApplication.getEngine();
        DoodleDragScaleView doodleDragScaleView = this.stylusView;
        this.doodleEditor = new DoodleEditor(engine, doodleDragScaleView != null ? doodleDragScaleView.getDoodleInputView() : null);
        Intrinsics.checkNotNullExpressionValue(engine, "engine");
        createDoodlePackage(memoNote, setDoodleFolder(engine));
        DoodleDragScaleView doodleDragScaleView2 = this.stylusView;
        if (doodleDragScaleView2 != null) {
            doodleDragScaleView2.post(new Runnable() { // from class: com.zui.notes.main.memo.MemoAppDataView$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    MemoAppDataView.m240initDoodle$lambda1(this.f$0, memoNote, startImportTime, callBack);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initDoodle$lambda-1, reason: not valid java name */
    public static final void m240initDoodle$lambda1(MemoAppDataView this$0, MemoNote memoNote, Long l, CallBack callBack) {
        MemoBean memoBean;
        DoodleInputView doodleInputView;
        EditorView drawingEditorView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callBack, "$callBack");
        DoodleEditor doodleEditor = this$0.doodleEditor;
        if (doodleEditor != null) {
            doodleEditor.openPart(this$0.contentPart, 0.0f);
        }
        DoodleDragScaleView doodleDragScaleView = this$0.stylusView;
        List<MemoListBean> list = null;
        Editor editor = (doodleDragScaleView == null || (doodleInputView = doodleDragScaleView.getDoodleInputView()) == null || (drawingEditorView = doodleInputView.getDrawingEditorView()) == null) ? null : drawingEditorView.getEditor();
        boolean z = memoNote != null ? memoNote.darkMode : false;
        MemoExportUtils memoExportUtils = new MemoExportUtils();
        if (memoNote != null && (memoBean = memoNote.memoBean) != null) {
            list = memoBean.listInk;
        }
        memoExportUtils.drawMemo(list, editor, z);
        this$0.drawData(memoNote, l, callBack);
    }

    private final void setLayoutParams() {
        MemoBean memoBean;
        int viewMaxWidth = DoodleConfiguration.getViewMaxWidth();
        MemoNote memoNote = this.memoNote;
        float f = ((memoNote == null || (memoBean = memoNote.memoBean) == null) ? 0.0f : memoBean.graffitiMaxY) + this.stylusPadding;
        float f2 = viewMaxWidth;
        float f3 = ((1.0f * f2) / Constants.IMAGE_BASE_WIDTH) * 12000;
        float f4 = 1.572864E7f / f2;
        float fMin = Math.min(Math.min(f4, f3), f);
        if (fMin < f) {
            MemoNote memoNote2 = this.memoNote;
            MemoBean memoBean2 = memoNote2 != null ? memoNote2.memoBean : null;
            if (memoBean2 != null) {
                memoBean2.graffitiViewMaxHeight = (int) fMin;
            }
        }
        Logger.i(" height:" + fMin + "   originalMaxHeight:" + f + " memoryMaxHeight:" + f4 + " physicsMaxHeight:" + f3);
        DoodleDragScaleView doodleDragScaleView = this.stylusView;
        if (doodleDragScaleView != null) {
            float f5 = doodleDragScaleView.minHeight;
            if (fMin < f5) {
                Logger.i("height error, setDefault.");
                fMin = f5;
            }
        }
        DoodleDragScaleView doodleDragScaleView2 = this.stylusView;
        if (doodleDragScaleView2 == null) {
            return;
        }
        doodleDragScaleView2.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) fMin));
    }

    public final void setViewOffset(int doodleOffY) {
        DoodleInputView doodleInputView;
        DoodleDragScaleView doodleDragScaleView = this.stylusView;
        if (doodleDragScaleView != null && (doodleInputView = doodleDragScaleView.getDoodleInputView()) != null) {
            doodleInputView.clampView(doodleOffY);
        }
        MemoView memoView = this.memoView;
        if (memoView != null) {
            memoView.setScrollY(doodleOffY);
        }
        Logger.i(new StringBuilder().append(doodleOffY).append(' ').toString());
    }

    private final String setDoodleFolder(Engine engine) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        MemoNote memoNote = this.memoNote;
        MemoBean memoBean = memoNote != null ? memoNote.memoBean : null;
        if (memoBean != null) {
            memoBean.myScriptPath = strValueOf;
        }
        ContentRepository.getInstance().setEngineDir(engine, getFilePath() + jCurrentTimeMillis);
        return strValueOf;
    }

    private final void createDoodlePackage(MemoNote memoNote, String inkFolder) {
        ContentPart part;
        MemoBean memoBean;
        ContentPackage contentPackageCreatePackage = ContentRepository.getInstance().createPackage(inkFolder);
        this.contentPackage = contentPackageCreatePackage;
        if (contentPackageCreatePackage != null) {
            Logger.d("createDoodlePackage .myScriptThumbImgPath  = " + ((memoNote == null || (memoBean = memoNote.memoBean) == null) ? null : memoBean.myScriptThumbImgPath) + "  inFolder = " + inkFolder);
            if (contentPackageCreatePackage.getPartCount() > 1) {
                part = contentPackageCreatePackage.getPart(0);
            } else {
                part = ContentRepository.getInstance().getPart(contentPackageCreatePackage, ContentRepository.getInstance().createPart(contentPackageCreatePackage));
            }
            this.contentPart = part;
            MemoBean memoBean2 = memoNote != null ? memoNote.memoBean : null;
            if (memoBean2 == null) {
                return;
            }
            ContentPart contentPart = this.contentPart;
            memoBean2.myScriptThumbImgPath = contentPart != null ? contentPart.getId() : null;
        }
    }

    private final void drawData(final MemoNote memoNote, final Long startImportTime, final CallBack callBack) {
        int viewMaxWidth = DoodleConfiguration.getViewMaxWidth();
        MemoView memoView = this.memoView;
        if (memoView != null) {
            memoView.setData(memoNote != null ? memoNote.memoBean : null, viewMaxWidth, memoNote != null ? memoNote.darkMode : false, new MemoDisplayCallBack() { // from class: com.zui.notes.main.memo.MemoAppDataView$$ExternalSyntheticLambda0
                @Override // com.ink.data.interfaces.MemoDisplayCallBack
                public final void displayCompletion() {
                    MemoAppDataView.m236drawData$lambda6(this.f$0, memoNote, callBack, startImportTime);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawData$lambda-6, reason: not valid java name */
    public static final void m236drawData$lambda6(final MemoAppDataView this$0, final MemoNote memoNote, final CallBack callBack, final Long l) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callBack, "$callBack");
        if (this$0.isDoodle(memoNote)) {
            DoodleDragScaleView doodleDragScaleView = this$0.stylusView;
            if (doodleDragScaleView != null) {
                doodleDragScaleView.postDelayed(new Runnable() { // from class: com.zui.notes.main.memo.MemoAppDataView$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        MemoAppDataView.m237drawData$lambda6$lambda4(this.f$0, memoNote, callBack, l);
                    }
                }, 500L);
                return;
            }
            return;
        }
        MemoView memoView = this$0.memoView;
        if (memoView != null) {
            memoView.postDelayed(new Runnable() { // from class: com.zui.notes.main.memo.MemoAppDataView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MemoAppDataView.m238drawData$lambda6$lambda5(this.f$0, memoNote, callBack, l);
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawData$lambda-6$lambda-4, reason: not valid java name */
    public static final void m237drawData$lambda6$lambda4(MemoAppDataView this$0, MemoNote memoNote, CallBack callBack, Long l) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callBack, "$callBack");
        this$0.isLoading = false;
        if (memoNote != null) {
            memoNote.loading = false;
        }
        callBack.drawingCompletion(memoNote, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawData$lambda-6$lambda-5, reason: not valid java name */
    public static final void m238drawData$lambda6$lambda5(MemoAppDataView this$0, MemoNote memoNote, CallBack callBack, Long l) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callBack, "$callBack");
        this$0.isLoading = false;
        if (memoNote != null) {
            memoNote.loading = false;
        }
        callBack.drawingCompletion(memoNote, l);
    }

    private final boolean isDoodle(MemoNote memoNote) {
        MemoBean memoBean;
        List<MemoListBean> list;
        return (memoNote == null || (memoBean = memoNote.memoBean) == null || (list = memoBean.listInk) == null || list.size() <= 0 || list.get(0).type != 4) ? false : true;
    }

    public final void destroy() {
        DoodleEditor doodleEditor = this.doodleEditor;
        if (doodleEditor != null) {
            doodleEditor.saveFile();
        }
        DoodleEditor doodleEditor2 = this.doodleEditor;
        if (doodleEditor2 != null) {
            doodleEditor2.onDestroyEditor();
        }
        ContentPackage contentPackage = this.contentPackage;
        if (contentPackage != null) {
            contentPackage.close();
        }
        ContentPart contentPart = this.contentPart;
        if (contentPart != null) {
            contentPart.close();
        }
        MemoView memoView = this.memoView;
        if (memoView != null) {
            memoView.removeAllViews();
        }
        DoodleDragScaleView doodleDragScaleView = this.stylusView;
        if (doodleDragScaleView != null) {
            doodleDragScaleView.removeAllViews();
        }
        this.stylusView = null;
        this.memoView = null;
    }
}
