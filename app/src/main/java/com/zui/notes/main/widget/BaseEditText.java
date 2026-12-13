package com.zui.notes.main.widget;

import android.content.Context;
import android.content.Intent;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.Toast;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.share.ShareUtils;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.edit.NoteModeManager;
import com.zui.notes.main.ui.edit.paragraph.Paragraph;
import com.zui.notes.main.ui.edit.paragraph.ParagraphLayout;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.undoredo.CommandExecutor;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.VibratorHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseEditText extends EditText {
    private static final String TAG = "BaseEditText";
    private boolean hasOnceVibrator;
    protected DragBlockHelper mDragBlockHelper;
    private CommandExecutor mExecutor;
    public boolean mLayoutChanged;
    private NoteModeManager mNoteModeManager;
    private ParagraphLayout mParagraphLayout;
    private Intent mQuickSearchIntent;
    private Boolean saveTitleOrEdit;

    public BaseEditText(Context context) {
        super(context);
        this.mParagraphLayout = null;
        this.mLayoutChanged = false;
        this.mDragBlockHelper = new DragBlockHelper(this);
    }

    public BaseEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mParagraphLayout = null;
        this.mLayoutChanged = false;
        this.mDragBlockHelper = new DragBlockHelper(this);
    }

    public BaseEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mParagraphLayout = null;
        this.mLayoutChanged = false;
        this.mDragBlockHelper = new DragBlockHelper(this);
    }

    public BaseEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mParagraphLayout = null;
        this.mLayoutChanged = false;
        this.mDragBlockHelper = new DragBlockHelper(this);
    }

    public void setNoteModeManager(NoteModeManager noteModeManager) {
        this.mNoteModeManager = noteModeManager;
    }

    public NoteMode getMode() {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        return noteModeManager != null ? noteModeManager.getMode() : NoteMode.SHOW;
    }

    public boolean isPenToEdit() {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        return noteModeManager != null && noteModeManager.isPenToEdit();
    }

    public void setMode(NoteMode noteMode) {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null) {
            noteModeManager.setMode(noteMode);
        }
    }

    public void setCanChangeMode(boolean z) {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null) {
            noteModeManager.setCanChangeMode(z);
        }
    }

    public CommandExecutor getExecutor() {
        return this.mExecutor;
    }

    public void initCustomSelectionActionModeCallback(boolean z) {
        this.saveTitleOrEdit = Boolean.valueOf(z);
        setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.zui.notes.main.widget.BaseEditText.1
            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                Logger.d("checkCursor");
                BaseEditText.this.editCursorStatus(new HashMap<>(), "2");
                BaseEditText.this.mQuickSearchIntent = new Intent("android.intent.action.WEB_SEARCH");
                if (BaseEditText.this.getContext() != null && Utils.isIntentAvailable(BaseEditText.this.getContext(), BaseEditText.this.mQuickSearchIntent, null)) {
                    menu.add(0, R.id.menu_quick_search, 200, BaseEditText.this.getContext().getString(R.string.quick_search)).setShowAsAction(0);
                }
                if (BaseEditText.this.saveTitleOrEdit.booleanValue()) {
                    menu.add(0, R.id.expansion_to_choose, 199, BaseEditText.this.getContext().getString(R.string.menu_item_expand_select)).setShowAsAction(2);
                }
                menu.removeItem(android.R.id.shareText);
                menu.add(0, R.id.menu_shareText, 198, BaseEditText.this.getContext().getString(R.string.share)).setShowAsAction(2);
                return true;
            }

            /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                int selectionStart = BaseEditText.this.getSelectionStart();
                int selectionEnd = BaseEditText.this.getSelectionEnd();
                if (BaseEditText.this.saveTitleOrEdit.booleanValue()) {
                    if (BaseEditText.this.isImageSpan(selectionStart, selectionEnd)) {
                        if (FloatingViewUtils.getInstance().getBottomLlEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getBottomLlEditActivityIvCheck().setEnabled(false);
                        }
                        if (FloatingViewUtils.getInstance().getPortraitEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getPortraitEditActivityIvCheck().setEnabled(false);
                        }
                        if (FloatingViewUtils.getInstance().getPhoneEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getPhoneEditActivityIvCheck().setEnabled(false);
                        }
                    } else {
                        if (FloatingViewUtils.getInstance().getBottomLlEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getBottomLlEditActivityIvCheck().setEnabled(true);
                        }
                        if (FloatingViewUtils.getInstance().getPortraitEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getPortraitEditActivityIvCheck().setEnabled(true);
                        }
                        if (FloatingViewUtils.getInstance().getPhoneEditActivityIvCheck() != null) {
                            FloatingViewUtils.getInstance().getPhoneEditActivityIvCheck().setEnabled(true);
                        }
                    }
                }
                for (int i = 0; i < menu.size(); i++) {
                    MenuItem item = menu.getItem(i);
                    if (item.getItemId() == R.id.expansion_to_choose) {
                        ParagraphLayout paragraphLayout = BaseEditText.this.getParagraphLayout();
                        ArrayList<Paragraph> paragraphs = paragraphLayout.getParagraphs();
                        if (paragraphs == null || paragraphs.size() == 1) {
                            item.setVisible(false);
                        } else {
                            int lineForOffset = paragraphLayout.getLineForOffset(selectionStart);
                            if (lineForOffset == paragraphLayout.getLineForOffset(selectionEnd)) {
                                Paragraph paragraph = paragraphLayout.getParagraph(lineForOffset);
                                if (paragraph.start() == selectionStart) {
                                    boolean zIsLast = paragraph.isLast();
                                    int iEnd = paragraph.end();
                                    if (!zIsLast ? iEnd - 1 == selectionEnd : iEnd == selectionEnd) {
                                        item.setVisible(false);
                                    } else {
                                        item.setVisible(true);
                                    }
                                } else {
                                    item.setVisible(true);
                                }
                            } else {
                                item.setVisible(false);
                            }
                        }
                    } else if (item.getItemId() == R.id.menu_shareText) {
                        item.setVisible(BaseEditText.this.getText().subSequence(selectionStart, selectionEnd).toString().replace("￼", "").trim().length() > 0);
                    }
                }
                BaseEditText baseEditText = BaseEditText.this;
                if (baseEditText.checkImageSpanInLine(baseEditText.getSelectionEnd())) {
                    BaseEditText baseEditText2 = BaseEditText.this;
                    baseEditText2.resetSelectionWithImageSpan(baseEditText2.getSelectionEnd());
                }
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                HashMap map = new HashMap();
                map.put("type", "2");
                if (menuItem.getItemId() == R.id.menu_quick_search) {
                    map.put("function", NoteBigDataEvent.SEVEN);
                    BaseEditText.this.mQuickSearchIntent.addFlags(268435456);
                    BaseEditText.this.mQuickSearchIntent.putExtra("query", BaseEditText.this.getText().subSequence(BaseEditText.this.getSelectionStart(), BaseEditText.this.getSelectionEnd()).toString().replaceAll("￼", ""));
                    ContextHelper.INSTANCE.getActivityFromView(BaseEditText.this).startActivity(BaseEditText.this.mQuickSearchIntent);
                } else if (menuItem.getItemId() == R.id.expansion_to_choose) {
                    map.put("function", "4");
                    Paragraph paragraphForOffset = BaseEditText.this.getParagraphLayout().getParagraphForOffset(BaseEditText.this.getSelectionStart());
                    BaseEditText baseEditText = BaseEditText.this;
                    int iStart = paragraphForOffset.start();
                    boolean zIsLast = paragraphForOffset.isLast();
                    int iEnd = paragraphForOffset.end();
                    if (!zIsLast) {
                        iEnd--;
                    }
                    baseEditText.setSelection(iStart, iEnd);
                } else if (menuItem.getItemId() == R.id.menu_shareText) {
                    String strTrim = BaseEditText.this.getText().subSequence(BaseEditText.this.getSelectionStart(), BaseEditText.this.getSelectionEnd()).toString().replace("￼", "").trim();
                    if (Utils.replaceBlank(BaseEditText.this.getText().toString().replaceAll("￼", "").trim()).length() >= 20000) {
                        Toast.makeText(BaseEditText.this.getContext(), com.zui.notes.share.R.string.can_not_share_more_text, 0).show();
                        return false;
                    }
                    ShareUtils.shareText(BaseEditText.this.getContext(), strTrim);
                    map.put("function", NoteBigDataEvent.TEN);
                }
                int itemId = menuItem.getItemId();
                if (itemId != 16908337) {
                    switch (itemId) {
                        case android.R.id.selectAll:
                            map.put("function", "1");
                            break;
                        case android.R.id.cut:
                            map.put("function", "2");
                            break;
                        case android.R.id.copy:
                            map.put("function", "3");
                            break;
                        case android.R.id.paste:
                            map.put("function", "5");
                            break;
                    }
                } else {
                    map.put("function", NoteBigDataEvent.SIX);
                }
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO118, map);
                Logger.d("notesBigData zno118 ckCursor: " + map);
                return false;
            }
        });
    }

    public void editCursorStatus(HashMap<String, String> map, String str) {
        map.put("type", str);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO117, map);
        Logger.d("notesBigData zno117 editCursorStatus --> cursorStauts: " + map);
    }

    public boolean isImageSpan(int i, int i2) {
        ImageSpan[] imageSpanArr = (ImageSpan[]) getText().getSpans(i, i2, ImageSpan.class);
        return imageSpanArr != null && imageSpanArr.length > 0;
    }

    public boolean isVoiceSpan(int i, int i2) {
        VoiceSpan[] voiceSpanArr = (VoiceSpan[]) getText().getSpans(i, i2, VoiceSpan.class);
        return voiceSpanArr != null && voiceSpanArr.length > 0;
    }

    public ParagraphLayout getParagraphLayout() {
        ParagraphLayout paragraphLayout;
        synchronized (this) {
            if (this.mParagraphLayout == null || this.mLayoutChanged) {
                this.mParagraphLayout = new ParagraphLayout(getText());
                this.mLayoutChanged = false;
            }
            paragraphLayout = this.mParagraphLayout;
        }
        return paragraphLayout;
    }

    public void setExecutor(CommandExecutor commandExecutor) {
        this.mExecutor = commandExecutor;
    }

    public void resetDragColorText() {
        this.mDragBlockHelper.resetTextColor();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            selectionVibrator();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (isImageSpan(i, i2)) {
            return;
        }
        selectionVibrator();
    }

    private void selectionVibrator() {
        if (!this.hasOnceVibrator && hasSelection()) {
            VibratorHelper.INSTANCE.doOneShot(getContext());
            this.hasOnceVibrator = true;
        } else {
            if (hasSelection()) {
                return;
            }
            this.hasOnceVibrator = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkImageSpanInLine(int i) {
        Layout layout = getLayout();
        if (layout == null) {
            return false;
        }
        int lineForOffset = layout.getLineForOffset(i);
        return isImageSpan(layout.getLineStart(lineForOffset), layout.getLineEnd(lineForOffset));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSelectionWithImageSpan(int i) {
        Layout layout = getLayout();
        if (layout != null) {
            int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
            Logger.d("Checked an ImageSpan, and reset selection");
            setSelection(getSelectionStart(), lineEnd);
        }
    }

    protected boolean checkVoiceSpanInLine(int i) {
        Layout layout = getLayout();
        if (layout == null) {
            return false;
        }
        int lineForOffset = layout.getLineForOffset(i);
        return isVoiceSpan(layout.getLineStart(lineForOffset), layout.getLineEnd(lineForOffset));
    }
}
