package com.zui.notes.main.converter;

import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.paragraph.Paragraph;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.IImage;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.NotRecognizedSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.voice.MediaManager;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.StringUtils;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ConvertSpan2Json {
    private static final String PERCENT = "%";
    private static final String TAG = "ConvertSpan2Json";
    private boolean containsImage;
    private boolean containsTodoSpan;
    private boolean containsTyYa;
    private boolean containsVoice;
    private final NotesEditText editor;
    private final EditText titleEditor;
    private final StringBuilder img_files = new StringBuilder();
    private final StringBuilder tu_ya_files = new StringBuilder();
    private final StringBuilder contentBuffer = new StringBuilder();
    private final JSONArray jsonArray = new JSONArray();
    private final StringBuilder voice_files = new StringBuilder();
    private boolean isNotTodoSpan = true;
    private String data = "";
    private int end = -1;
    private String first_img = "";
    private int start = -1;
    private String summary = "";
    private String title = "";

    public ConvertSpan2Json(NotesEditText notesEditText, EditText editText) {
        this.editor = notesEditText;
        this.titleEditor = editText;
    }

    public String convert(boolean z) {
        final Editable text = this.editor.getText();
        String strTrim = null;
        try {
            for (Paragraph paragraph : this.editor.getParagraphLayout().getParagraphs()) {
                ImageSpan[] imageSpanArr = (ImageSpan[]) text.getSpans(paragraph.start(), paragraph.end(), ImageSpan.class);
                VoiceSpan[] voiceSpanArr = (VoiceSpan[]) text.getSpans(paragraph.start(), paragraph.end(), VoiceSpan.class);
                TodoSpan[] todoSpanArr = (TodoSpan[]) text.getSpans(paragraph.start(), paragraph.end(), TodoSpan.class);
                IImage[] iImageArr = (EmptyGraffitiSpan[]) text.getSpans(paragraph.start(), paragraph.end(), EmptyGraffitiSpan.class);
                NotRecognizedSpan[] notRecognizedSpanArr = (NotRecognizedSpan[]) text.getSpans(paragraph.start(), paragraph.end(), NotRecognizedSpan.class);
                int i = 0;
                if (todoSpanArr.length > 0) {
                    if (paragraph.start() == paragraph.end()) {
                        TodoSpan todoSpan = todoSpanArr[0];
                        todoSpan.resetSpanRange(text, text.getSpanStart(todoSpan), text.getSpanEnd(todoSpan) - 1);
                        Logger.d("convert continue");
                    } else {
                        this.containsTodoSpan = true;
                        this.isNotTodoSpan = false;
                        this.start = paragraph.start();
                        this.end = paragraph.end();
                        saveTodoSpan(todoSpanArr[0], paragraph);
                    }
                } else if (imageSpanArr.length > 0) {
                    this.containsImage = true;
                    this.isNotTodoSpan = true;
                    Stream stream = Arrays.stream(imageSpanArr);
                    Objects.requireNonNull(text);
                    List list = (List) stream.sorted(Comparator.comparingInt(new ToIntFunction() { // from class: com.zui.notes.main.converter.ConvertSpan2Json$$ExternalSyntheticLambda0
                        @Override // java.util.function.ToIntFunction
                        public final int applyAsInt(Object obj) {
                            return text.getSpanStart((ImageSpan) obj);
                        }
                    })).collect(Collectors.toList());
                    int i2 = 0;
                    while (i2 < list.size()) {
                        saveImageSpan((ImageSpan) list.get(i2), this.jsonArray, i2 == list.size() - 1);
                        i2++;
                    }
                    if (text.charAt(paragraph.end() - 1) == '\n') {
                        if (this.start == -1) {
                            this.start = paragraph.end() - 1;
                        }
                        this.end = paragraph.end();
                    }
                } else if (voiceSpanArr.length > 0) {
                    this.containsVoice = true;
                    this.isNotTodoSpan = true;
                    strTrim = voiceSpanArr[0].getResult().trim();
                    saveVoiceSpan(voiceSpanArr[0]);
                } else if (notRecognizedSpanArr.length > 0) {
                    Logger.w("notRecognizedSpans");
                    this.isNotTodoSpan = true;
                    int length = notRecognizedSpanArr.length;
                    while (i < length) {
                        saveNotRecognizedSpan(notRecognizedSpanArr[i]);
                        i++;
                    }
                    if (text.charAt(paragraph.end() - 1) == '\n') {
                        if (this.start == -1) {
                            this.start = paragraph.end() - 1;
                        }
                        this.end = paragraph.end();
                    }
                } else if (iImageArr.length > 0) {
                    this.containsTyYa = true;
                    this.isNotTodoSpan = true;
                    int length2 = iImageArr.length;
                    while (i < length2) {
                        saveEmptyGraffitiSpan(iImageArr[i]);
                        i++;
                    }
                    if (text.charAt(paragraph.end() - 1) == '\n') {
                        if (this.start == -1) {
                            this.start = paragraph.end() - 1;
                        }
                        this.end = paragraph.end();
                    }
                } else if (todoSpanArr.length == 0) {
                    this.containsTodoSpan = true;
                    this.isNotTodoSpan = false;
                    this.start = paragraph.start();
                    this.end = paragraph.end();
                    savePlainText();
                } else {
                    this.isNotTodoSpan = true;
                    if (this.start == -1) {
                        this.start = paragraph.start();
                    }
                    this.end = paragraph.end();
                }
            }
            if (this.isNotTodoSpan) {
                savePlainText();
            }
            this.data = this.jsonArray.toString();
        } catch (Exception e) {
            Logger.e("convert() error :: " + e.getMessage());
        }
        assignNoteTitle(z, strTrim);
        return this.data;
    }

    public void updateNoteInfo(Note note) {
        updateNoteInfo(note, true);
    }

    public void updateNoteInfo(Note note, boolean z) {
        if (note.isAiNoteType()) {
            return;
        }
        if (z) {
            note.setModifiedTime(System.currentTimeMillis());
        }
        if (containsVoice() || (containsVoice() && containsImage())) {
            if (this.editor.getContext().toString().equals("")) {
                note.setTitle(this.titleEditor.getContext().getString(R.string.voice_title));
            } else {
                note.setTitle(this.titleEditor.getText().toString());
            }
        } else {
            note.setTitle(this.title);
        }
        note.setSummary(this.summary.trim());
        note.setPlain(PERCENT + this.titleEditor.getText().toString() + PERCENT + this.editor.getText().toString() + PERCENT + this.editor.getExportString() + PERCENT);
        note.setData(this.data);
        note.setFirstImg(this.first_img);
        note.setImgFiles(this.img_files.toString());
        note.setInkFiles(this.tu_ya_files.toString());
        note.setVoiceFiles(this.voice_files.toString());
        note.setAlertedTime(0L);
    }

    private void assignNoteTitle(boolean z, String str) {
        this.title = this.titleEditor.getText().toString().replaceAll("￼", "");
        if (z) {
            String strTrim = this.contentBuffer.toString().trim();
            if (StringUtils.isNullOrEmpty(this.title)) {
                if (this.containsVoice && str != null && strTrim.length() == str.length() && strTrim.equals(str)) {
                    this.title = this.editor.getContext().getString(R.string.voice_title);
                } else if (this.containsTyYa && StringUtils.isNullOrEmpty(strTrim)) {
                    this.title = this.editor.getContext().getString(R.string.tu_ya_title);
                } else if (StringUtils.isNullOrEmpty(strTrim) && this.containsImage) {
                    this.title = this.editor.getContext().getString(R.string.no_title);
                } else if (StringUtils.isNullOrEmpty(strTrim) && this.containsTodoSpan) {
                    this.title = this.editor.getContext().getString(R.string.no_title);
                } else if (!StringUtils.isNullOrEmpty(strTrim)) {
                    this.title = getContentTitle(strTrim);
                    Logger.d("generate title by default");
                }
            }
        }
        if (TextUtils.equals(this.titleEditor.getText(), this.title)) {
            return;
        }
        this.titleEditor.setText(this.title);
        this.title = this.titleEditor.getText().toString();
    }

    public String getTitle() {
        return this.title;
    }

    public String getData() {
        return this.data;
    }

    public boolean containsImage() {
        return this.containsImage;
    }

    public boolean containsTodoSpan() {
        return this.containsTodoSpan;
    }

    public boolean containsVoice() {
        return this.containsVoice;
    }

    private void savePlainText() {
        Editable text = this.editor.getText();
        int i = this.end;
        int i2 = this.start;
        if (i <= i2 || i2 == -1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            CharSequence charSequenceSubSequence = text.subSequence(this.start, this.end);
            jSONObject.put("text", charSequenceSubSequence);
            this.contentBuffer.append(charSequenceSubSequence);
            this.jsonArray.put(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.start = -1;
        this.end = -1;
    }

    private void saveImageSpan(IImage iImage, JSONArray jSONArray, boolean z) {
        if (iImage != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                String fileName = iImage.getFileName();
                String folder = iImage.getFolder();
                if (TextUtils.isEmpty(fileName) || TextUtils.isEmpty(folder)) {
                    throw new IllegalStateException("image name or folder can't be null. name " + fileName + ", folder " + folder);
                }
                this.img_files.append(iImage.getFileName()).append(",");
                jSONObject.put("type", 1);
                jSONObject.put("name", fileName);
                jSONObject.put("folder", folder);
                jSONObject.put("sizeType", iImage.getSizeType());
                jSONObject.put("width", iImage.getIntrinsicWidth());
                jSONObject.put("height", iImage.getIntrinsicHeight());
                jSONObject.put("scale", iImage.isScaling());
                jSONObject.put("location", z ? Constants.LOCATION_END : Constants.LOCATION_NOT_END);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private void saveEmptyGraffitiSpan(IImage iImage) {
        if (iImage != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                String fileName = iImage.getFileName();
                String folder = iImage.getFolder();
                if (TextUtils.isEmpty(fileName) || TextUtils.isEmpty(folder)) {
                    throw new IllegalStateException("image name or folder can't be null. name " + fileName + ", folder " + folder);
                }
                this.tu_ya_files.append(iImage.getFileName()).append(",");
                jSONObject.put("type", 4);
                jSONObject.put("name", fileName);
                jSONObject.put("folder", folder);
                jSONObject.put("width", iImage.getIntrinsicWidth());
                jSONObject.put("height", iImage.getIntrinsicHeight());
                jSONObject.put(ConvertContract.GRAFFITI.TOP_LINE, ((EmptyGraffitiSpan) iImage).getIsTopLineDisplay());
                jSONObject.put(ConvertContract.GRAFFITI.BOTTOM_LINE, ((EmptyGraffitiSpan) iImage).getIsBottomLineDisplay());
                jSONObject.put(ConvertContract.GRAFFITI.TOP_OFFSET_Y, ((EmptyGraffitiSpan) iImage).getMaxScaleGraffitiTopLineOffsetY());
                jSONObject.put(ConvertContract.GRAFFITI.BOTTOM_OFFSET_Y, ((EmptyGraffitiSpan) iImage).getMaxScaleBottomIncreaseOffsetY());
                jSONObject.put(ConvertContract.GRAFFITI.CONTENT_HEIGHT, ((EmptyGraffitiSpan) iImage).getGraffitiContentHeight());
                jSONObject.put(ConvertContract.GRAFFITI.SPAN_HEIGHT_TYPE, ((EmptyGraffitiSpan) iImage).getGraffitiSpanHeightType());
                jSONObject.put(ConvertContract.GRAFFITI.MEMO_DATA_GRAFFITI, ((EmptyGraffitiSpan) iImage).isMemoDataGraffiti());
                this.jsonArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private void saveNotRecognizedSpan(NotRecognizedSpan notRecognizedSpan) {
        if (notRecognizedSpan == null || notRecognizedSpan.getJsonObject() == null) {
            return;
        }
        this.jsonArray.put(notRecognizedSpan.getJsonObject());
    }

    private void saveVoiceSpan(VoiceSpan voiceSpan) throws Throwable {
        Logger.d("voiceNote---saveVoiceSpan....");
        if (voiceSpan != null) {
            try {
                this.voice_files.append(voiceSpan.getFileName()).append(",");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 3);
                String fileName = voiceSpan.getFileName();
                String folder = voiceSpan.getFolder();
                if (TextUtils.isEmpty(fileName) || TextUtils.isEmpty(folder)) {
                    throw new IllegalStateException("voice name or folder can't be null. name " + fileName + ", folder " + folder);
                }
                jSONObject.put("name", voiceSpan.getFileName());
                jSONObject.put("folder", voiceSpan.getFolder());
                int timeLength = voiceSpan.getTimeLength();
                if (timeLength == 0) {
                    timeLength = MediaManager.INSTANCE.getDurationFromSource(folder, fileName);
                }
                Logger.d("voiceNote---timeLength::: " + timeLength);
                jSONObject.put("length", timeLength);
                jSONObject.put("result", voiceSpan.getResult());
                this.jsonArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private void saveTodoSpan(TodoSpan todoSpan, Paragraph paragraph) {
        Editable text = this.editor.getText();
        if (todoSpan != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 2);
                jSONObject.put("check", todoSpan.isChecked());
                jSONObject.put("text", text.subSequence(paragraph.start(), paragraph.end()));
                this.jsonArray.put(jSONObject);
                this.contentBuffer.append(text.subSequence(this.start, this.end));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private String getContentTitle(String str) {
        int iIndexOf = str.indexOf(Constants.NLINE_CHAR);
        if (iIndexOf == -1 || iIndexOf > 20) {
            iIndexOf = 20;
        }
        return str.length() >= iIndexOf ? str.substring(0, iIndexOf).trim() : str;
    }
}
