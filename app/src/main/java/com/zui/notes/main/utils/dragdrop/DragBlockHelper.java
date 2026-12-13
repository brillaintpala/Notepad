package com.zui.notes.main.utils.dragdrop;

import android.app.Activity;
import android.content.ClipData;
import android.graphics.Canvas;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.ContentInfo;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.core.util.Predicate;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;
import androidx.core.view.ViewCompat;
import androidx.draganddrop.DropHelper;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.home.MainViewModel;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.IImage;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.NotRecognizedSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.spans.helper.SaveImage;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NoteTitleText;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import com.zui.notes.main.widget.rich.SpanClickListener;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.VibratorHelper;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public class DragBlockHelper {
    private static boolean hasDragEnd = true;
    private static long longDragTime;
    private final EditText mEditText;
    private final ForegroundColorSpan mForegroundColorSpan;
    private boolean isImageShan = false;
    private boolean isGRAFFITISpans = false;
    private CharSequence textString = "";
    private boolean isTodoSpan = false;
    private boolean isExecuteDragDrop = false;

    public static boolean isInExtractedMode() {
        return true;
    }

    public static void setDragEnd(boolean z) {
        hasDragEnd = z;
    }

    public static boolean isDragEnd() {
        return hasDragEnd;
    }

    public boolean isExecuteDragDrop() {
        return this.isExecuteDragDrop;
    }

    public void setExecuteDragDrop(boolean z) {
        this.isExecuteDragDrop = z;
    }

    public DragBlockHelper(EditText editText) {
        this.mEditText = editText;
        this.mForegroundColorSpan = new ForegroundColorSpan(editText.getContext().getColor(R.color.not_sync_tips_c));
    }

    public static boolean fromOutWithClipData() {
        return System.currentTimeMillis() - longDragTime > 800;
    }

    public final boolean onReceiveContent(Function0<String> function0, Function0<String> function1, ContentInfo contentInfo) {
        boolean z;
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.w("onReceiveContent payload editable is null");
            return false;
        }
        if (Selection.getSelectionEnd(text) == -1) {
            Logger.w("onReceiveContent payload selectionEnd is -1");
            return false;
        }
        ClipData.Item itemAt = contentInfo.getClip().getItemAt(0);
        if (itemAt == null) {
            Logger.w("onReceiveContent payload item is null");
            return false;
        }
        Uri uri = itemAt.getUri();
        CharSequence text2 = itemAt.getText();
        if (uri == null && text2 == null) {
            Logger.w("onReceiveContent payload uri and text is null");
            return false;
        }
        if (text2 == null) {
            text2 = "";
        }
        if (text2.length() + text.length() > 20000) {
            Utils.showToast(this.mEditText.getContext(), this.mEditText.getResources().getString(R.string.note_too_long));
            return false;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(text2);
        extracted(function0, function1, false, spannableStringBuilderValueOf);
        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), ImageSpan.class);
        boolean z2 = imageSpanArr.length > 0 && spannableStringBuilderValueOf.getSpanStart(imageSpanArr[0]) == 0;
        TodoSpan[] todoSpanArr = (TodoSpan[]) spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), TodoSpan.class);
        if (todoSpanArr.length > 0) {
            z = spannableStringBuilderValueOf.getSpanStart(todoSpanArr[0]) == 0;
        } else {
            z = false;
        }
        insertNewContent(text, this.mEditText.getLayout(), z2 ? 3 : 0, z, spannableStringBuilderValueOf);
        return true;
    }

    public final boolean dragToTitle(LocalDragData localDragData, NotesEditText notesEditText) {
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.w("dragToTitle editable is null");
            return false;
        }
        SpannableStringBuilder contentString = localDragData.getContentString();
        if (((SpanClickListener[]) contentString.getSpans(0, contentString.length(), SpanClickListener.class)).length > 0) {
            Logger.w("dragToTitle title accept only text");
            return false;
        }
        if (localDragData.isSameNote()) {
            if (localDragData.isFromTitle()) {
                text.delete(localDragData.getSelectionStart(), localDragData.getSelectionEnd());
            } else if (notesEditText != null && notesEditText.getEditableText() != null) {
                notesEditText.getEditableText().delete(localDragData.getSelectionStart(), localDragData.getSelectionEnd());
            }
        }
        text.insert(Selection.getSelectionEnd(text), contentString);
        return true;
    }

    public final boolean dragToContent(Function0<String> function0, Function0<String> function1, LocalDragData localDragData, NoteTitleText noteTitleText) {
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.w("dragToContent editable is null");
            return false;
        }
        int selectionEnd = Selection.getSelectionEnd(text);
        if (selectionEnd == -1) {
            Logger.w("onReceiveContent payload selectionEnd is -1");
            return false;
        }
        Layout layout = this.mEditText.getLayout();
        SpannableStringBuilder contentString = localDragData.getContentString();
        int selectionStart = localDragData.getSelectionStart();
        int selectionEnd2 = localDragData.getSelectionEnd();
        if (contentString.length() + text.length() > 20000) {
            Utils.showToast(this.mEditText.getContext(), this.mEditText.getResources().getString(R.string.note_too_long));
            return false;
        }
        if (((NotesEditText) this.mEditText).getImageCount() + ((ImageSpan[]) contentString.getSpans(0, contentString.length(), ImageSpan.class)).length > 10 && !localDragData.isSameNote()) {
            Utils.showNewToast(this.mEditText.getContext(), this.mEditText.getResources().getString(R.string.too_many_pics_can_not_add));
            return false;
        }
        if (!localDragData.isFromTitle() && localDragData.isSameNote() && selectionEnd >= selectionStart && selectionEnd <= selectionEnd2) {
            Logger.i("dragToContent selectionEnd = " + selectionEnd + " deleteSelectionStart = " + selectionStart + " deleteSelectionEnd = " + selectionEnd2);
            return false;
        }
        if (localDragData.isSameNote()) {
            if (!localDragData.isFromTitle()) {
                deleteOldContent(text, layout, selectionStart, selectionEnd2);
            } else if (noteTitleText != null && noteTitleText.getEditableText() != null) {
                noteTitleText.getEditableText().delete(selectionStart, selectionEnd2);
            }
        }
        if (!localDragData.isFromTitle()) {
            extracted(function0, function1, localDragData.isSameNote(), contentString);
        }
        insertNewContent(text, layout, localDragData.getStartWithImageFlag(), localDragData.isStartWithTodo(), contentString);
        return true;
    }

    private void extracted(Function0<String> function0, Function0<String> function1, boolean z, SpannableStringBuilder spannableStringBuilder) {
        IImage[] iImageArr = (IImage[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), IImage.class);
        final VoiceSpan[] voiceSpanArr = (VoiceSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), VoiceSpan.class);
        if (!z) {
            String strInvoke = function0.invoke();
            if (iImageArr != null && iImageArr.length > 0) {
                Logger.d("onReceiveContent images.length: " + iImageArr.length);
                for (IImage iImage : iImageArr) {
                    SaveImage.getInstance().saveBitmap(strInvoke, iImage instanceof EmptyGraffitiSpan ? ((EmptyGraffitiSpan) iImage).getGraffitiPath() : ImageUtils.getImageAbsolutePath(iImage.getFileName(), iImage.getFolder()), iImage);
                    iImage.setPath(strInvoke, iImage.getFileName());
                }
            }
            final String strInvoke2 = function1.invoke();
            CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.utils.dragdrop.DragBlockHelper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.m346lambda$extracted$0$comzuinotesmainutilsdragdropDragBlockHelper(voiceSpanArr, strInvoke2);
                }
            });
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            appendComma(sb, "1");
            if (iImageArr != null && iImageArr.length != 0) {
                appendComma(sb, "2");
            }
            if (voiceSpanArr != null && voiceSpanArr.length != 0) {
                appendComma(sb, "4");
            }
            Logger.d("stringBuilder: " + ((Object) sb));
            HashMap map = new HashMap();
            map.put("type", sb.toString());
            UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO135, map);
        }
    }

    /* JADX INFO: renamed from: lambda$extracted$0$com-zui-notes-main-utils-dragdrop-DragBlockHelper, reason: not valid java name */
    /* synthetic */ void m346lambda$extracted$0$comzuinotesmainutilsdragdropDragBlockHelper(VoiceSpan[] voiceSpanArr, String str) throws Throwable {
        for (VoiceSpan voiceSpan : voiceSpanArr) {
            FileHelper.copyFile(DataUtil.INSTANCE.getImageFolderPath(this.mEditText.getContext(), voiceSpan.getFolder()) + File.separator + voiceSpan.getFileName(), DataUtil.INSTANCE.getImageFolderPath(this.mEditText.getContext(), str) + File.separator + voiceSpan.getFileName());
            voiceSpan.setFolder(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147  */
    /* JADX WARN: Code duplicated, block: B:49:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7 A[SYNTHETIC] */
    private void deleteOldContent(Editable editable, Layout layout, int i, int i2) {
        int spanStart;
        boolean z;
        int spanEnd;
        boolean z2;
        TodoSpan[] todoSpanArr;
        int length;
        int i3;
        boolean z3;
        TodoSpan todoSpan;
        int lineForOffset = layout.getLineForOffset(i);
        int lineForOffset2 = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        int lineStart2 = layout.getLineStart(lineForOffset2);
        int lineEnd2 = layout.getLineEnd(lineForOffset2);
        TodoSpan[] todoSpanArr2 = (TodoSpan[]) editable.getSpans(lineStart, lineEnd, TodoSpan.class);
        TodoSpan[] todoSpanArr3 = (TodoSpan[]) editable.getSpans(lineStart2, lineEnd2, TodoSpan.class);
        ImageSpan[] imageSpanArr = (ImageSpan[]) editable.getSpans(lineStart2, lineEnd2, ImageSpan.class);
        if (todoSpanArr2.length > 0) {
            spanStart = editable.getSpanStart(todoSpanArr2[0]);
            if (spanStart != i) {
                spanStart = i;
                z = false;
            }
            if (imageSpanArr.length == 1) {
                if (lineForOffset == lineForOffset2 || z) {
                    if (todoSpanArr3.length > 0) {
                        spanEnd = editable.getSpanEnd(todoSpanArr3[0]);
                        if (spanEnd != i2 || (spanEnd - i2 == 1 && Utils.isNextLineChar(editable.subSequence(spanEnd - 1, spanEnd).toString()))) {
                        }
                        todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
                        length = todoSpanArr.length;
                        i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                z3 = z;
                                break;
                            }
                            int i4 = length;
                            todoSpan = todoSpanArr[i3];
                            if (i3 == 0 || z) {
                                z3 = z;
                                if (i3 != todoSpanArr.length - 1 && !z2) {
                                    break;
                                } else {
                                    todoSpan.remove(editable);
                                }
                            } else {
                                z3 = z;
                            }
                            i3++;
                            length = i4;
                            z = z3;
                        }
                        Logger.d("deleteOldContent startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + spanEnd + " isDeleteStartTodoSpan = " + z3 + " isDeleteEndTodoSpan = " + z2);
                        if (spanStart == lineStart || lineEnd2 - spanEnd != 1 || !Utils.isNextLineChar(editable.subSequence(lineEnd2 - 1, lineEnd2).toString())) {
                            lineEnd2 = spanEnd;
                        }
                        if (spanStart != lineStart && lineForOffset != lineForOffset2) {
                            editable.insert(spanStart, Constants.NLINE_CHAR);
                            spanStart++;
                            lineEnd2++;
                        }
                        editable.delete(spanStart, lineEnd2);
                    }
                    spanEnd = i2;
                }
                spanEnd = i2;
                z2 = false;
                todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
                length = todoSpanArr.length;
                i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z3 = z;
                        break;
                    }
                    int i5 = length;
                    todoSpan = todoSpanArr[i3];
                    if (i3 == 0) {
                        z3 = z;
                        if (i3 != todoSpanArr.length - 1) {
                        }
                        todoSpan.remove(editable);
                    } else {
                        z3 = z;
                        if (i3 != todoSpanArr.length - 1) {
                        }
                        todoSpan.remove(editable);
                    }
                    i3++;
                    length = i5;
                    z = z3;
                }
                Logger.d("deleteOldContent startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + spanEnd + " isDeleteStartTodoSpan = " + z3 + " isDeleteEndTodoSpan = " + z2);
                if (spanStart == lineStart) {
                    lineEnd2 = spanEnd;
                } else {
                    lineEnd2 = spanEnd;
                }
                if (spanStart != lineStart) {
                    editable.insert(spanStart, Constants.NLINE_CHAR);
                    spanStart++;
                    lineEnd2++;
                }
                editable.delete(spanStart, lineEnd2);
            }
            spanEnd = lineEnd2;
            z2 = true;
            todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
            length = todoSpanArr.length;
            i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z3 = z;
                    break;
                }
                int i6 = length;
                todoSpan = todoSpanArr[i3];
                if (i3 == 0) {
                    z3 = z;
                    if (i3 != todoSpanArr.length - 1) {
                    }
                    todoSpan.remove(editable);
                } else {
                    z3 = z;
                    if (i3 != todoSpanArr.length - 1) {
                    }
                    todoSpan.remove(editable);
                }
                i3++;
                length = i6;
                z = z3;
            }
            Logger.d("deleteOldContent startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + spanEnd + " isDeleteStartTodoSpan = " + z3 + " isDeleteEndTodoSpan = " + z2);
            if (spanStart == lineStart) {
                lineEnd2 = spanEnd;
            } else {
                lineEnd2 = spanEnd;
            }
            if (spanStart != lineStart) {
                editable.insert(spanStart, Constants.NLINE_CHAR);
                spanStart++;
                lineEnd2++;
            }
            editable.delete(spanStart, lineEnd2);
        }
        spanStart = i;
        z = true;
        if (imageSpanArr.length == 1) {
            if (lineForOffset == lineForOffset2) {
                if (todoSpanArr3.length > 0) {
                    spanEnd = editable.getSpanEnd(todoSpanArr3[0]);
                    if (spanEnd != i2) {
                    }
                } else {
                    spanEnd = i2;
                }
            } else if (todoSpanArr3.length > 0) {
                spanEnd = editable.getSpanEnd(todoSpanArr3[0]);
                if (spanEnd != i2) {
                }
            } else {
                spanEnd = i2;
            }
            todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
            length = todoSpanArr.length;
            i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z3 = z;
                    break;
                }
                int i7 = length;
                todoSpan = todoSpanArr[i3];
                if (i3 == 0) {
                    z3 = z;
                    if (i3 != todoSpanArr.length - 1) {
                    }
                    todoSpan.remove(editable);
                } else {
                    z3 = z;
                    if (i3 != todoSpanArr.length - 1) {
                    }
                    todoSpan.remove(editable);
                }
                i3++;
                length = i7;
                z = z3;
            }
            Logger.d("deleteOldContent startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + spanEnd + " isDeleteStartTodoSpan = " + z3 + " isDeleteEndTodoSpan = " + z2);
            if (spanStart == lineStart) {
                lineEnd2 = spanEnd;
            } else {
                lineEnd2 = spanEnd;
            }
            if (spanStart != lineStart) {
                editable.insert(spanStart, Constants.NLINE_CHAR);
                spanStart++;
                lineEnd2++;
            }
            editable.delete(spanStart, lineEnd2);
        }
        spanEnd = lineEnd2;
        z2 = true;
        todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
        length = todoSpanArr.length;
        i3 = 0;
        while (true) {
            if (i3 >= length) {
                z3 = z;
                break;
            }
            int i8 = length;
            todoSpan = todoSpanArr[i3];
            if (i3 == 0) {
                z3 = z;
                if (i3 != todoSpanArr.length - 1) {
                }
                todoSpan.remove(editable);
            } else {
                z3 = z;
                if (i3 != todoSpanArr.length - 1) {
                }
                todoSpan.remove(editable);
            }
            i3++;
            length = i8;
            z = z3;
        }
        Logger.d("deleteOldContent startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + spanEnd + " isDeleteStartTodoSpan = " + z3 + " isDeleteEndTodoSpan = " + z2);
        if (spanStart == lineStart) {
            lineEnd2 = spanEnd;
        } else {
            lineEnd2 = spanEnd;
        }
        if (spanStart != lineStart) {
            editable.insert(spanStart, Constants.NLINE_CHAR);
            spanStart++;
            lineEnd2++;
        }
        editable.delete(spanStart, lineEnd2);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e7  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01e7, please report this as an issue */
    private void insertNewContent(Editable editable, Layout layout, int i, boolean z, SpannableStringBuilder spannableStringBuilder) {
        int i2;
        SpannableStringBuilder spannableStringBuilder2;
        int i3;
        boolean z2;
        int i4;
        SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
        int selectionEnd = Selection.getSelectionEnd(editable);
        int lineForOffset = layout.getLineForOffset(selectionEnd);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        String strTrim = editable.subSequence(lineStart, lineEnd).toString().trim();
        TodoSpan[] todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd, TodoSpan.class);
        ClickReplacementSpan[] clickReplacementSpanArr = (ClickReplacementSpan[]) editable.getSpans(lineStart, lineEnd, ClickReplacementSpan.class);
        int length = clickReplacementSpanArr.length;
        boolean z3 = lineStart == lineEnd || (Utils.isBlankLine(strTrim) && (todoSpanArr.length == 0 && length == 0));
        if (i == 2 || i == 1) {
            spannableStringBuilder3.append(Constants.NLINE_CHAR);
        }
        Logger.d("insertNewContent selectionEnd = " + selectionEnd + " line = " + lineForOffset + " lineStart = " + lineStart + " lineEnd = " + lineEnd + " isBlank = " + z3 + " startWithImageFlag = " + i + " isStartWithTodo = " + z + " todoSpans.length = " + todoSpanArr.length + " imageSpans.length = " + length);
        int i5 = 0;
        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder3.getSpans(0, spannableStringBuilder.length() - 1, ImageSpan.class);
        int length2 = imageSpanArr.length;
        while (i5 < length2) {
            imageSpanArr[i5].setTranslucent(false);
            i5++;
            length2 = length2;
            lineForOffset = lineForOffset;
        }
        int i6 = lineForOffset;
        if (!z3) {
            boolean z4 = lineStart == selectionEnd;
            if (todoSpanArr.length > 0) {
                TodoSpan todoSpan = todoSpanArr[0];
                int spanStart = editable.getSpanStart(todoSpan);
                int spanEnd = editable.getSpanEnd(todoSpan);
                int i7 = lineEnd - 1;
                boolean zIsNextLineChar = Utils.isNextLineChar(editable.subSequence(i7, lineEnd).toString());
                if (i != 0 || z) {
                    if (zIsNextLineChar) {
                        lineEnd = i7;
                    }
                    editable.insert(lineEnd, Constants.NLINE_CHAR);
                    todoSpan.resetSpanRange(editable, spanStart, spanEnd);
                    selectionEnd = lineEnd + 1;
                } else {
                    SpanClickListener[] spanClickListenerArr = (SpanClickListener[]) spannableStringBuilder3.getSpans(0, spannableStringBuilder.length(), SpanClickListener.class);
                    if (spanClickListenerArr.length > 0) {
                        SpanClickListener spanClickListener = spanClickListenerArr[0];
                        if (!zIsNextLineChar) {
                            i4 = 1;
                            if (lineEnd - lineStart == 1) {
                            }
                            editable.insert(lineEnd, spannableStringBuilder3);
                            todoSpan.resetSpanRange(editable, spanStart, (spanEnd + spannableStringBuilder3.getSpanStart(spanClickListener)) - i4);
                            return;
                        }
                        i4 = 1;
                        lineEnd = i7;
                        editable.insert(lineEnd, spannableStringBuilder3);
                        todoSpan.resetSpanRange(editable, spanStart, (spanEnd + spannableStringBuilder3.getSpanStart(spanClickListener)) - i4);
                        return;
                    }
                    editable.insert(selectionEnd, spannableStringBuilder3);
                    todoSpan.resetSpanRange(editable, spanStart, spanEnd + spannableStringBuilder.length());
                    return;
                }
            } else if (length > 0) {
                ClickReplacementSpan clickReplacementSpan = clickReplacementSpanArr[0];
                int spanStart2 = editable.getSpanStart(clickReplacementSpan);
                int spanEnd2 = editable.getSpanEnd(clickReplacementSpan);
                if ((clickReplacementSpan instanceof ImageSpan) && ((ImageSpan) clickReplacementSpan).getSizeType() != ImageSpan.ImageSpanSizeType.MAX.getNum() && (i == 1 || i == 2)) {
                    ImageSpan imageSpan = imageSpanArr[0];
                    if (layout.getWidth() - layout.getLineWidth(i6) > imageSpan.getShowWidth()) {
                        if (selectionEnd == lineStart) {
                            if (((ImageSpan[]) editable.getSpans(selectionEnd, selectionEnd + 1, ImageSpan.class))[0].getShowHeight() > imageSpan.getShowHeight()) {
                            }
                        } else {
                            ImageSpan[] imageSpanArr2 = (ImageSpan[]) editable.getSpans(selectionEnd - 1, selectionEnd, ImageSpan.class);
                            if (imageSpanArr2.length <= 0 || imageSpanArr2[0].getShowHeight() >= imageSpan.getShowHeight()) {
                                ImageSpan[] imageSpanArr3 = (ImageSpan[]) editable.getSpans(selectionEnd, selectionEnd + 1, ImageSpan.class);
                                z2 = (imageSpanArr3 != null && imageSpanArr3.length > 0) && imageSpanArr3[0].getShowHeight() > imageSpan.getShowHeight();
                            }
                        }
                    }
                    if (z2) {
                        selectionEnd = i6 == layout.getLineCount() - 1 ? lineEnd + 1 : lineEnd;
                    } else if (selectionEnd != lineEnd) {
                        spannableStringBuilder2 = (SpannableStringBuilder) spannableStringBuilder3.subSequence(0, spannableStringBuilder.length() - 1);
                        spannableStringBuilder3 = spannableStringBuilder2;
                    } else {
                        selectionEnd = -1;
                    }
                } else if (length > 1) {
                    ClickReplacementSpan clickReplacementSpan2 = clickReplacementSpanArr[length - 1];
                    int spanStart3 = editable.getSpanStart(clickReplacementSpan2);
                    int spanEnd3 = editable.getSpanEnd(clickReplacementSpan2);
                    if (z4) {
                        editable.insert(selectionEnd, Constants.NLINE_CHAR);
                        clickReplacementSpan.resetSpanRange(editable, spanStart2 + 1, spanEnd2 + 1);
                    } else {
                        if (selectionEnd > spanStart2 && selectionEnd < spanEnd3) {
                            editable.insert(selectionEnd, Constants.NLINE_CHAR);
                            editable.insert(selectionEnd, Constants.NLINE_CHAR);
                        } else {
                            editable.insert(selectionEnd, Constants.NLINE_CHAR);
                            clickReplacementSpan2.resetSpanRange(editable, spanStart3, spanEnd3);
                        }
                        selectionEnd++;
                    }
                } else {
                    editable.insert(selectionEnd, Constants.NLINE_CHAR);
                    if (z4) {
                        spanStart2++;
                    }
                    if (z4) {
                        spanEnd2++;
                    }
                    clickReplacementSpan.resetSpanRange(editable, spanStart2, spanEnd2);
                    if (!z4) {
                        selectionEnd++;
                    }
                }
            } else if (i != 0 || z) {
                if ((z4 || selectionEnd >= lineEnd - 1) && (selectionEnd != (i2 = lineEnd - 1) || Utils.isNextLineChar(editable.subSequence(i2, lineEnd).toString()))) {
                    spannableStringBuilder2 = spannableStringBuilder3;
                } else {
                    if (i != 2) {
                        i3 = 1;
                        if (i != 1) {
                            spannableStringBuilder2 = spannableStringBuilder3;
                        }
                        editable.insert(selectionEnd, Constants.NLINE_CHAR);
                    } else {
                        i3 = 1;
                    }
                    spannableStringBuilder2 = (SpannableStringBuilder) spannableStringBuilder3.subSequence(0, spannableStringBuilder.length() - i3);
                    editable.insert(selectionEnd, Constants.NLINE_CHAR);
                }
                editable.insert(selectionEnd, Constants.NLINE_CHAR);
                if (!z4) {
                    selectionEnd++;
                }
                spannableStringBuilder3 = spannableStringBuilder2;
            }
            editable.insert(selectionEnd, spannableStringBuilder3);
            Selection.setSelection(editable, selectionEnd + spannableStringBuilder3.length());
            return;
        }
        if (lineStart != lineEnd) {
            editable.replace(lineStart, lineEnd, Constants.NLINE_CHAR);
        }
        editable.insert(lineStart, spannableStringBuilder3);
    }

    public final boolean onReceiveContent(ContentInfo contentInfo) {
        EditText editText;
        if (Build.VERSION.SDK_INT < 31 || (editText = this.mEditText) == null) {
            return true;
        }
        Editable text = editText.getText();
        if (text == null) {
            Logger.w("onReceiveContent payload editable is null");
            return false;
        }
        ClipData.Item itemAt = contentInfo.getClip().getItemAt(0);
        if (itemAt == null) {
            Logger.w("onReceiveContent payload item is null");
            return false;
        }
        CharSequence text2 = itemAt.getText();
        if (text2 == null) {
            Logger.w("onReceiveContent payload text is null");
            return false;
        }
        this.mEditText.getText().insert(Selection.getSelectionEnd(text), text2);
        return true;
    }

    private void appendComma(StringBuilder sb, String str) {
        if (sb.length() != 0) {
            sb.append(",");
        }
        sb.append(str);
    }

    public boolean fromClipboardOrUri(ContentInfo contentInfo) {
        return contentInfo.getSource() == 1 || contentInfo.getClip().getItemAt(0).getUri() != null;
    }

    public final boolean performLongClick(Callable<Boolean> callable, int i, int i2) throws Exception {
        Uri uriForFile;
        Uri uri;
        ClipData clipDataNewUri;
        TodoSpan todoSpan;
        int spanEnd;
        Editable text = this.mEditText.getText();
        this.isImageShan = false;
        this.isGRAFFITISpans = false;
        this.isTodoSpan = false;
        Long noteID = ((NotesEditText) this.mEditText).getNoteID();
        if (text == null || noteID == null) {
            return runnableCall(callable);
        }
        ((NotesEditText) this.mEditText).setMode(NoteMode.EDIT);
        ImageSpan[] imageSpanArr = (ImageSpan[]) text.getSpans(i, i2, ImageSpan.class);
        NotRecognizedSpan[] notRecognizedSpanArr = (NotRecognizedSpan[]) text.getSpans(i, i2, NotRecognizedSpan.class);
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(i, i2, EmptyGraffitiSpan.class);
        if (i == i2 || imageSpanArr == null || imageSpanArr.length <= 0) {
            uriForFile = null;
        } else {
            ((NotesEditText) this.mEditText).setMode(NoteMode.ISIMGSPANDRAG);
            this.isImageShan = true;
            uriForFile = null;
            for (ImageSpan imageSpan : imageSpanArr) {
                uriForFile = FileProvider.getUriForFile(this.mEditText.getContext(), this.mEditText.getContext().getPackageName() + ".fileprovider", new File(ImageUtils.getImageAbsolutePath(imageSpan.getFileName(), imageSpan.getFolder())));
            }
        }
        if (emptyGraffitiSpanArr != null && emptyGraffitiSpanArr.length > 0) {
            return runnableCall(callable);
        }
        if (notRecognizedSpanArr != null && notRecognizedSpanArr.length > 0) {
            return runnableCall(callable);
        }
        if (((VoiceSpan[]) text.getSpans(i, i2, VoiceSpan.class)).length != 0) {
            return runnableCall(callable);
        }
        TodoSpan[] todoSpanArr = (TodoSpan[]) text.getSpans(i, i2, TodoSpan.class);
        if (todoSpanArr != null && todoSpanArr.length > 0) {
            this.isTodoSpan = true;
        }
        this.textString = text.subSequence(i, i2).toString().replaceAll("￼", "");
        CharSequence charSequenceSubSequence = text.subSequence(i, i2);
        if (charSequenceSubSequence.toString().trim().length() == 0) {
            return runnableCall(callable);
        }
        longDragTime = System.currentTimeMillis();
        DragChangeFragmentState.restoreChangedFragment();
        this.mEditText.getEditableText().setSpan(this.mForegroundColorSpan, i, i2, 33);
        LocalDragData localDragDataObtain = LocalDragData.obtain();
        localDragDataObtain.setFromTitle(false);
        localDragDataObtain.setSelectionStart(i);
        localDragDataObtain.setSelectionEnd(i2);
        localDragDataObtain.setContentString(SpannableStringBuilder.valueOf(charSequenceSubSequence));
        localDragDataObtain.setOriginId(noteID.longValue());
        Layout layout = this.mEditText.getLayout();
        int lineForOffset = layout.getLineForOffset(i);
        int lineForOffset2 = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        int lineStart2 = layout.getLineStart(lineForOffset2);
        int lineEnd2 = layout.getLineEnd(lineForOffset2);
        ImageSpan[] imageSpanArr2 = (ImageSpan[]) text.getSpans(lineStart, lineEnd, ImageSpan.class);
        if (!this.isImageShan || imageSpanArr2.length <= 0) {
            localDragDataObtain.setStartWithImageFlag(0);
        } else if (lineForOffset != lineForOffset2) {
            localDragDataObtain.setStartWithImageFlag(3);
        } else {
            localDragDataObtain.setStartWithImageFlag(imageSpanArr2[0].getSizeType() == ImageSpan.ImageSpanSizeType.MIN.getNum() ? 1 : 2);
        }
        ImageSpan[] imageSpanArr3 = (ImageSpan[]) text.getSpans(i, i2, ImageSpan.class);
        int length = imageSpanArr3.length;
        int i3 = 0;
        while (i3 < length) {
            imageSpanArr3[i3].setTranslucent(true);
            i3++;
            length = length;
            uriForFile = uriForFile;
        }
        Uri uri2 = uriForFile;
        localDragDataObtain.setImageSpans(imageSpanArr3);
        TodoSpan[] todoSpanArr2 = (TodoSpan[]) text.getSpans(lineStart, lineEnd, TodoSpan.class);
        if (todoSpanArr2.length > 0) {
            TodoSpan todoSpan2 = todoSpanArr2[0];
            int spanStart = text.getSpanStart(todoSpan2);
            int spanEnd2 = text.getSpanEnd(todoSpan2);
            localDragDataObtain.setStartWithTodo(spanStart == i && (lineForOffset2 - lineForOffset > 0 || i2 == spanEnd2 || (spanEnd2 - i2 == 1 && Utils.isNextLineChar(text.subSequence(spanEnd2 + (-1), spanEnd2).toString()))));
            if (!localDragDataObtain.isStartWithTodo()) {
                todoSpan2.remove(localDragDataObtain.getContentString());
            }
        }
        TodoSpan[] todoSpanArr3 = (TodoSpan[]) text.getSpans(lineStart2, lineEnd2, TodoSpan.class);
        if (lineForOffset != lineForOffset2 && todoSpanArr3.length > 0 && (spanEnd = text.getSpanEnd((todoSpan = todoSpanArr3[0]))) != i2 && (spanEnd - i2 != 1 || !Utils.isNextLineChar(text.subSequence(spanEnd - 1, spanEnd).toString()))) {
            todoSpan.remove(localDragDataObtain.getContentString());
        }
        if (localDragDataObtain.getStartWithImageFlag() == 0 && !(this.textString.length() == 0 && this.isImageShan)) {
            clipDataNewUri = ClipData.newPlainText(null, charSequenceSubSequence);
            uri = uri2;
        } else if (uri2 != null) {
            uri = uri2;
            clipDataNewUri = ClipData.newUri(this.mEditText.getContext().getContentResolver(), charSequenceSubSequence, uri);
        } else {
            uri = uri2;
            clipDataNewUri = null;
        }
        Logger.d("performLongClick data = " + clipDataNewUri + " startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " isImageShan = " + this.isImageShan + " length = " + this.textString.length() + " uri = " + uri + " localDragData = " + localDragDataObtain);
        int i4 = (this.textString.length() <= 0 || !this.isImageShan) ? 257 : 0;
        NoteDragShadowBuilder textThumbnailBuilder = getTextThumbnailBuilder(charSequenceSubSequence);
        localDragDataObtain.setShadowBuilder(textThumbnailBuilder);
        if (this.mEditText.startDragAndDrop(clipDataNewUri, textThumbnailBuilder, localDragDataObtain, i4)) {
            VibratorHelper.INSTANCE.doOneShot(this.mEditText.getContext());
        } else {
            for (ImageSpan imageSpan2 : imageSpanArr3) {
                imageSpan2.setTranslucent(false);
            }
        }
        return runnableCall(callable);
    }

    private boolean runnableCall(Callable<Boolean> callable) throws Exception {
        Boolean boolCall;
        if (callable == null || (boolCall = callable.call()) == null) {
            return false;
        }
        return boolCall.booleanValue();
    }

    private NoteDragShadowBuilder getTextThumbnailBuilder(CharSequence charSequence) {
        View viewInflate;
        if (charSequence.length() <= 2000 && (this.isImageShan || this.isGRAFFITISpans)) {
            viewInflate = View.inflate(this.mEditText.getContext(), R.layout.drag_img_view, null);
        } else {
            viewInflate = View.inflate(this.mEditText.getContext(), R.layout.drag_text_view, null);
        }
        if (viewInflate == null) {
            throw new IllegalArgumentException("Unable to inflate text drag thumbnail");
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.text);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.img_add);
        if (textView != null) {
            if (this.isImageShan || this.isGRAFFITISpans || this.isTodoSpan) {
                textView.setText(charSequence);
            } else {
                CharSequence noBlankLine = getNoBlankLine(charSequence);
                if (noBlankLine.toString().length() != 0) {
                    charSequence = noBlankLine;
                }
                textView.setText(charSequence);
            }
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        viewInflate.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        viewInflate.invalidate();
        NoteDragShadowBuilder noteDragShadowBuilder = new NoteDragShadowBuilder();
        noteDragShadowBuilder.setView(viewInflate);
        noteDragShadowBuilder.setAdd(imageView);
        return noteDragShadowBuilder;
    }

    public static class ViewDragOutSideHelper {
        private boolean fromOut;
        private final View.OnDragListener onDragListener;

        static /* synthetic */ boolean lambda$new$0(ClipData.Item item, ClipData.Item item2) {
            return item == item2;
        }

        public ViewDragOutSideHelper(final Activity activity, View view, final IDataSync iDataSync, final DbRepository dbRepository) {
            this.onDragListener = CustomizeDropHelper.configureView(activity, view, new String[]{"text/plain", "image/*", "application/x-arc-uri-list"}, new DropHelper.Options.Builder().setHighlightColor(activity.getColor(R.color.transparent)).build());
            ViewCompat.setOnReceiveContentListener(view, new String[]{"text/plain", "image/*", "application/x-arc-uri-list"}, new OnReceiveContentListener() { // from class: com.zui.notes.main.utils.dragdrop.DragBlockHelper$ViewDragOutSideHelper$$ExternalSyntheticLambda2
                @Override // androidx.core.view.OnReceiveContentListener
                public final ContentInfoCompat onReceiveContent(View view2, ContentInfoCompat contentInfoCompat) {
                    return DragBlockHelper.ViewDragOutSideHelper.lambda$new$1(activity, iDataSync, dbRepository, view2, contentInfoCompat);
                }
            });
        }

        static /* synthetic */ ContentInfoCompat lambda$new$1(Activity activity, IDataSync iDataSync, DbRepository dbRepository, View view, ContentInfoCompat contentInfoCompat) {
            Logger.d("payload item count: " + contentInfoCompat.getClip().getItemCount());
            Logger.d("payload description: " + contentInfoCompat.getClip().getDescription());
            Logger.d("payload item 0 text: " + ((Object) contentInfoCompat.getClip().getItemAt(0).getText()));
            final ClipData.Item itemAt = contentInfoCompat.getClip().getItemAt(0);
            ContentInfoCompat contentInfoCompat2 = (ContentInfoCompat) contentInfoCompat.partition(new Predicate() { // from class: com.zui.notes.main.utils.dragdrop.DragBlockHelper$ViewDragOutSideHelper$$ExternalSyntheticLambda1
                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj) {
                    return DragBlockHelper.ViewDragOutSideHelper.lambda$new$0(itemAt, (ClipData.Item) obj);
                }
            }).second;
            if (contentInfoCompat.getClip().getDescription().hasMimeType("text/plain")) {
                DragDropUtils.handlePlainTextDrop(activity, itemAt, iDataSync, dbRepository);
            }
            return contentInfoCompat2;
        }

        private void onDragEvent(DragEvent dragEvent, View view) {
            if (dragEvent.getAction() == 1) {
                FloatingViewUtils.getInstance().setIsPerformLongClick(true);
                this.fromOut = DragBlockHelper.fromOutWithClipData() && DragBlockHelper.isDragEnd();
            }
            if (this.fromOut) {
                this.onDragListener.onDrag(view, dragEvent);
            }
            if (dragEvent.getAction() == 4) {
                FloatingViewUtils.getInstance().setIsPerformLongClick(false);
                this.fromOut = false;
            }
            if (this.fromOut && dragEvent.getAction() == 3 && Build.VERSION.SDK_INT >= 31) {
                view.performReceiveContent(new ContentInfo.Builder(dragEvent.getClipData(), 3).build());
            }
        }

        public void setListenerTextDragFromOut(final View view) {
            view.setOnDragListener(new View.OnDragListener() { // from class: com.zui.notes.main.utils.dragdrop.DragBlockHelper$ViewDragOutSideHelper$$ExternalSyntheticLambda0
                @Override // android.view.View.OnDragListener
                public final boolean onDrag(View view2, DragEvent dragEvent) {
                    return this.f$0.m348lambda$setListenerTextDragFromOut$2$comzuinotesmainutilsdragdropDragBlockHelper$ViewDragOutSideHelper(view, view2, dragEvent);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$setListenerTextDragFromOut$2$com-zui-notes-main-utils-dragdrop-DragBlockHelper$ViewDragOutSideHelper, reason: not valid java name */
        /* synthetic */ boolean m348lambda$setListenerTextDragFromOut$2$comzuinotesmainutilsdragdropDragBlockHelper$ViewDragOutSideHelper(View view, View view2, DragEvent dragEvent) {
            onDragEvent(dragEvent, view);
            return true;
        }
    }

    public static class ViewDragInSideHelper {
        private boolean fromOut = true;
        private View.OnDragListener onDragListener;

        public void initConfigureView(View view) {
            Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(view);
            if (activityFromView != null) {
                this.onDragListener = CustomizeDropHelper.configureView(activityFromView, view, new String[]{"text/plain", "image/*", "application/x-arc-uri-list"}, new DropHelper.Options.Builder().setHighlightColor(activityFromView.getColor(R.color.drag_color)).build());
            }
        }

        private void onDragEvent(DragEvent dragEvent, View view, Runnable runnable, MainViewModel mainViewModel) {
            View.OnDragListener onDragListener;
            if (dragEvent.getAction() == 1) {
                FloatingViewUtils.getInstance().setIsPerformLongClick(true);
                this.fromOut = DragBlockHelper.fromOutWithClipData() && DragBlockHelper.isDragEnd();
            }
            if (!this.fromOut && (onDragListener = this.onDragListener) != null) {
                onDragListener.onDrag(view, dragEvent);
            }
            if (!this.fromOut && dragEvent.getAction() == 5) {
                NoteTaskExecutor.INSTANCE.postDelayed(runnable, 450L);
            }
            boolean z = dragEvent.getAction() == 4 || dragEvent.getAction() == 6 || dragEvent.getAction() == 3;
            if (!this.fromOut && z) {
                NoteTaskExecutor.INSTANCE.removeCallbacks(runnable);
            }
            if (dragEvent.getAction() == 4) {
                FloatingViewUtils.getInstance().setIsPerformLongClick(false);
                this.fromOut = true;
            }
        }

        public void setListenerTextDragFromInSide(final View view, final Runnable runnable, final MainViewModel mainViewModel) {
            view.setOnDragListener(new View.OnDragListener() { // from class: com.zui.notes.main.utils.dragdrop.DragBlockHelper$ViewDragInSideHelper$$ExternalSyntheticLambda0
                @Override // android.view.View.OnDragListener
                public final boolean onDrag(View view2, DragEvent dragEvent) {
                    return this.f$0.m347lambda$setListenerTextDragFromInSide$0$comzuinotesmainutilsdragdropDragBlockHelper$ViewDragInSideHelper(view, runnable, mainViewModel, view2, dragEvent);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$setListenerTextDragFromInSide$0$com-zui-notes-main-utils-dragdrop-DragBlockHelper$ViewDragInSideHelper, reason: not valid java name */
        /* synthetic */ boolean m347lambda$setListenerTextDragFromInSide$0$comzuinotesmainutilsdragdropDragBlockHelper$ViewDragInSideHelper(View view, Runnable runnable, MainViewModel mainViewModel, View view2, DragEvent dragEvent) {
            onDragEvent(dragEvent, view, runnable, mainViewModel);
            return true;
        }
    }

    public void resetTextColor() {
        Editable editableText = this.mEditText.getEditableText();
        if (editableText != null) {
            editableText.removeSpan(this.mForegroundColorSpan);
        }
    }

    private CharSequence getNoBlankLine(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = charSequence.toString().split(Constants.NLINE_CHAR);
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            String str = strArrSplit[i];
            if (str.length() > 20) {
                str = str.substring(0, 20) + Constants.ELLIPSIS;
            }
            sb.append(str);
            if (i != strArrSplit.length - 1) {
                sb.append(Constants.NLINE_CHAR);
            }
        }
        return sb.toString();
    }

    public final boolean performTitleLongClick(Callable<Boolean> callable) throws Exception {
        longDragTime = System.currentTimeMillis();
        NoteTitleText noteTitleText = (NoteTitleText) this.mEditText;
        if (noteTitleText != null && noteTitleText.getNoteID() != null) {
            Editable text = noteTitleText.getText();
            int selectionStart = noteTitleText.getSelectionStart();
            int selectionEnd = noteTitleText.getSelectionEnd();
            CharSequence charSequenceSubSequence = text.subSequence(selectionStart, selectionEnd);
            if (charSequenceSubSequence.length() == 0) {
                return runnableCall(callable);
            }
            DragChangeFragmentState.restoreChangedFragment();
            ClipData clipDataNewPlainText = ClipData.newPlainText(null, charSequenceSubSequence);
            LocalDragData localDragDataObtain = LocalDragData.obtain();
            localDragDataObtain.setSelectionStart(selectionStart);
            localDragDataObtain.setSelectionEnd(selectionEnd);
            localDragDataObtain.setContentString(SpannableStringBuilder.valueOf(charSequenceSubSequence));
            localDragDataObtain.setOriginId(noteTitleText.getNoteID().longValue());
            localDragDataObtain.setFromTitle(true);
            NoteDragShadowBuilder textThumbnailBuilder = getTextThumbnailBuilder(charSequenceSubSequence);
            localDragDataObtain.setShadowBuilder(textThumbnailBuilder);
            noteTitleText.startDragAndDrop(clipDataNewPlainText, textThumbnailBuilder, localDragDataObtain, 257);
            VibratorHelper.INSTANCE.doOneShot(noteTitleText.getContext());
        }
        return runnableCall(callable);
    }

    public class NoteDragShadowBuilder extends View.DragShadowBuilder {
        private boolean isCopy;
        private ImageView mAdd;
        private Point mScaleFactor;
        private View mView;

        public NoteDragShadowBuilder() {
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point point, Point point2) {
            if (this.mView != null) {
                if (DragBlockHelper.this.isImageShan || DragBlockHelper.this.isGRAFFITISpans) {
                    point.set(this.mView.getWidth() / 2, this.mView.getHeight() / 2);
                } else {
                    point.set(this.mView.getWidth(), this.mView.getHeight());
                }
                this.mScaleFactor = point;
                point2.set(point.x / 2, point.y >> 3);
            }
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            Point point;
            if (this.mView == null || (point = this.mScaleFactor) == null) {
                return;
            }
            canvas.scale(point.x / this.mView.getWidth(), this.mScaleFactor.y / this.mView.getHeight());
            if (this.isCopy) {
                this.mAdd.setVisibility(0);
            } else {
                this.mAdd.setVisibility(8);
            }
            this.mView.draw(canvas);
        }

        public void setView(View view) {
            this.mView = view;
        }

        public void setAdd(ImageView imageView) {
            this.mAdd = imageView;
        }

        public void setCopy(boolean z) {
            this.isCopy = z;
        }
    }
}
