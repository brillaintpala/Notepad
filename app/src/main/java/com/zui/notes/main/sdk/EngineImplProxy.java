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
import com.zui.notes.utils.Logger;
import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class EngineImplProxy implements EngineInterface {
    private volatile boolean hasDestroy = false;
    private EngineInterface mSdkEngine;

    public void engineImplProxy(EngineInterface engineInterface) {
        this.mSdkEngine = engineInterface;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void openPart(View view, String str, String str2) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.openPart(view, str, str2);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void initValue(View view) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.initValue(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean isEmpty(View view, String str) {
        if (hasDestroy()) {
            return true;
        }
        return this.mSdkEngine.isEmpty(view, str);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setPenType(boolean z, View view, DoodlePaint.InputType inputType) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.setPenType(z, view, inputType);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setPenStyle(View view, String str, int i) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.setPenStyle(view, str, i);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setHighLighterPenStyle(View view, String str, int i) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.setHighLighterPenStyle(view, str, i);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void unDo(View view) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.unDo(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void reDo(View view) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.reDo(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clear(View view) {
        this.mSdkEngine.clear(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void initViewSize(View view, int i) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.initViewSize(view, i);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void saveFile(View view) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.saveFile(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void importFile(View view, File file) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.importFile(view, file);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setEraserSize(View view, int i) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.setEraserSize(view, i);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setEraserLineMode(View view, int i) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.setEraserLineMode(view, i);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void onFingerScribbles(View view, boolean z) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.onFingerScribbles(view, z);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean canRedo(View view) {
        if (hasDestroy()) {
            return false;
        }
        return this.mSdkEngine.canRedo(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean canUndo(View view) {
        if (hasDestroy()) {
            return false;
        }
        return this.mSdkEngine.canUndo(view);
    }

    public boolean hasDestroy() {
        return this.hasDestroy;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void onDestroyEditor(View view) {
        this.mSdkEngine.onDestroyEditor(view);
        this.hasDestroy = true;
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void oneStrokeForming(View view, boolean z) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.oneStrokeForming(view, z);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addMenuItemListener(SdkCustomView sdkCustomView, MenuItemListener menuItemListener) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.addMenuItemListener(sdkCustomView, menuItemListener);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clearMenuItemListener() {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.clearMenuItemListener();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void copyBlock(View view, ContentSelection contentSelection, float f, float f2) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.copyBlock(view, contentSelection, f, f2);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportString(View view, ContentSelection contentSelection) {
        return hasDestroy() ? "" : this.mSdkEngine.exportString(view, contentSelection);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void pasteBlock(View view, float f, float f2) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.waitForIdle(view);
        this.mSdkEngine.pasteBlock(view, f, f2);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void deleteBlock(View view, ContentSelection contentSelection) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.deleteBlock(view, contentSelection);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void sharePictures(Context context, View view, ContentSelection contentSelection) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.sharePictures(context, view, contentSelection);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String saveBitmap(Context context, View view, ContentSelection contentSelection) {
        if (hasDestroy()) {
            return null;
        }
        return this.mSdkEngine.saveBitmap(context, view, contentSelection);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addStateListener(View view, IEditorStateListener iEditorStateListener) {
        if (hasDestroy()) {
            return;
        }
        this.mSdkEngine.addStateListener(view, iEditorStateListener);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public PointerTool getDoodleType(View view) {
        return this.mSdkEngine.getDoodleType(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void clearSelection(View view) {
        this.mSdkEngine.clearSelection(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportString(View view) {
        return this.mSdkEngine.exportString(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public boolean isSelection(View view) {
        return this.mSdkEngine.isSelection(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setInitialWidth(View view, float f) {
        this.mSdkEngine.setInitialWidth(view, f);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public String exportImageFile(View view, File file, String str) {
        return this.mSdkEngine.exportImageFile(view, file, str);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void waitForIdle(View view) {
        this.mSdkEngine.waitForIdle(view);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void saveViews() {
        this.mSdkEngine.saveViews();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void addViews(List<SdkCustomView> list) {
        this.mSdkEngine.addViews(list);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void deleteViews(SdkCustomView... sdkCustomViewArr) {
        this.mSdkEngine.deleteViews(sdkCustomViewArr);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public SdkCustomView getOpenedViewById(String str) {
        return this.mSdkEngine.getOpenedViewById(str);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public Map<String, SdkCustomView> getOpenedViewMap() {
        return this.mSdkEngine.getOpenedViewMap();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public List<SdkCustomView> getAvailableViews() {
        return this.mSdkEngine.getAvailableViews();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void createPackage(Note note) {
        this.mSdkEngine.createPackage(note);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public List<String> openPart(List<String> list) {
        Logger.d("openPart ");
        return this.mSdkEngine.openPart(list);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void releaseOpenedPart(String str) {
        Logger.d("releaseOpenedPart ");
        this.mSdkEngine.releaseOpenedPart(str);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void releaseOpenedPartList() {
        Logger.d("releaseOpenedPartList ");
        this.mSdkEngine.releaseOpenedPartList();
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void setContentChanged(boolean z) {
        this.mSdkEngine.setContentChanged(z);
    }

    @Override // com.zui.notes.main.sdk.EngineInterface
    public void refreshBoxSelectDisplay(View view, boolean z) {
        this.mSdkEngine.refreshBoxSelectDisplay(view, z);
    }
}
