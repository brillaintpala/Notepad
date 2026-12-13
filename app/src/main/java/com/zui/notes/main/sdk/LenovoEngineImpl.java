package com.zui.notes.main.sdk;

import android.content.Context;
import android.content.Intent;
import android.icu.text.SimpleDateFormat;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.FileProvider;
import com.lenovo.api.stylusdraw.DoodleEditor;
import com.lenovo.api.stylusdraw.DoodlePaint;
import com.lenovo.api.stylusdraw.IEditorStateListener;
import com.lenovo.api.stylusdraw.data.ContentRepository;
import com.lenovo.api.stylusdraw.data.MenuItemListener;
import com.myscript.iink.ContentPackage;
import com.myscript.iink.ContentPart;
import com.myscript.iink.ContentSelection;
import com.myscript.iink.Editor;
import com.myscript.iink.PointerTool;
import com.zui.notes.common.Constants;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.sync.cloud.DataAccessProxyImpl;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public class LenovoEngineImpl implements EngineInterface {
    private static final int COLOR_ARGB_LENGTH = 9;
    private static final int COLOR_RGB_INDEX = 3;
    private static final float PEN_SIZE_EXTRA_LARGE = 4.8f;
    private static final float PEN_SIZE_EXTRA_SMALL = 0.5f;
    private static final float PEN_SIZE_LARGE = 2.5f;
    private static final float PEN_SIZE_MIDDLE = 1.2f;
    private static final float PEN_SIZE_SMALL = 0.8f;
    private Context mContext;
    private String mCurContentId;
    private int mMaxCaches;
    private ContentPackage mPackage;
    private Map<Integer, Float> penStroke;
    private Map<Integer, Integer> rubberSize;
    private String tempColor;
    private String tempWaterColor;
    private Map<Integer, Integer> waterPenStroke;
    private final Map<String, ContentPart> mContentPartMap = new HashMap();
    private final List<SdkCustomView> mAvailableViews = new ArrayList();
    private final Map<String, DoodleEditor> mOpenedEditorMap = new HashMap();
    private final Map<String, SdkCustomView> mOpenedViewMap = new HashMap();
    private final Map<SdkCustomView, MenuItemListener> menuItemListenerHashMap = new HashMap();
    private boolean isContentChanged = false;

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void initValue(View view) {
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setContentChanged(boolean z) {
        Logger.i("set contentChanged = " + z);
        this.isContentChanged = z;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void refreshBoxSelectDisplay(View view, final boolean z) {
        final DoodleEditor doodleEditor = getDoodleEditor(view);
        view.post(new Runnable() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m243lambda$refreshBoxSelectDisplay$0$comzuinotesmainsdkLenovoEngineImpl(doodleEditor, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$refreshBoxSelectDisplay$0$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m243lambda$refreshBoxSelectDisplay$0$comzuinotesmainsdkLenovoEngineImpl(DoodleEditor doodleEditor, boolean z) {
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.boxCalledBack(z);
        }
    }

    public LenovoEngineImpl(Context context) {
        this.mContext = context;
        initData();
    }

    private void initData() {
        this.penStroke = new HashMap();
        this.waterPenStroke = new HashMap();
        this.rubberSize = new HashMap();
        int[] iArr = {R.id.pen_size_extrasmall, R.id.pen_size_small, R.id.pen_size_middle, R.id.pen_size_large, R.id.pen_size_extralarge};
        float[] fArr = {0.5f, 0.8f, PEN_SIZE_MIDDLE, PEN_SIZE_LARGE, PEN_SIZE_EXTRA_LARGE};
        for (int i = 0; i < 5; i++) {
            this.penStroke.put(Integer.valueOf(iArr[i]), Float.valueOf(fArr[i]));
        }
        int[] intArray = this.mContext.getResources().getIntArray(R.array.waterPenStroke);
        for (int i2 = 0; i2 < intArray.length; i2++) {
            this.waterPenStroke.put(Integer.valueOf(iArr[i2]), Integer.valueOf(intArray[i2]));
        }
        int[] iArr2 = {R.id.rubber_size_small, R.id.rubber_size_middle, R.id.rubber_size_large, R.id.rubber_size_extralarge};
        int[] intArray2 = this.mContext.getResources().getIntArray(R.array.rubberSize);
        for (int i3 = 0; i3 < intArray2.length; i3++) {
            this.rubberSize.put(Integer.valueOf(iArr2[i3]), Integer.valueOf(intArray2[i3]));
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void openPart(View view, String str, String str2) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            doodleEditor.openPart(ContentRepository.getInstance().getPart(ContentRepository.getInstance().createPackage(str), str2), 0.0f);
        }
    }

    private DoodleEditor getDoodleEditor(View view) {
        if (view instanceof SdkCustomView) {
            for (Map.Entry<String, SdkCustomView> entry : this.mOpenedViewMap.entrySet()) {
                if (view.hashCode() == entry.getValue().hashCode()) {
                    return this.mOpenedEditorMap.get(entry.getKey());
                }
            }
        }
        Logger.d("getDoodleEditor : " + (view == null ? "null" : view.getClass().getSimpleName()));
        return null;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setPenType(boolean z, View view, final DoodlePaint.InputType inputType) {
        if (!(view instanceof SdkCustomView) || ((SdkCustomView) view).getDoodleInputView().paintType == inputType) {
            return;
        }
        Map<String, DoodleEditor> map = this.mOpenedEditorMap;
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda8
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f$0.m249lambda$setPenType$1$comzuinotesmainsdkLenovoEngineImpl(inputType, (String) obj, (DoodleEditor) obj2);
                }
            });
            return;
        }
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor == null || !isEditorPrepared(doodleEditor)) {
            return;
        }
        doodleEditor.setDoodleType(inputType);
    }

    /* JADX INFO: renamed from: lambda$setPenType$1$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m249lambda$setPenType$1$comzuinotesmainsdkLenovoEngineImpl(DoodlePaint.InputType inputType, String str, DoodleEditor doodleEditor) {
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.setDoodleType(inputType);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public PointerTool getDoodleType(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            return doodleEditor.getDoodleType();
        }
        return null;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean isEmpty(View view, String str) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            return doodleEditor.isEmpty(str);
        }
        return true;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setPenStyle(View view, String str, final int i) {
        Logger.d("setPenStyle.color: " + str + " ,widthId: " + i);
        if (TextUtils.isEmpty(str)) {
            Logger.w("setPenStyle.color: color is null");
        } else if (str.endsWith(".xml")) {
            Logger.w("setPenStyle.color:wrong color type");
        } else {
            this.tempColor = str;
            this.mOpenedEditorMap.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda7
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f$0.m248lambda$setPenStyle$2$comzuinotesmainsdkLenovoEngineImpl(i, (String) obj, (DoodleEditor) obj2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setPenStyle$2$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m248lambda$setPenStyle$2$comzuinotesmainsdkLenovoEngineImpl(int i, String str, DoodleEditor doodleEditor) {
        if (this.tempColor.length() == 9) {
            this.tempColor = DataAccessProxyImpl.LUID_SEPERATOR + this.tempColor.substring(3);
        }
        Logger.d("setPenStyle.penStroke: " + this.penStroke.get(Integer.valueOf(i)));
        if (this.penStroke.get(Integer.valueOf(i)) == null || !isEditorPrepared(doodleEditor)) {
            return;
        }
        doodleEditor.setPenStyle(this.tempColor, this.penStroke.get(Integer.valueOf(i)).floatValue());
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setHighLighterPenStyle(View view, String str, final int i) {
        this.tempWaterColor = str;
        this.mOpenedEditorMap.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m247lambda$setHighLighterPenStyle$3$comzuinotesmainsdkLenovoEngineImpl(i, (String) obj, (DoodleEditor) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setHighLighterPenStyle$3$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m247lambda$setHighLighterPenStyle$3$comzuinotesmainsdkLenovoEngineImpl(int i, String str, DoodleEditor doodleEditor) {
        String str2 = this.tempWaterColor;
        if (str2 == null) {
            Logger.w("tempWaterColor is null");
            return;
        }
        if (str2.length() == 9) {
            this.tempWaterColor = DataAccessProxyImpl.LUID_SEPERATOR + this.tempWaterColor.substring(3);
        }
        Logger.d("setHighLighterPenStyle.getWidthId: " + this.waterPenStroke.get(Integer.valueOf(i)));
        if (this.waterPenStroke.get(Integer.valueOf(i)) == null || !isEditorPrepared(doodleEditor)) {
            return;
        }
        doodleEditor.setHighlighterStyle(this.tempWaterColor, this.waterPenStroke.get(Integer.valueOf(i)).intValue());
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void unDo(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.undo();
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void reDo(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.redo();
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clear(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.clear();
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void initViewSize(View view, int i) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            doodleEditor.initViewSize(i);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void saveFile(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (!isEditorPrepared(doodleEditor) || checkContentPartClosed(doodleEditor.getPart())) {
            return;
        }
        Logger.i("isContentChanged = " + this.isContentChanged);
        if (this.isContentChanged) {
            try {
                Logger.i("call saveFile");
                doodleEditor.saveFile();
                this.isContentChanged = false;
            } catch (Exception e) {
                Logger.e("saveFile error=" + e.getMessage());
            }
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void importFile(View view, final File file) {
        final DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            view.post(new Runnable() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    doodleEditor.importFile(file.getPath());
                }
            });
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setEraserSize(View view, final int i) {
        this.mOpenedEditorMap.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m246lambda$setEraserSize$5$comzuinotesmainsdkLenovoEngineImpl(i, (String) obj, (DoodleEditor) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setEraserSize$5$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m246lambda$setEraserSize$5$comzuinotesmainsdkLenovoEngineImpl(int i, String str, DoodleEditor doodleEditor) {
        if (!isEditorPrepared(doodleEditor) || this.rubberSize.get(Integer.valueOf(i)) == null) {
            return;
        }
        doodleEditor.applyEraserMode(this.rubberSize.get(Integer.valueOf(i)).intValue());
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setEraserLineMode(View view, final int i) {
        this.mOpenedEditorMap.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m245lambda$setEraserLineMode$6$comzuinotesmainsdkLenovoEngineImpl(i, (String) obj, (DoodleEditor) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setEraserLineMode$6$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m245lambda$setEraserLineMode$6$comzuinotesmainsdkLenovoEngineImpl(int i, String str, DoodleEditor doodleEditor) {
        if (!isEditorPrepared(doodleEditor) || this.rubberSize.get(Integer.valueOf(i)) == null) {
            return;
        }
        doodleEditor.applyEraserPreciselyMode(this.rubberSize.get(Integer.valueOf(i)).intValue());
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void onFingerScribbles(View view, final boolean z) {
        Logger.d("FingerScribbles enable = " + z);
        Map<String, DoodleEditor> map = this.mOpenedEditorMap;
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda9
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f$0.m242lambda$onFingerScribbles$7$comzuinotesmainsdkLenovoEngineImpl(z, (String) obj, (DoodleEditor) obj2);
                }
            });
            return;
        }
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            doodleEditor.onFingerScribbles(z);
        }
    }

    /* JADX INFO: renamed from: lambda$onFingerScribbles$7$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m242lambda$onFingerScribbles$7$comzuinotesmainsdkLenovoEngineImpl(boolean z, String str, DoodleEditor doodleEditor) {
        Logger.d(str + "-editor finger enable:" + z);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.onFingerScribbles(z);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean canRedo(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            return doodleEditor.canRedo();
        }
        return false;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean canUndo(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            return doodleEditor.canUndo();
        }
        return false;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void onDestroyEditor(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor == null || checkContentPartClosed(doodleEditor.getPart())) {
            return;
        }
        doodleEditor.onDestroyEditor();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void oneStrokeForming(View view, boolean z) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            Logger.d("oneStrokeForming isOpen:" + z);
            doodleEditor.oneStrokeForming(z);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addMenuItemListener(SdkCustomView sdkCustomView, MenuItemListener menuItemListener) {
        this.menuItemListenerHashMap.put(sdkCustomView, menuItemListener);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clearMenuItemListener() {
        this.menuItemListenerHashMap.clear();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void copyBlock(final View view, ContentSelection contentSelection, final float f, final float f2) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.copyBlock(contentSelection);
            doodleEditor.clearSelection();
            view.postDelayed(new Runnable() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m241lambda$copyBlock$8$comzuinotesmainsdkLenovoEngineImpl(view, f, f2);
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: lambda$copyBlock$8$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m241lambda$copyBlock$8$comzuinotesmainsdkLenovoEngineImpl(View view, float f, float f2) {
        pasteBlock(view, f + 80.0f, f2 + 80.0f);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportString(View view, ContentSelection contentSelection) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        return isEditorPrepared(doodleEditor) ? doodleEditor.exportString(contentSelection) : "";
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void pasteBlock(View view, float f, float f2) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            try {
                doodleEditor.pasteBlock(f, f2);
            } catch (Exception e) {
                Logger.w("pasteBlock error！");
                e.printStackTrace();
            }
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void deleteBlock(View view, ContentSelection contentSelection) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.deleteBlock(contentSelection);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void sharePictures(Context context, View view, ContentSelection contentSelection) {
        if (!isEditorPrepared(getDoodleEditor(view))) {
            Logger.e("sharePictures: error - get doodleEditor is null.");
            return;
        }
        String strSaveBitmap = saveBitmap(context, view, contentSelection);
        if (strSaveBitmap != null) {
            File file = new File(strSaveBitmap);
            if (file.exists() && file.length() > 0) {
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(Uri.fromFile(file));
                context.sendBroadcast(intent);
                Utils.sharePictures(context, FileProvider.getUriForFile(context, this.mContext.getPackageName() + ".fileprovider", file));
                return;
            }
            Logger.e("sharePictures file is null");
            return;
        }
        Logger.e("sharePictures path is null");
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String saveBitmap(Context context, View view, ContentSelection contentSelection) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (!isEditorPrepared(doodleEditor)) {
            Logger.e("saveBitmap: error - get doodleEditor is null.");
            return null;
        }
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), Constants.Export_path);
        if (!file.exists() && !file.mkdir()) {
            Logger.e("saveBitmap: error - mkdir failed.");
            return null;
        }
        return doodleEditor.exportSelectImage(file, "Export_Note_" + new SimpleDateFormat("yyyyMMdd HH_mm_ss").format((Date) new java.sql.Date(System.currentTimeMillis())), contentSelection);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addStateListener(View view, IEditorStateListener iEditorStateListener) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (doodleEditor != null) {
            doodleEditor.addStateListener(iEditorStateListener);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clearSelection(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.clearSelection();
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportString(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        return isEditorPrepared(doodleEditor) ? doodleEditor.exportString() : "";
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean isSelection(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            return doodleEditor.isSelection();
        }
        return false;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setInitialWidth(View view, float f) {
        Logger.d("setInitialWidth: getDoodleEditor doodleEditor = " + getDoodleEditor(view));
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportImageFile(View view, File file, String str) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            return doodleEditor.exportSelectImage(file, str, null);
        }
        return null;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void waitForIdle(View view) {
        DoodleEditor doodleEditor = getDoodleEditor(view);
        if (isEditorPrepared(doodleEditor)) {
            doodleEditor.waitForIdle();
        }
    }

    private boolean isEditorPrepared(DoodleEditor doodleEditor) {
        boolean z = false;
        if (doodleEditor != null) {
            Editor editor = doodleEditor.getEditor();
            if (editor != null && !editor.isClosed()) {
                z = true;
            }
            Logger.i("isEditorPrepared::: " + z);
            return z;
        }
        Logger.e("doodleEditor is null!");
        return false;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void saveViews() {
        this.mOpenedEditorMap.forEach(new BiConsumer() { // from class: com.zui.notes.main.sdk.LenovoEngineImpl$$ExternalSyntheticLambda3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f$0.m244lambda$saveViews$9$comzuinotesmainsdkLenovoEngineImpl((String) obj, (DoodleEditor) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveViews$9$com-zui-notes-main-sdk-LenovoEngineImpl, reason: not valid java name */
    /* synthetic */ void m244lambda$saveViews$9$comzuinotesmainsdkLenovoEngineImpl(String str, DoodleEditor doodleEditor) {
        Logger.i("call saveFile");
        doodleEditor.saveFile();
        this.mOpenedViewMap.get(str).getDoodleInputView().getDrawingEditorView().close();
        this.mOpenedEditorMap.get(str).onDestroyEditor();
        this.mAvailableViews.add(this.mOpenedViewMap.get(str));
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addViews(List<SdkCustomView> list) {
        this.mAvailableViews.addAll(list);
        this.mMaxCaches = list.size();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void deleteViews(SdkCustomView... sdkCustomViewArr) {
        if (sdkCustomViewArr == null) {
            this.mAvailableViews.clear();
        } else {
            this.mAvailableViews.removeAll(Arrays.asList(sdkCustomViewArr));
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public SdkCustomView getOpenedViewById(String str) {
        return this.mOpenedViewMap.get(str);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public Map<String, SdkCustomView> getOpenedViewMap() {
        return this.mOpenedViewMap;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public List<SdkCustomView> getAvailableViews() {
        return this.mAvailableViews;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void createPackage(Note note) {
        this.mCurContentId = note.getImgFolder();
        Logger.i("mCurContentId = " + this.mCurContentId);
        ContentRepository.getInstance().setEngineDir(MainApplication.getEngine(), ImageUtils.getRootPathOfNote(this.mCurContentId));
        this.mPackage = ContentRepository.getInstance().createPackage(this.mCurContentId);
        getPartList();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public List<String> openPart(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (this.mOpenedViewMap.size() >= this.mMaxCaches) {
                for (String str2 : this.mOpenedViewMap.keySet()) {
                    if (!list.contains(str2)) {
                        NoteGraffitiHelper.getInstance().saveEmptyGraffitiSpanBeforeRelease(this.mOpenedViewMap.get(str2), false);
                        releaseOpenedPart(str2);
                        break;
                    }
                }
            }
            if (this.mOpenedViewMap.containsKey(str)) {
                Logger.w("partId " + str + " is already opened.");
            } else {
                open(str);
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void releaseOpenedPart(String str) {
        Logger.i("release partId " + str);
        if (this.mOpenedViewMap.containsKey(str)) {
            DoodleEditor doodleEditor = this.mOpenedEditorMap.get(str);
            if (doodleEditor != null) {
                Logger.v("call editor saveFile!");
                doodleEditor.saveFile();
                doodleEditor.releaseEditor();
                doodleEditor.releaseCacheBitmap();
            }
            ContentPart contentPart = this.mContentPartMap.get(str);
            if (contentPart != null) {
                Logger.v("close contentPart!");
                contentPart.close();
            }
            SdkCustomView sdkCustomView = this.mOpenedViewMap.get(str);
            if (sdkCustomView != null) {
                Logger.i("partId = " + str + " view -> " + sdkCustomView.hashCode());
                sdkCustomView.unUsingForSpan();
                sdkCustomView.setVisibility(8);
                this.mAvailableViews.add(sdkCustomView);
            }
            this.mContentPartMap.remove(str);
            this.mOpenedViewMap.remove(str);
            this.mOpenedEditorMap.remove(str);
        }
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void releaseOpenedPartList() {
        for (String str : this.mOpenedViewMap.keySet()) {
            Logger.i("releaseOpenedPartList release partId " + str);
            DoodleEditor doodleEditor = this.mOpenedEditorMap.get(str);
            if (doodleEditor != null && !checkContentPartClosed(doodleEditor.getPart())) {
                try {
                    Logger.i("isContentChanged = " + this.isContentChanged);
                    if (this.isContentChanged) {
                        Logger.i("call saveFile");
                        doodleEditor.saveFile();
                        this.isContentChanged = false;
                    }
                    doodleEditor.onDestroyEditor();
                    doodleEditor.releaseCacheBitmap();
                } catch (Exception e) {
                    Logger.e("releaseOpenedPartList doodleEditor release partId=" + str + " error=" + e.getMessage());
                }
            }
        }
        this.mOpenedViewMap.clear();
        this.mOpenedEditorMap.clear();
        this.mContentPartMap.clear();
    }

    private void getPartList() {
        int i;
        Logger.i("getPartList---");
        if (this.mPackage == null) {
            Logger.w("getPartList release error by package is null.");
            return;
        }
        Iterator<String> it = this.mOpenedViewMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Logger.v("getPartList release partId " + next);
            DoodleEditor doodleEditor = this.mOpenedEditorMap.get(next);
            if (doodleEditor != null && !checkContentPartClosed(doodleEditor.getPart())) {
                try {
                    Logger.i("isContentChanged = " + this.isContentChanged);
                    if (this.isContentChanged) {
                        Logger.i("call saveFile");
                        doodleEditor.saveFile();
                        this.isContentChanged = false;
                    }
                    doodleEditor.onDestroyEditor();
                    doodleEditor.releaseCacheBitmap();
                } catch (Exception e) {
                    Logger.e("saveFile error=" + e.getMessage());
                }
            }
        }
        if (!this.mContentPartMap.isEmpty()) {
            this.mContentPartMap.clear();
        }
        if (!this.mOpenedEditorMap.isEmpty()) {
            this.mOpenedEditorMap.clear();
        }
        if (!this.mOpenedViewMap.isEmpty()) {
            this.mOpenedViewMap.clear();
        }
        int partCount = this.mPackage.getPartCount();
        for (i = 0; i < partCount; i++) {
            ContentPart part = this.mPackage.getPart(i);
            this.mContentPartMap.put(part.getId(), part);
        }
    }

    private void open(String str) {
        ContentPart partFromCreatePackage = this.mContentPartMap.get(str);
        if (partFromCreatePackage == null) {
            try {
                partFromCreatePackage = this.mPackage.getPart(str);
            } catch (Exception e) {
                Logger.e("open error=" + e.getMessage());
                partFromCreatePackage = getPartFromCreatePackage(this.mCurContentId, str);
                if (partFromCreatePackage == null) {
                    Logger.e("open error no such part by " + str);
                    return;
                }
            }
            this.mContentPartMap.put(str, partFromCreatePackage);
        }
        SdkCustomView sdkCustomView = this.mAvailableViews.get(0);
        DoodleEditor doodleEditor = new DoodleEditor(MainApplication.getEngine(), sdkCustomView.getDoodleInputView());
        doodleEditor.addStateListener(sdkCustomView.getEditorStateListener());
        long jCurrentTimeMillis = System.currentTimeMillis();
        doodleEditor.openPart(partFromCreatePackage, 0.0f);
        doodleEditor.addMenuItemListener(this.menuItemListenerHashMap.get(sdkCustomView));
        Logger.i("open part: " + str + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " , view-> " + sdkCustomView.hashCode());
        this.mOpenedEditorMap.put(str, doodleEditor);
        this.mOpenedViewMap.put(str, sdkCustomView);
        this.mAvailableViews.remove(0);
    }

    private ContentPart getPartFromCreatePackage(String str, String str2) {
        try {
            if (this.mPackage == null) {
                this.mPackage = ContentRepository.getInstance().createPackage(str);
            }
            return ContentRepository.getInstance().getPart(this.mPackage, str2);
        } catch (Exception e) {
            Logger.e("getPartFromCreatePackage error=" + e.getMessage());
            return null;
        }
    }

    private boolean checkContentPartClosed(ContentPart contentPart) {
        if (contentPart == null) {
            return true;
        }
        if (!contentPart.isClosed()) {
            return false;
        }
        Logger.e("checkContentPartClosed contentPart isClosed");
        return true;
    }
}
