package com.zui.notes.levoice;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.res.ResourcesCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zui.notes.levoice.spans.CenteredImageSpan;
import com.zui.notes.levoice.spans.NumberSpan;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.utils.AssetsUtils;
import com.zui.notes.utils.SystemProps;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AINotesTextHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ \u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u000e"}, d2 = {"Lcom/zui/notes/levoice/AINotesTextHelper;", "", "()V", "createAINotesText", "Landroid/text/SpannableStringBuilder;", "context", "Landroid/content/Context;", "data", "", "readTestInput", "Ljava/util/ArrayList;", "Lcom/zui/notes/levoice/AINotesData;", "Lkotlin/collections/ArrayList;", "StyleMarker", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AINotesTextHelper {
    public final SpannableStringBuilder createAINotesText(Context context, String data) {
        CenteredImageSpan numberSpan;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        ArrayList<AINotesData> aINotesData = AINotesHelper.readAINotesData(data);
        if (aINotesData != null) {
            int size = aINotesData.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                NumberSpan numberSpan2 = new NumberSpan(context);
                String rawText = aINotesData.get(i).getRawText();
                if (rawText != null) {
                    if (length == 0) {
                        if (aINotesData.get(i).getSpeaker() != null && !Intrinsics.areEqual(aINotesData.get(i).getSpeaker(), "")) {
                            spannableStringBuilder.append((CharSequence) ("￼" + rawText));
                            String speaker = aINotesData.get(i).getSpeaker();
                            Intrinsics.checkNotNull(speaker);
                            numberSpan = numberSpan2.getNumberSpan(speaker);
                            arrayList.add(new StyleMarker(length, spannableStringBuilder.length() - 1, false));
                            length++;
                        } else {
                            spannableStringBuilder.append((CharSequence) rawText);
                            arrayList.add(new StyleMarker(length, spannableStringBuilder.length() - 1, false));
                            numberSpan = null;
                        }
                    } else if (aINotesData.get(i).getSpeaker() != null && !Intrinsics.areEqual(aINotesData.get(i).getSpeaker(), "")) {
                        spannableStringBuilder.append((CharSequence) ("\n￼" + rawText));
                        String speaker2 = aINotesData.get(i).getSpeaker();
                        Intrinsics.checkNotNull(speaker2);
                        numberSpan = numberSpan2.getNumberSpan(speaker2);
                        arrayList.add(new StyleMarker(length, spannableStringBuilder.length() - 1, false));
                        length += 2;
                    } else {
                        spannableStringBuilder.append((CharSequence) ('\n' + rawText));
                        arrayList.add(new StyleMarker(length, spannableStringBuilder.length() - 1, false));
                        length++;
                        numberSpan = null;
                    }
                    if (aINotesData.get(i).getSpeaker() != null && !Intrinsics.areEqual(aINotesData.get(i).getSpeaker(), "")) {
                        spannableStringBuilder.setSpan(numberSpan, length - 1, length, 33);
                    }
                    length += rawText.length();
                }
                if (aINotesData.get(i).getTranslate() != null && !Intrinsics.areEqual(aINotesData.get(i).getTranslate(), "")) {
                    spannableStringBuilder.append((CharSequence) ('\n' + aINotesData.get(i).getTranslate()));
                    arrayList.add(new StyleMarker(length, spannableStringBuilder.length(), true));
                    String translate = aINotesData.get(i).getTranslate();
                    Intrinsics.checkNotNull(translate);
                    length = length + 1 + translate.length();
                }
                if (SystemProps.isPadProduct()) {
                    spannableStringBuilder.append((CharSequence) Constants.NLINE_CHAR);
                    length++;
                }
            }
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = arrayList.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj, "coloredTextPos[x]");
                StyleMarker styleMarker = (StyleMarker) obj;
                if (styleMarker.getTranslated()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ResourcesCompat.getColor(context.getResources(), R.color.ai_notes_text_color, null)), styleMarker.getStart(), styleMarker.getEnd(), 33);
                } else {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ResourcesCompat.getColor(context.getResources(), R.color.ai_notes_title_text_black_color, null)), styleMarker.getStart(), styleMarker.getEnd(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: compiled from: AINotesTextHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/zui/notes/levoice/AINotesTextHelper$StyleMarker;", "", "start", "", Constants.LOCATION_END, "translated", "", "(Lcom/zui/notes/levoice/AINotesTextHelper;IIZ)V", "getEnd", "()I", "setEnd", "(I)V", "getStart", "setStart", "getTranslated", "()Z", "setTranslated", "(Z)V", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class StyleMarker {
        private int end;
        private int start;
        private boolean translated;

        public StyleMarker(int i, int i2, boolean z) {
            this.start = i;
            this.end = i2;
            this.translated = z;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final boolean getTranslated() {
            return this.translated;
        }

        public final void setEnd(int i) {
            this.end = i;
        }

        public final void setStart(int i) {
            this.start = i;
        }

        public final void setTranslated(boolean z) {
            this.translated = z;
        }
    }

    private final ArrayList<AINotesData> readTestInput(Context context) throws IOException {
        Type type = new TypeToken<ArrayList<AINotesData>>() { // from class: com.zui.notes.levoice.AINotesTextHelper$readTestInput$listType$1
        }.getType();
        Object objFromJson = new Gson().fromJson(AssetsUtils.INSTANCE.loadJsonFromAsset(context, "json/mockAINotesData.json"), type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(jsonStr, listType)");
        return (ArrayList) objFromJson;
    }
}
