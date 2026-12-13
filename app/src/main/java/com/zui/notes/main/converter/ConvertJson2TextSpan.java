package com.zui.notes.main.converter;

import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConvertJson2TextSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\fH\u0002J\u0006\u0010&\u001a\u00020\u001eJ\u0006\u0010'\u001a\u00020\u001eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0004R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R%\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0019j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/zui/notes/main/converter/ConvertJson2TextSpan;", "", "json", "", "(Ljava/lang/String;)V", "builder", "Landroid/text/SpannableStringBuilder;", "firstLineText", "getFirstLineText", "()Ljava/lang/String;", "setFirstLineText", "haveThirdLine", "", "getHaveThirdLine", "()Z", "setHaveThirdLine", "(Z)V", "isAddEllipse", "isLineOverLimit", "secondLineText", "getSecondLineText", "setSecondLineText", "shortConvertLength", "", "todoSpanStatus", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getTodoSpanStatus", "()Ljava/util/ArrayList;", "parseTodo", "Landroid/text/Spannable;", "jsonObject", "Lorg/json/JSONObject;", "resetData", "", "setLineText", "text", "addEllipse", "shortConvert", "shortConvertAiNote", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConvertJson2TextSpan {
    private final SpannableStringBuilder builder;
    private String firstLineText;
    private boolean haveThirdLine;
    private boolean isAddEllipse;
    private boolean isLineOverLimit;
    private final String json;
    private String secondLineText;
    private final int shortConvertLength;
    private final ArrayList<Boolean> todoSpanStatus;

    public ConvertJson2TextSpan(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
        this.builder = new SpannableStringBuilder();
        this.shortConvertLength = 4;
        this.todoSpanStatus = new ArrayList<>();
    }

    public final ArrayList<Boolean> getTodoSpanStatus() {
        return this.todoSpanStatus;
    }

    public final String getFirstLineText() {
        return this.firstLineText;
    }

    public final void setFirstLineText(String str) {
        this.firstLineText = str;
    }

    public final String getSecondLineText() {
        return this.secondLineText;
    }

    public final void setSecondLineText(String str) {
        this.secondLineText = str;
    }

    public final boolean getHaveThirdLine() {
        return this.haveThirdLine;
    }

    public final void setHaveThirdLine(boolean z) {
        this.haveThirdLine = z;
    }

    public final Spannable shortConvert() {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Logger.w("convert json2span is expensive, run on worker thread is recommended!");
        }
        resetData();
        try {
            JSONArray jSONArray = new JSONArray(this.json);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    if (this.haveThirdLine) {
                        break;
                    }
                    int i2 = ((JSONObject) obj).getInt("type");
                    int i3 = 2;
                    if (i2 == 0) {
                        String string = ((JSONObject) obj).getString("text");
                        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(ConvertContract.PLAIN.TEXT)");
                        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{Constants.NLINE_CHAR}, false, 0, 6, (Object) null);
                        int size = listSplit$default.size();
                        for (int i4 = 0; i4 < size && i4 <= i3; i4++) {
                            if (!(((CharSequence) listSplit$default.get(i4)).length() > 0) || Intrinsics.areEqual(listSplit$default.get(i4), "￼")) {
                                i3++;
                            } else {
                                this.todoSpanStatus.add(null);
                                this.builder.append((CharSequence) listSplit$default.get(i4));
                                setLineText((String) listSplit$default.get(i4), false);
                            }
                        }
                        if (listSplit$default.size() > i3) {
                            this.isLineOverLimit = true;
                        }
                    } else if (i2 == 2) {
                        this.todoSpanStatus.add(Boolean.valueOf(((JSONObject) obj).getBoolean("check")));
                        String text = ((JSONObject) obj).getString("text");
                        this.builder.append((CharSequence) text);
                        Intrinsics.checkNotNullExpressionValue(text, "text");
                        setLineText(text, false);
                    }
                }
            }
            if (!this.isLineOverLimit) {
                Logger.d("jsonArray length: " + jSONArray.length());
                this.isLineOverLimit = jSONArray.length() > this.shortConvertLength;
            }
            if (this.isLineOverLimit && !this.isAddEllipse) {
                setLineText("", true);
            }
        } catch (Exception e) {
            Logger.e("convert() error :: " + e.getMessage());
        }
        return this.builder;
    }

    private final Spannable parseTodo(JSONObject jsonObject) {
        try {
            boolean z = jsonObject.getBoolean("check");
            String string = jsonObject.getString("text");
            TodoSpan todoSpan = new TodoSpan(z);
            SpannableString spannableString = new SpannableString(string);
            todoSpan.set(spannableString, 0, string.length(), 33);
            return spannableString;
        } catch (JSONException e) {
            Logger.e("JSONException:" + e);
            return new SpannableString("");
        }
    }

    private final void setLineText(String text, boolean addEllipse) {
        if (addEllipse) {
            String str = this.secondLineText;
            if (str == null || str.length() == 0) {
                this.secondLineText = "";
            }
            this.secondLineText += Constants.ELLIPSIS;
            this.isAddEllipse = true;
            this.haveThirdLine = true;
            return;
        }
        String str2 = this.firstLineText;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            if (!(str2.length() == 0)) {
                String str3 = this.secondLineText;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    if (!(str3.length() == 0)) {
                        this.secondLineText += Constants.ELLIPSIS;
                        this.isAddEllipse = true;
                        this.haveThirdLine = true;
                        return;
                    }
                }
                this.secondLineText = text;
                return;
            }
        }
        this.firstLineText = text;
    }

    public final Spannable shortConvertAiNote() {
        resetData();
        try {
            JSONArray jSONArray = new JSONArray(this.json);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    String rawText = ((JSONObject) obj).getString(ConvertContract.AINOTE.RAW_TEXT);
                    if (i > 1) {
                        Intrinsics.checkNotNullExpressionValue(rawText, "rawText");
                        if (!StringsKt.isBlank(rawText)) {
                            setLineText("", true);
                            break;
                        }
                    }
                    if (i <= 1) {
                        this.todoSpanStatus.add(null);
                        this.builder.append((CharSequence) rawText);
                        Intrinsics.checkNotNullExpressionValue(rawText, "rawText");
                        setLineText(rawText, false);
                    }
                }
            }
        } catch (JSONException e) {
            Logger.e("shortConvertAiNote exception: " + e.getMessage());
        }
        return this.builder;
    }

    private final void resetData() {
        this.firstLineText = null;
        this.secondLineText = null;
        this.haveThirdLine = false;
        this.isLineOverLimit = false;
        this.isAddEllipse = false;
        this.todoSpanStatus.clear();
    }
}
