package com.zui.notes.main.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.ted.sdk.libdotting.DotItem;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.utils.FilePath;
import com.zui.notes.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    private static final String APP_PACKAGE = "com.zui.notes";
    public static final String PACKAGE_ZUI_GALLERY = "com.zui.gallery";
    private static final String SHARED_PREFERENCES_NAME = "Notes_sp";
    public static final int SPLIT_SCREEN_ORDER_NULL = 0;
    public static final int SPLIT_SCREEN_ORDER_PRIMARY = 1;
    public static final int SPLIT_SCREEN_ORDER_SECONDARY = 2;
    private static final String SP_KEY_IMEI = "sp_key_imei";
    private static long lastClickTime = 0;
    public static String mobilePhoneRegexp = "(?:(\\(\\+?86\\))((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[03,6-8]{1})|(18[0-9]{1})|(19[0139]{1}))+\\d{8})|(?:86-?((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[03,6-8]{1})|(18[0-9]{1})|(19[0139]{1}))+\\d{8})|(?:((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[03,6-8]{1})|(18[0-9]{1})|(19[0139]{1}))+\\d{8})";
    private static Toast toast;
    private static final CharSequence NOTES_CLIP_DATA_LABEL = "notesClipData";
    public static String mobilePhoneSimpleRegexp = "^1([345789])\\d{9}$";
    public static String landlinePhoneRegexp = "(?:(\\(\\+?86\\))(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?)|(?:(86-?)?(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?)";
    public static String phoneNoPatternString = "(?:" + mobilePhoneSimpleRegexp + DotItem.SEPARATOR + landlinePhoneRegexp + ")";
    public static String uriPatternString = "((http|ftp|https):\\/\\/)?[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&amp;:/~\\+#]*[\\w\\-\\@?^=%&amp;/~\\+#])?";
    public static String phoneNumber = "";

    public static String getYearMonthDayHourMinute(long j) {
        return new SimpleDateFormat(getContext().getString(R.string.date_format_year_month_day_hour_min), Locale.getDefault()).format(new Date(j));
    }

    public static String getYearMonthDay(long j) {
        return new SimpleDateFormat(getContext().getString(R.string.date_format_year_month_day), Locale.getDefault()).format(new Date(j));
    }

    public static String getYearMonthDayHourMinuteIn12Hour(long j) {
        SimpleDateFormat simpleDateFormat;
        String timeAmPm = getTimeAmPm(MainApplication.getInstance(), j);
        try {
            if (isChinese()) {
                simpleDateFormat = new SimpleDateFormat(getContext().getString(R.string.date_format_year_month_day) + " " + timeAmPm + " h:mm", Locale.getDefault());
            } else {
                simpleDateFormat = new SimpleDateFormat("MMM d, yyyy,h:mm", Locale.getDefault());
            }
            if (isChinese()) {
                return simpleDateFormat.format(new Date(j));
            }
            return simpleDateFormat.format(new Date(j)) + " " + timeAmPm;
        } catch (Exception e) {
            Logger.e("normalize error , pattern :: " + ((String) null));
            e.printStackTrace();
            return " ";
        }
    }

    public static String getYear(long j) {
        return new SimpleDateFormat(getContext().getString(R.string.date_format_year), Locale.getDefault()).format(new Date(j));
    }

    public static String getMonthDay(long j) {
        return new SimpleDateFormat(getContext().getString(R.string.date_format_month_day), Locale.getDefault()).format(new Date(j));
    }

    public static String getListModifiedTime(long j) {
        String yearMonthDayHourMinuteIn12Hour;
        String year = getYear(System.currentTimeMillis());
        String monthDay = getMonthDay(System.currentTimeMillis());
        if (isSystem24Hour()) {
            yearMonthDayHourMinuteIn12Hour = getYearMonthDayHourMinute(j);
        } else {
            yearMonthDayHourMinuteIn12Hour = getYearMonthDayHourMinuteIn12Hour(j);
        }
        if (yearMonthDayHourMinuteIn12Hour.contains(year) && yearMonthDayHourMinuteIn12Hour.contains(monthDay)) {
            return yearMonthDayHourMinuteIn12Hour.replace(year, "").replace(monthDay, "").trim();
        }
        if (!yearMonthDayHourMinuteIn12Hour.contains(year)) {
            return getYearMonthDay(j);
        }
        String monthDay2 = getMonthDay(j);
        return (monthDay2 == null || monthDay2.isEmpty() || monthDay2.charAt(monthDay2.length() + (-1)) != ',') ? monthDay2 : monthDay2.substring(0, monthDay2.length() - 1);
    }

    public static boolean isBehindDayTime(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        int i2 = calendar.get(6);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i3 = calendar.get(1);
        int i4 = calendar.get(6);
        return !(i2 == i4 && i == i3) && i4 >= i2 && i3 >= i;
    }

    public static boolean isChinese() {
        String string = Resources.getSystem().getConfiguration().locale.toString();
        if (!TextUtils.isEmpty(string) && (string.contains("zh_CN") || string.contains("zh_TW") || string.contains("zh_HK") || string.contains("zh_MO"))) {
            return true;
        }
        Logger.d("isChinese language: " + string);
        return false;
    }

    public static boolean isSystem24Hour() {
        return DateFormat.is24HourFormat(MainApplication.getInstance());
    }

    public static String getTimeAmPm(Context context, long j) {
        if (DateFormat.is24HourFormat(context)) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (isChinese()) {
            return getChineseAmPm(context, calendar);
        }
        if (calendar.get(9) == 0) {
            return getContext().getString(R.string.day_morning);
        }
        return getContext().getString(R.string.day_afternoon);
    }

    private static String getChineseAmPm(Context context, Calendar calendar) {
        int i = calendar.get(11);
        if ((i >= 0 && i <= 5) || i == 24) {
            return context.getResources().getString(R.string.day_dawn);
        }
        if (i >= 6 && i <= 11) {
            return context.getResources().getString(R.string.day_morning);
        }
        if (i >= 12 && i <= 12) {
            return context.getResources().getString(R.string.day_midnoon);
        }
        if (i < 13 || i > 18) {
            return (i < 19 || i > 23) ? "" : context.getResources().getString(R.string.day_evening);
        }
        return context.getResources().getString(R.string.day_afternoon);
    }

    public static SharedPreferences getDefaultPreferences() {
        return PreferenceManager.getDefaultSharedPreferences(MainApplication.getInstance());
    }

    public static boolean save2SharedPreferences(String str, String str2) {
        SharedPreferences.Editor editorEdit = MainApplication.getInstance().getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editorEdit.putString(str, str2);
        return editorEdit.commit();
    }

    public static String getStringFromSharedPreferences(String str, String str2) {
        return MainApplication.getInstance().getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(str, str2);
    }

    public static boolean saveIntSharedPreferences(String str, int i) {
        SharedPreferences.Editor editorEdit = MainApplication.getInstance().getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editorEdit.putInt(str, i);
        return editorEdit.commit();
    }

    public static int getIntFromSharedPreferences(String str, int i) {
        return MainApplication.getInstance().getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getInt(str, i);
    }

    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Drawable bitmap2RadiusDrawable(ImageView imageView, Bitmap bitmap) {
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(imageView.getResources(), bitmap);
        roundedBitmapDrawableCreate.setCornerRadius(12.0f);
        return roundedBitmapDrawableCreate;
    }

    public static void showToast(Context context, String str) {
        Toast toast2 = toast;
        if (toast2 == null) {
            toast = Toast.makeText(context, str, 0);
        } else {
            toast2.setText(str);
        }
        toast.show();
    }

    public static void showNewToast(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    public static void showToast(Context context, int i) {
        Toast toast2 = toast;
        if (toast2 == null) {
            toast = Toast.makeText(context, i, 0);
        } else {
            toast2.setText(i);
        }
        toast.show();
    }

    public static boolean isPhoneNumber(String str) {
        return Pattern.compile(phoneNoPatternString).matcher(str).matches();
    }

    public static boolean isUri(String str) {
        return Pattern.compile(uriPatternString).matcher(str).matches();
    }

    public static boolean isEmail(String str) {
        try {
            return Pattern.compile("^(\\w)+(\\.\\w+)*@(\\w)+((\\.\\w+)+)$").matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isPackageInstalled(Context context, String str) {
        PackageInfo packageInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                packageInfo = packageManager.getPackageInfo(str, 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.e(str + " Name Not Found.");
        }
        return packageInfo != null;
    }

    public static PackageInfo getPkgInfo(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(str, 0);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e("getPkgInfo:" + e.getMessage());
            return null;
        }
    }

    public static String inputStream2Byte(InputStream inputStream) throws IOException {
        Logger.v("inputStream2Byte");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        byteArrayOutputStream.close();
        String string = byteArrayOutputStream.toString("GBK");
        if (!string.contains("�")) {
            return string;
        }
        Logger.v("inputStream2Byte ::: string is not GBK");
        return byteArrayOutputStream.toString("UTF-8");
    }

    public static String getImeiString() {
        String stringFromSharedPreferences = null;
        try {
            stringFromSharedPreferences = getStringFromSharedPreferences(SP_KEY_IMEI, "");
            if (TextUtils.isEmpty(stringFromSharedPreferences)) {
                stringFromSharedPreferences = ((TelephonyManager) MainApplication.getInstance().getSystemService("telecom")).getDeviceId();
                if (!TextUtils.isEmpty(stringFromSharedPreferences)) {
                    save2SharedPreferences(SP_KEY_IMEI, stringFromSharedPreferences);
                }
            }
        } catch (Exception e) {
            Logger.e("getImeiString error :: " + e.getMessage());
        }
        return stringFromSharedPreferences == null ? "" : stringFromSharedPreferences;
    }

    public static void copyString2Clipboard(Context context, String str) {
        if (context != null) {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(NOTES_CLIP_DATA_LABEL, str));
            }
            showToast(context, context.getResources().getString(R.string.copy2clipboard));
        }
    }

    public static Context getContext() {
        return MainApplication.getInstance().getApplicationContext();
    }

    public static boolean isMarshmallowOrLater() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static Uri getUriFromPath(String str) {
        return FileProvider.getUriForFile(getContext(), "com.zui.notes.fileprovider", new File(str));
    }

    public static Uri getCurImageUri(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return getUriFromPath(str);
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Uri uriWithAppendedId = null;
        Cursor cursorQuery = getContext().getContentResolver().query(uri, null, "_data", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return uriWithAppendedId;
    }

    public static Uri getCurVoiceUri(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return getUriFromPath(str);
        }
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Uri uriWithAppendedId = null;
        Cursor cursorQuery = getContext().getContentResolver().query(uri, null, "_data", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return uriWithAppendedId;
    }

    public static String getWeChatAppId() {
        ApplicationInfo applicationInfo;
        Context context = getContext();
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null) ? Constants.WEIXIN_APP_ID : applicationInfo.metaData.getString("WeChatAppId");
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e("getWeChatAppId error : " + e.getMessage());
            return Constants.WEIXIN_APP_ID;
        }
    }

    public static Context getDarkContext(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.uiMode &= -49;
        configuration.uiMode |= 32;
        return context.createConfigurationContext(configuration);
    }

    public static Bitmap getBitmapFromDrawable(Context context, int i) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if ((drawable instanceof VectorDrawable) || (drawable instanceof VectorDrawableCompat)) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        }
        throw new IllegalArgumentException("unsupported drawable type");
    }

    public static boolean deleteFile(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            return context.getContentResolver().delete(uri, null, null) == 1;
        }
        String path = FilePath.getPath(context, uri);
        if (path != null) {
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return file.delete();
            }
        }
        return false;
    }

    public static boolean isFullScreen(Activity activity) {
        Display defaultDisplay;
        try {
            int i = activity.getResources().getConfiguration().screenHeightDp;
            int i2 = activity.getResources().getConfiguration().screenWidthDp;
            int iDp2px = dp2px(activity, i);
            int iDp2px2 = dp2px(activity, i2);
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                if (displayMetrics.widthPixels - iDp2px2 == 0 && displayMetrics.heightPixels - iDp2px == dp2px(activity, 48.0f)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int getSplitScreenOrder(Activity activity) {
        String string = activity.getResources().getConfiguration().toString();
        Logger.d("getSplitScreenNumber:: " + string);
        if (string.contains("mWindowingMode=split-screen-primary")) {
            return 1;
        }
        return string.contains("mWindowingMode=split-screen-secondary") ? 2 : 0;
    }

    public static String replaceBlank(String str) {
        return str != null ? Pattern.compile("\t|\r|\n|\\s*").matcher(str).replaceAll("") : "";
    }

    public static boolean isBlankLine(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return Pattern.compile("\n\\s*\r").matcher(str).find();
    }

    public static boolean isNextLineChar(String str) {
        if (str == null) {
            return false;
        }
        return Pattern.compile("\r?\n|(?<!\n)\r").matcher(str).find();
    }

    public static boolean appRunForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            Logger.w("context is null return false");
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if ("com.zui.notes".equals(runningAppProcessInfo.processName) && runningAppProcessInfo.importance == 100) {
                Logger.i("appRunForeground return true");
                return true;
            }
        }
        return false;
    }

    public static boolean isIntentAvailable(Context context, Intent intent, List<String> list) {
        if (context == null || intent == null) {
            Logger.e("context and intent need not null!");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            Logger.e("getPackageManager is null.");
            return false;
        }
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() == 0) {
            Logger.d(intent.getAction() + " queryIntentActivities is null or empty.");
            return false;
        }
        if (list == null) {
            return true;
        }
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            if (list.contains(it.next().activityInfo.packageName)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isWritingEnable(Context context) {
        if (com.zui.notes.utils.DeviceUtils.isVoicing()) {
            Logger.d("isWritingEnable isVoicing return");
            return false;
        }
        if (!(Settings.Secure.getInt(context.getContentResolver(), "pen_set_freewrite_on", 0) == 1)) {
            Logger.d("isWritingEnable penSwitch return");
            return false;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (!TextUtils.isEmpty(string) ? string.contains(com.zui.notes.common.Constants.PEN_SERVICE_VIEW_EVENT_SERVICE) : false) {
            return true;
        }
        Logger.d("isWritingEnable isContains return");
        return false;
    }

    public static boolean isTouchPointInView(ImageView imageView, int i, int i2) {
        if (imageView == null) {
            return false;
        }
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i2 >= i4 && i2 <= imageView.getMeasuredHeight() + i4 && i >= i3 && i <= imageView.getMeasuredWidth() + i3;
    }

    public static boolean isRTL() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static void sharePictures(Context context, Uri uri) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uri);
        context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.share_dialog_title)));
    }

    public static void setPhoneNumber(String str) {
        phoneNumber = str;
    }

    public static String getPhoneNumber() {
        return phoneNumber;
    }

    public static boolean isAppInstalled(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        boolean z = true;
        if (packageManager != null) {
            try {
                packageManager.getPackageInfo(str, 1);
            } catch (Exception e) {
                Logger.e("App Not Installed: " + e.getMessage());
                return false;
            }
        } else {
            z = false;
        }
        return z;
    }
}
