package com.zui.notes.main.converter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.levoice.AINotesData;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.NotRecognizedSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.spans.helper.ImageSpanLoader;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.ResUtils;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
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
public class ConvertJson2Span {
    private final SpannableStringBuilder builder;
    private final int cursorWidth;
    private final int divisionHeight;
    private final String json;
    private final int mViewWidth;
    private final int mWidth;

    public ConvertJson2Span(String str, int i, int i2) {
        this.builder = new SpannableStringBuilder();
        this.cursorWidth = ResUtils.getDimensionPixelSize(R.dimen.dp_2);
        this.divisionHeight = ResUtils.getDimensionPixelSize(R.dimen.dp_19);
        this.json = str;
        this.mWidth = i;
        this.mViewWidth = i2;
    }

    public ConvertJson2Span(String str) {
        this(str, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0179 A[SYNTHETIC] */
    public Spannable convert() {
        boolean z;
        List list;
        int i;
        ImageSpan imageSpan;
        ImageSpan imageSpan2;
        if (TextUtils.isEmpty(this.json)) {
            return this.builder;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.json);
            z = false;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    Object obj = jSONArray.get(i2);
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i3 = jSONObject.getInt("type");
                        if (i3 == 0) {
                            this.builder.append((CharSequence) jSONObject.getString("text"));
                        } else if (i3 == 1) {
                            this.builder.append((CharSequence) parseImage(jSONObject));
                            if (!jSONObject.has("location")) {
                                try {
                                    this.builder.append((CharSequence) Constants.NLINE_CHAR);
                                    z = true;
                                } catch (Exception e) {
                                    e = e;
                                    z = true;
                                    Logger.e("convert() error :: " + e.getMessage());
                                    if (z) {
                                        SpannableStringBuilder spannableStringBuilder = this.builder;
                                        Stream stream = Arrays.stream((ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length() - 1, ImageSpan.class));
                                        final SpannableStringBuilder spannableStringBuilder2 = this.builder;
                                        Objects.requireNonNull(spannableStringBuilder2);
                                        list = (List) stream.sorted(Comparator.comparingInt(new ToIntFunction() { // from class: com.zui.notes.main.converter.ConvertJson2Span$$ExternalSyntheticLambda0
                                            @Override // java.util.function.ToIntFunction
                                            public final int applyAsInt(Object obj2) {
                                                return spannableStringBuilder2.getSpanStart((ImageSpan) obj2);
                                            }
                                        })).collect(Collectors.toList());
                                        for (i = 1; i < list.size(); i++) {
                                            imageSpan = (ImageSpan) list.get(i);
                                            imageSpan2 = (ImageSpan) list.get(i - 1);
                                            if (this.builder.getSpanStart(imageSpan) - this.builder.getSpanStart(imageSpan2) == 2) {
                                                imageSpan.initShowSize();
                                                imageSpan2.initShowSize();
                                                if (imageSpan2.getShowHeight() >= imageSpan.getShowHeight()) {
                                                    imageSpan.setRequirement(true);
                                                }
                                            }
                                        }
                                    }
                                    return this.builder;
                                }
                            } else if (Constants.LOCATION_END.equals(jSONObject.getString("location"))) {
                                this.builder.append((CharSequence) Constants.NLINE_CHAR);
                            }
                        } else if (i3 == 2) {
                            this.builder.append((CharSequence) parseTodo(jSONObject));
                        } else if (i3 == 3) {
                            this.builder.append((CharSequence) parseVoice(jSONObject));
                        } else if (i3 == 4) {
                            this.builder.append((CharSequence) parseGRAFFITI(jSONObject));
                            this.builder.append((CharSequence) Constants.NLINE_CHAR);
                        } else {
                            if (this.builder.length() > 0) {
                                SpannableStringBuilder spannableStringBuilder3 = this.builder;
                                if (spannableStringBuilder3.charAt(spannableStringBuilder3.length() - 1) != '\n') {
                                    this.builder.append((CharSequence) Constants.NLINE_CHAR);
                                }
                            }
                            this.builder.append((CharSequence) parseNotRecognizedType(jSONObject));
                            this.builder.append((CharSequence) Constants.NLINE_CHAR);
                        }
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj;
                        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i4);
                            if (jSONObject2.getInt("type") == 1) {
                                this.builder.append((CharSequence) parseImage(jSONObject2));
                            }
                        }
                        this.builder.append((CharSequence) Constants.NLINE_CHAR);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
        if (z) {
            SpannableStringBuilder spannableStringBuilder4 = this.builder;
            Stream stream2 = Arrays.stream((ImageSpan[]) spannableStringBuilder4.getSpans(0, spannableStringBuilder4.length() - 1, ImageSpan.class));
            final SpannableStringBuilder spannableStringBuilder5 = this.builder;
            Objects.requireNonNull(spannableStringBuilder5);
            list = (List) stream2.sorted(Comparator.comparingInt(new ToIntFunction() { // from class: com.zui.notes.main.converter.ConvertJson2Span$$ExternalSyntheticLambda0
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj2) {
                    return spannableStringBuilder5.getSpanStart((ImageSpan) obj2);
                }
            })).collect(Collectors.toList());
            while (i < list.size()) {
                imageSpan = (ImageSpan) list.get(i);
                imageSpan2 = (ImageSpan) list.get(i - 1);
                if (this.builder.getSpanStart(imageSpan) - this.builder.getSpanStart(imageSpan2) == 2) {
                    imageSpan.initShowSize();
                    imageSpan2.initShowSize();
                    if (imageSpan2.getShowHeight() >= imageSpan.getShowHeight()) {
                        imageSpan.setRequirement(true);
                    }
                }
            }
        }
        return this.builder;
    }

    private Spannable parseImage(JSONObject jSONObject) throws Throwable {
        FileInputStream fileInputStream;
        Bitmap bitmapZoomImageByWidth;
        boolean z;
        SpannableString spannableString = new SpannableString("");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString("folder");
                int i = !jSONObject.isNull("sizeType") ? jSONObject.getInt("sizeType") : 1;
                int i2 = jSONObject.getInt("width");
                int i3 = jSONObject.getInt("height");
                boolean z2 = jSONObject.has("scale") ? jSONObject.getBoolean("scale") : false;
                if (i2 == 0 || i3 == 0) {
                    try {
                        i2 = this.mWidth;
                        i3 = i2 * 3;
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream2);
                        return spannableString;
                    } catch (JSONException e2) {
                        e = e2;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream2);
                        return spannableString;
                    }
                }
                int i4 = i3;
                String imageAbsolutePath = DataUtil.INSTANCE.getImageAbsolutePath(Utils.getContext(), string, string2);
                int imageSpanWidth = ImageUtils.getImageSpanWidth(i, i2);
                if (FileHelper.fileIsExist(imageAbsolutePath)) {
                    fileInputStream = new FileInputStream(imageAbsolutePath);
                    try {
                        try {
                            bitmapZoomImageByWidth = ImageSpanLoader.getInstance().getImage(string, string2, imageSpanWidth, i4, false);
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            IOUtils.closeQuietly(fileInputStream2);
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream2);
                        return spannableString;
                    } catch (JSONException e4) {
                        e = e4;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream2);
                        return spannableString;
                    }
                } else {
                    fileInputStream = null;
                    bitmapZoomImageByWidth = ImageResizer.zoomImageByWidth(BitmapFactory.decodeResource(Utils.getContext().getResources(), R.drawable.ic_image), imageSpanWidth, 0);
                    z = false;
                }
                if (ImageUtils.checkBitmap(bitmapZoomImageByWidth)) {
                    ImageSpan imageSpan = new ImageSpan(bitmapZoomImageByWidth);
                    imageSpan.setPath(string2, string);
                    imageSpan.setScale(z2);
                    imageSpan.setFileExist(z);
                    imageSpan.setSizeType(i);
                    SpannableString spannableString2 = new SpannableString("￼");
                    try {
                        spannableString2.setSpan(imageSpan, 0, 1, 33);
                        spannableString = spannableString2;
                    } catch (IOException | JSONException e5) {
                        e = e5;
                        spannableString = spannableString2;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream2);
                    }
                }
                IOUtils.closeQuietly(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            e = e6;
            e.printStackTrace();
            IOUtils.closeQuietly(fileInputStream2);
            return spannableString;
        } catch (JSONException e7) {
            e = e7;
            e.printStackTrace();
            IOUtils.closeQuietly(fileInputStream2);
            return spannableString;
        } catch (Throwable th3) {
            th = th3;
        }
        return spannableString;
    }

    private void checkJsonObject(int i, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || i != 4) {
            return;
        }
        if (jSONObject.isNull(ConvertContract.GRAFFITI.TOP_OFFSET_Y)) {
            jSONObject.put(ConvertContract.GRAFFITI.TOP_OFFSET_Y, 0);
        }
        if (jSONObject.isNull(ConvertContract.GRAFFITI.BOTTOM_OFFSET_Y)) {
            jSONObject.put(ConvertContract.GRAFFITI.BOTTOM_OFFSET_Y, 0);
        }
        if (jSONObject.isNull(ConvertContract.GRAFFITI.CONTENT_HEIGHT)) {
            jSONObject.put(ConvertContract.GRAFFITI.CONTENT_HEIGHT, 0);
        }
        if (jSONObject.isNull(ConvertContract.GRAFFITI.SPAN_HEIGHT_TYPE)) {
            jSONObject.put(ConvertContract.GRAFFITI.SPAN_HEIGHT_TYPE, 1);
        }
        if (jSONObject.isNull(ConvertContract.GRAFFITI.MEMO_DATA_GRAFFITI)) {
            jSONObject.put(ConvertContract.GRAFFITI.MEMO_DATA_GRAFFITI, 2);
        }
    }

    private Spannable parseGRAFFITI(JSONObject jSONObject) throws Throwable {
        int i;
        char c;
        int i2;
        Bitmap bitmapCreateDefaultBitmap;
        FileInputStream fileInputStream;
        int i3;
        SpannableString spannableString = new SpannableString("");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    checkJsonObject(4, jSONObject);
                    String string = jSONObject.getString("name");
                    String string2 = jSONObject.getString("folder");
                    int i4 = jSONObject.getInt("width");
                    int i5 = jSONObject.getInt("height");
                    int i6 = jSONObject.getInt(ConvertContract.GRAFFITI.TOP_LINE);
                    int i7 = jSONObject.getInt(ConvertContract.GRAFFITI.BOTTOM_LINE);
                    Logger.d("Triggers a screen width changewidth: " + i4 + "mViewWidth" + this.mViewWidth);
                    int i8 = (Math.abs(i4 - this.mViewWidth) <= 100 || (i3 = this.mViewWidth) == 0) ? i4 : i3;
                    boolean zIsModeNight = ModeNightUtils.isModeNight();
                    Logger.d("modeNight: " + zIsModeNight + " ,name: " + string);
                    String str = zIsModeNight ? string + Constants.CANVAS_NIGHT_NAME : string;
                    Logger.d("name 1: " + str);
                    String strCreateIINKImgName = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getGraffitiAbsolutePath(str, string2));
                    boolean zFileIsExist = FileHelper.fileIsExist(strCreateIINKImgName);
                    if (zFileIsExist) {
                        FileInputStream fileInputStream3 = new FileInputStream(strCreateIINKImgName);
                        try {
                            fileInputStream = fileInputStream3;
                            int i9 = i8;
                            try {
                                bitmapCreateDefaultBitmap = ImageSpanLoader.getInstance().getImage(str, string2, i8 - (this.cursorWidth * 2), i5 - (this.divisionHeight * 2), true);
                                i2 = i9;
                                fileInputStream2 = fileInputStream;
                            } catch (IOException e) {
                                e = e;
                                fileInputStream2 = fileInputStream;
                                e.printStackTrace();
                                IOUtils.closeQuietly(fileInputStream2);
                                return spannableString;
                            } catch (JSONException e2) {
                                e = e2;
                                fileInputStream2 = fileInputStream;
                                e.printStackTrace();
                                IOUtils.closeQuietly(fileInputStream2);
                                return spannableString;
                            } catch (Throwable th) {
                                th = th;
                                i = 1;
                                fileInputStream2 = fileInputStream;
                                c = 0;
                                Closeable[] closeableArr = new Closeable[i];
                                closeableArr[c] = fileInputStream2;
                                IOUtils.closeQuietly(closeableArr);
                                throw th;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            fileInputStream = fileInputStream3;
                            fileInputStream2 = fileInputStream;
                            e.printStackTrace();
                            IOUtils.closeQuietly(fileInputStream2);
                            return spannableString;
                        } catch (JSONException e4) {
                            e = e4;
                            fileInputStream = fileInputStream3;
                            fileInputStream2 = fileInputStream;
                            e.printStackTrace();
                            IOUtils.closeQuietly(fileInputStream2);
                            return spannableString;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                        }
                    } else {
                        i2 = i8;
                        bitmapCreateDefaultBitmap = ImageSpanLoader.createDefaultBitmap(i2 - (this.cursorWidth * 2), i5 - (this.divisionHeight * 2));
                        ImageSpanLoader.getInstance().cache(str, string2, bitmapCreateDefaultBitmap, true);
                    }
                    float f = (float) jSONObject.getDouble(ConvertContract.GRAFFITI.TOP_OFFSET_Y);
                    float f2 = (float) jSONObject.getDouble(ConvertContract.GRAFFITI.BOTTOM_OFFSET_Y);
                    float f3 = (float) jSONObject.getDouble(ConvertContract.GRAFFITI.CONTENT_HEIGHT);
                    int i10 = jSONObject.getInt(ConvertContract.GRAFFITI.SPAN_HEIGHT_TYPE);
                    int i11 = jSONObject.getInt(ConvertContract.GRAFFITI.MEMO_DATA_GRAFFITI);
                    if (ImageUtils.checkBitmap(bitmapCreateDefaultBitmap)) {
                        EmptyGraffitiSpan emptyGraffitiSpan = new EmptyGraffitiSpan(bitmapCreateDefaultBitmap, i2, i5);
                        Logger.d("graffitiName: " + string);
                        emptyGraffitiSpan.setPath(string2, string);
                        emptyGraffitiSpan.setFileExist(zFileIsExist);
                        emptyGraffitiSpan.setIsTopLineDisplay(i6);
                        emptyGraffitiSpan.setIsBottomLineDisplay(i7);
                        emptyGraffitiSpan.setMaxScaleGraffitiTopLineOffsetY(f);
                        emptyGraffitiSpan.setMaxScaleBottomIncreaseOffsetY(f2);
                        emptyGraffitiSpan.setGraffitiContentHeight(f3);
                        emptyGraffitiSpan.setGraffitiSpanHeightType(i10);
                        emptyGraffitiSpan.setIsMemoDataGraffiti(i11);
                        emptyGraffitiSpan.updateHeightWhenSizeChange();
                        SpannableString spannableString2 = new SpannableString("￼");
                        try {
                            spannableString2.setSpan(emptyGraffitiSpan, 0, 1, 33);
                            spannableString = spannableString2;
                        } catch (IOException e5) {
                            e = e5;
                            spannableString = spannableString2;
                            e.printStackTrace();
                            IOUtils.closeQuietly(fileInputStream2);
                        } catch (JSONException e6) {
                            e = e6;
                            spannableString = spannableString2;
                            e.printStackTrace();
                            IOUtils.closeQuietly(fileInputStream2);
                        } catch (Throwable th3) {
                            th = th3;
                            i = 1;
                            c = 0;
                            Closeable[] closeableArr2 = new Closeable[i];
                            closeableArr2[c] = fileInputStream2;
                            IOUtils.closeQuietly(closeableArr2);
                            throw th;
                        }
                    }
                    IOUtils.closeQuietly(fileInputStream2);
                } catch (Throwable th4) {
                    th = th4;
                    i = 1;
                }
            } catch (Throwable th5) {
                th = th5;
                i = 1;
            }
        } catch (IOException e7) {
            e = e7;
        } catch (JSONException e8) {
            e = e8;
        }
        return spannableString;
    }

    private Spannable parseVoice(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("folder");
            int i = jSONObject.getInt("length");
            String string3 = jSONObject.getString("result");
            VoiceSpan voiceSpan = new VoiceSpan();
            voiceSpan.setFileName(string);
            voiceSpan.setFolder(string2);
            voiceSpan.setTimeLength(i);
            voiceSpan.setResult(string3);
            SpannableString spannableString = new SpannableString("￼\n");
            spannableString.setSpan(voiceSpan, 0, 1, 33);
            return spannableString;
        } catch (JSONException e) {
            Logger.e("exception: " + e.getMessage());
            return new SpannableString("");
        }
    }

    private Spannable parseTodo(JSONObject jSONObject) {
        try {
            boolean z = jSONObject.getBoolean("check");
            String string = jSONObject.getString("text");
            TodoSpan todoSpan = new TodoSpan(z);
            SpannableString spannableString = new SpannableString(string);
            todoSpan.set(spannableString, 0, string.length(), 33);
            return spannableString;
        } catch (JSONException e) {
            e.printStackTrace();
            return new SpannableString("");
        }
    }

    public Spannable convertAiNote() {
        if (TextUtils.isEmpty(this.json)) {
            return this.builder;
        }
        ArrayList<AINotesData> aINotesData = AINotesHelper.readAINotesData(this.json);
        if (aINotesData != null && !aINotesData.isEmpty()) {
            for (AINotesData aINotesData2 : aINotesData) {
                if (aINotesData2 != null) {
                    this.builder.append((CharSequence) aINotesData2.getRawText());
                    String translate = aINotesData2.getTranslate();
                    this.builder.append((CharSequence) Constants.NLINE_CHAR);
                    if (!TextUtils.isEmpty(translate)) {
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(ApplicationContext.context, R.color.edit_content_sub_text_color));
                        SpannableString spannableString = new SpannableString(translate);
                        spannableString.setSpan(foregroundColorSpan, 0, translate.length(), 17);
                        this.builder.append((CharSequence) spannableString);
                        this.builder.append((CharSequence) Constants.NLINE_CHAR);
                    }
                }
            }
        }
        return this.builder;
    }

    private Spannable parseNotRecognizedType(JSONObject jSONObject) {
        Logger.w(jSONObject.toString());
        NotRecognizedSpan notRecognizedSpan = new NotRecognizedSpan(jSONObject);
        SpannableString spannableString = new SpannableString("￼");
        spannableString.setSpan(notRecognizedSpan, 0, 1, 33);
        return spannableString;
    }
}
