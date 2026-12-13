package com.zui.notes.main.sdk;

import android.content.Context;
import android.view.View;
import com.lenovo.api.stylusdraw.DoodlePaint;
import com.lenovo.api.stylusdraw.IEditorStateListener;
import com.lenovo.api.stylusdraw.data.MenuItemListener;
import com.myscript.iink.ContentSelection;
import com.myscript.iink.PointerTool;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface EngineInterface {
    void addMenuItemListener(SdkCustomView sdkCustomView, MenuItemListener menuItemListener);

    void addStateListener(View view, IEditorStateListener iEditorStateListener);

    void addViews(List<SdkCustomView> list);

    boolean canRedo(View view);

    boolean canUndo(View view);

    void clear(View view);

    void clearMenuItemListener();

    void clearSelection(View view);

    void copyBlock(View view, ContentSelection contentSelection, float f, float f2);

    void createPackage(Note note);

    void deleteBlock(View view, ContentSelection contentSelection);

    void deleteViews(SdkCustomView... sdkCustomViewArr);

    String exportImageFile(View view, File file, String str);

    String exportString(View view);

    String exportString(View view, ContentSelection contentSelection);

    List<SdkCustomView> getAvailableViews();

    PointerTool getDoodleType(View view);

    SdkCustomView getOpenedViewById(String str);

    Map<String, SdkCustomView> getOpenedViewMap();

    void importFile(View view, File file);

    void initValue(View view);

    void initViewSize(View view, int i);

    boolean isEmpty(View view, String str);

    boolean isSelection(View view);

    void onDestroyEditor(View view);

    void onFingerScribbles(View view, boolean z);

    void oneStrokeForming(View view, boolean z);

    List<String> openPart(List<String> list);

    void openPart(View view, String str, String str2);

    void pasteBlock(View view, float f, float f2);

    void reDo(View view);

    void refreshBoxSelectDisplay(View view, boolean z);

    void releaseOpenedPart(String str);

    void releaseOpenedPartList();

    String saveBitmap(Context context, View view, ContentSelection contentSelection);

    void saveFile(View view);

    void saveViews();

    void setContentChanged(boolean z);

    void setEraserLineMode(View view, int i);

    void setEraserSize(View view, int i);

    void setHighLighterPenStyle(View view, String str, int i);

    void setInitialWidth(View view, float f);

    void setPenStyle(View view, String str, int i);

    void setPenType(boolean z, View view, DoodlePaint.InputType inputType);

    void sharePictures(Context context, View view, ContentSelection contentSelection);

    void unDo(View view);

    void waitForIdle(View view);
}
