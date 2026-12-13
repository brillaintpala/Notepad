package com.zui.notes.main.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.memo.MemoAppDataUtils;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.utils.Logger;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ShareView extends LinearLayout {
    private static final String IMAGE_LAYOUT_TAG = "image_layout_tag";
    private static final int IMAGE_MARGIN = 5;
    private final int bodyTextSize;
    private boolean isStart;
    private final Context mContext;
    private float mImageWidth;
    private final float mLineSpacingExtra;
    private final int mParagraphSpacingExtra;
    private String mTitle;
    private final int mTitleSpacingExtra;
    private int titleTextColor;
    private final int titleTextSize;

    public ShareView(Context context) {
        this(context, null);
    }

    public ShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShareView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ShareView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTitle = null;
        this.mImageWidth = 0.0f;
        this.isStart = true;
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShareView);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShareView_titleTextSize, 14);
        this.titleTextSize = i3;
        this.titleTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ShareView_titleTextColor, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShareView_bodyTextSize, 12);
        this.bodyTextSize = i4;
        this.mLineSpacingExtra = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ShareView_lineSpacingExtra, 0);
        this.mTitleSpacingExtra = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ShareView_titleSpacingExtra, 0);
        this.mParagraphSpacingExtra = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.ShareView_paragraphSpacingExtra, 0);
        typedArrayObtainStyledAttributes.recycle();
        Logger.d("shareView bodyTextSize " + i4 + ", titleTextSize " + i3);
    }

    public static String getImageRootPath(Context context) {
        return context.getApplicationContext().getFilesDir() + File.separator + MemoAppDataUtils.IMAGEPATH;
    }

    public static String getImageAbsolutePath(Context context, String str, String str2) {
        return getImageRootPath(context) + File.separator + str2 + File.separator + str;
    }

    public void setData(String str, String str2, int i) {
        removeAllViews();
        this.mTitle = str;
        this.mImageWidth = i;
        if (!TextUtils.isEmpty(str)) {
            layoutTitle();
        }
        layoutContent(str2);
        requestLayout();
    }

    private void layoutTitle() {
        TextView textViewBuildTitleTextView = buildTitleTextView();
        textViewBuildTitleTextView.setText(this.mTitle);
        addView(textViewBuildTitleTextView);
    }

    private void layoutContent(String str) {
        String graffitiAbsolutePath;
        try {
            JSONArray jSONArray = new JSONArray(str);
            int i = 0;
            int i2 = 0;
            while (i2 < jSONArray.length()) {
                Object obj = jSONArray.get(i2);
                boolean z = true;
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i3 = jSONObject.getInt("type");
                    if (i3 == 0) {
                        String string = jSONObject.getString("text");
                        while (string.endsWith(Constants.NLINE_CHAR)) {
                            string = string.substring(i, string.length() - 1);
                        }
                        if (i2 == jSONArray.length() - 1) {
                            z = i;
                        }
                        layoutTextView(string, z);
                    } else if (i3 == 1) {
                        layoutImage(getImageAbsolutePath(this.mContext, jSONObject.getString("name"), jSONObject.getString("folder")), jSONObject.getInt("sizeType"), this.isStart);
                        if (jSONObject.has("location")) {
                            this.isStart = Constants.LOCATION_END.equals(jSONObject.getString("location"));
                        }
                    } else if (i3 == 4) {
                        String string2 = jSONObject.getString("name");
                        String string3 = jSONObject.getString("folder");
                        Logger.d("loading name = " + string2 + " folder = " + string3);
                        if (!string2.endsWith(".jpg")) {
                            graffitiAbsolutePath = ImageUtils.getGraffitiAbsolutePath(string2.concat(Constants.CANVAS_NAME).concat(".png"), string3);
                            if (new File(graffitiAbsolutePath).exists()) {
                                Logger.d("loading infinite canvas path = " + graffitiAbsolutePath);
                            } else {
                                graffitiAbsolutePath = ImageUtils.getGraffitiAbsolutePath(string2.concat(".jpg"), string3);
                            }
                        } else {
                            graffitiAbsolutePath = ImageUtils.getGraffitiAbsolutePath(string2, string3);
                        }
                        layoutGraffiti(graffitiAbsolutePath, ImageSpan.ImageSpanSizeType.MAX.getNum());
                    } else if (i3 == 2) {
                        boolean z2 = jSONObject.getBoolean("check");
                        String string4 = jSONObject.getString("text");
                        if (string4.endsWith(Constants.NLINE_CHAR)) {
                            string4 = string4.substring(i, string4.length() - 1);
                        }
                        if (i2 == jSONArray.length() - 1) {
                            z = i;
                        }
                        layoutRadioLayout(string4, z2, z);
                    }
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    int i4 = i;
                    boolean z3 = true;
                    while (i4 < jSONArray2.length()) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i4);
                        if (jSONObject2.getInt("type") == z) {
                            layoutImage(getImageAbsolutePath(this.mContext, jSONObject2.getString("name"), jSONObject2.getString("folder")), jSONObject2.getInt("sizeType"), z3);
                        }
                        i4++;
                        z = true;
                        z3 = false;
                    }
                }
                i2++;
                i = 0;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private TextView buildBodyTextView(boolean z) {
        int i;
        ScaledTextView scaledTextView = new ScaledTextView(this.mContext);
        scaledTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        scaledTextView.setTextSize(1, this.bodyTextSize);
        if (z) {
            i = R.color.ev_edit_activity_check_text_color;
        } else {
            i = R.color.edit_content_text_color;
        }
        scaledTextView.setTextColor(ResourcesCompat.getColor(getResources(), i, null));
        scaledTextView.setLineSpacing(this.mLineSpacingExtra, 1.0f);
        scaledTextView.setPadding(0, 0, 0, (int) this.mLineSpacingExtra);
        return scaledTextView;
    }

    private TextView buildTitleTextView() {
        TextView textView = new TextView(this.mContext);
        textView.setTextSize(1, this.titleTextSize);
        textView.setTextColor(this.titleTextColor);
        textView.getPaint().setFakeBoldText(true);
        textView.setPadding(0, 0, 0, this.mTitleSpacingExtra);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return textView;
    }

    public void setTitleTextColor(int i) {
        this.titleTextColor = i;
    }

    private void layoutTextView(String str, boolean z) {
        TextView textViewBuildBodyTextView = buildBodyTextView(false);
        textViewBuildBodyTextView.setText(str);
        if (z) {
            textViewBuildBodyTextView.setPadding(0, 0, 0, this.mParagraphSpacingExtra);
        }
        addView(textViewBuildBodyTextView);
    }

    private void layoutImage(String str, int i, boolean z) {
        File file = new File(str);
        if (file.exists()) {
            LinearLayout linearLayout = null;
            if (!z && getChildCount() > 0) {
                View childAt = getChildAt(getChildCount() - 1);
                if (childAt instanceof LinearLayout) {
                    linearLayout = (LinearLayout) childAt;
                }
            }
            if (linearLayout == null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setPadding(0, 0, 0, this.mParagraphSpacingExtra);
                linearLayout2.setLayoutParams(layoutParams);
                linearLayout2.setOrientation(0);
                linearLayout = linearLayout2;
            }
            BitmapFactory.Options imageOptions = ImageUtils.getImageOptions(str, getContext());
            int i2 = imageOptions.outWidth;
            int i3 = imageOptions.outHeight;
            int imageSpanWidth = ImageUtils.getImageSpanWidth(i, i2);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (i3 * imageSpanWidth) / i2);
            layoutParams2.rightMargin = 5;
            Logger.d("imageWidth = " + imageSpanWidth + " isCreateLayout = " + z + " realWidth = " + i2);
            ResizableImageView resizableImageView = new ResizableImageView(this.mContext, imageSpanWidth);
            resizableImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            resizableImageView.setLayoutParams(layoutParams2);
            try {
                Glide.with(this.mContext).load(file).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).into(resizableImageView);
                linearLayout.addView(resizableImageView);
                if (z) {
                    addView(linearLayout);
                }
            } catch (Exception e) {
                Logger.e("glide load error = " + e.getMessage());
            }
        }
    }

    private void layoutGraffiti(String str, int i) {
        File file = new File(str);
        if (file.exists()) {
            Logger.i("mImageWidth: " + this.mImageWidth + "; sizeTYpe: " + i);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.rightMargin = 5;
            int iMin = (int) this.mImageWidth;
            int i2 = ImageUtils.getImageOptions(str, getContext()).outWidth;
            if (i2 > 0) {
                iMin = Math.min(iMin, i2);
            }
            Logger.d("imageWidth = " + iMin + " realWidth = " + i2);
            ResizableImageView resizableImageView = new ResizableImageView(this.mContext, iMin);
            resizableImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            resizableImageView.setLayoutParams(layoutParams);
            try {
                Glide.with(this.mContext).load(file).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).into(resizableImageView);
                addView(resizableImageView);
            } catch (Exception e) {
                Logger.e("glide load error = " + e.getMessage());
            }
        }
    }

    private void layoutRadioLayout(String str, boolean z, boolean z2) {
        Logger.d("padding:" + z2);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.mContext).inflate(R.layout.item_radio_layout, (ViewGroup) null);
        View viewFindViewById = linearLayout.findViewById(R.id.iv_radio_btn);
        if (viewFindViewById instanceof ImageView) {
            ImageView imageView = (ImageView) viewFindViewById;
            if (z) {
                imageView.setImageDrawable(AppCompatResources.getDrawable(this.mContext, R.drawable.checkbox_pressed));
            } else {
                imageView.setImageDrawable(AppCompatResources.getDrawable(this.mContext, R.drawable.checkbox_normal));
            }
            TextView textViewBuildBodyTextView = buildBodyTextView(z);
            textViewBuildBodyTextView.setText(str);
            View viewFindViewById2 = linearLayout.findViewById(R.id.radio_text_layout);
            if (viewFindViewById2 instanceof LinearLayout) {
                ((LinearLayout) viewFindViewById2).addView(textViewBuildBodyTextView);
                linearLayout.setPadding(0, 0, 0, this.mParagraphSpacingExtra);
                addView(linearLayout);
            }
        }
    }
}
