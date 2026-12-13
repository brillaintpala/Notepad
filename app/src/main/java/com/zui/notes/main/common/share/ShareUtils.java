package com.zui.notes.main.common.share;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Parcelable;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.KeyboardChangeListener;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.share.R;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ShareUtils {
    private static final String TAG = "ShareUtils";
    private static List<Intent> sTargetedShareIntents;

    public static byte[] compressImage(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i6 = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i7 = options.outWidth;
            int i8 = options.outHeight;
            int i9 = 100;
            if (i < 40000) {
                i2 = KeyboardChangeListener.MIN_KEYBOARD_HEIGHT;
                i3 = 600;
                i4 = 50;
                i5 = 100;
            } else {
                i2 = 1080;
                i3 = 6000;
                i4 = 200;
                i5 = 500;
            }
            int iMax = Math.max(i7 / i2, i8 / i3);
            if (iMax != 0) {
                if (i7 / iMax < i4) {
                    iMax = i7 / i4;
                } else if (i8 / iMax < i5) {
                    iMax = i8 / i5;
                }
            }
            if (iMax >= 1) {
                i6 = iMax;
            }
            options.inSampleSize = i6;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            if (bitmapDecodeFile == null) {
                Logger.e("compressImage error bitmap is null.");
                return null;
            }
            Logger.i("bitmap w :: " + bitmapDecodeFile.getWidth() + ", h :: " + bitmapDecodeFile.getHeight());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            while (byteArrayOutputStream.toByteArray().length > i && i9 > 0) {
                byteArrayOutputStream.reset();
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, i9, byteArrayOutputStream);
                i9 = i9 > 10 ? i9 - 10 : i9 - 1;
            }
            bitmapDecodeFile.recycle();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Logger.i("compressImage size = " + byteArray.length + ", op :: " + i9 + ", maxSize :: " + i);
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e) {
            Logger.i("compressImage error");
            e.printStackTrace();
            return null;
        }
    }

    public static void shareText(Context context, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        try {
            context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.share_dialog_title)));
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
            Utils.showToast(context, context.getResources().getString(R.string.share_failed));
        }
    }

    public static void sendEmail(Activity activity) {
        try {
            if (sTargetedShareIntents.size() == 1) {
                activity.startActivity(sTargetedShareIntents.get(0));
            } else {
                Intent intentCreateChooser = Intent.createChooser(sTargetedShareIntents.remove(0), activity.getResources().getString(com.zui.notes.main.R.string.share_by_email_chooser));
                intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) sTargetedShareIntents.toArray(new Parcelable[0]));
                activity.startActivity(intentCreateChooser);
            }
        } catch (ActivityNotFoundException e) {
            Logger.e(e.getMessage());
        } catch (Exception unused) {
            Logger.e("########## share email failed ##########");
        }
    }

    public static boolean isNeedSendEmail(Activity activity, Note note) {
        if (note == null) {
            Logger.e("sendEmail error info is null.");
            return false;
        }
        if (activity == null) {
            Logger.e("sendEmail error activity is null.");
            return false;
        }
        ArrayList<String> arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        String data = note.getData();
        StringBuilder sb = new StringBuilder();
        try {
            JSONArray jSONArray = new JSONArray(data);
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i2 = jSONObject.getInt("type");
                    if (i2 == 1) {
                        arrayList.add(ImageUtils.getImageAbsolutePath(jSONObject.getString("name"), jSONObject.getString("folder")));
                    }
                    if (i2 == 3) {
                        arrayList2.add(ImageUtils.getImageAbsolutePath(jSONObject.getString("name"), jSONObject.getString("folder")));
                    }
                    if (i2 == 2 || i2 == 0) {
                        sb.append(jSONObject.getString("text"));
                    }
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                        if (jSONObject2.getInt("type") == 1) {
                            arrayList.add(ImageUtils.getImageAbsolutePath(jSONObject2.getString("name"), jSONObject2.getString("folder")));
                        }
                    }
                }
            }
        } catch (JSONException e) {
            Logger.e(e);
        }
        String title = note.getTitle();
        String str = (arrayList.size() > 0 || arrayList2.size() > 0) ? "android.intent.action.SEND_MULTIPLE" : "android.intent.action.SEND";
        String str2 = arrayList.size() > 0 ? "image/*" : "text/plain";
        String str3 = arrayList2.size() > 0 ? "audio/x-wav" : "text/plain";
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        if (arrayList.size() > 0) {
            for (String str4 : arrayList) {
                File file = new File(str4);
                if (file.exists() && file.isFile() && !file.isDirectory()) {
                    String str5 = ImageUtils.getCacheDirPath(activity) + "/" + file.getName();
                    if (FileHelper.copyFile(str4, str5)) {
                        File file2 = new File(str5);
                        if (file2.exists() && file2.isFile()) {
                            Uri curImageUri = Utils.getCurImageUri(str5);
                            if (curImageUri == null) {
                                Logger.e("sendEmail::fail to get image uri");
                            } else {
                                arrayList3.add(curImageUri);
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() > 0) {
            for (String str6 : arrayList2) {
                File file3 = new File(str6);
                if (file3.exists() && file3.isFile() && !file3.isDirectory()) {
                    String str7 = ImageUtils.getCacheDirPath(activity) + "/" + file3.getName();
                    if (FileHelper.copyFile(str6, str7)) {
                        File file4 = new File(str7);
                        if (file4.exists() && file4.isFile()) {
                            Uri curVoiceUri = Utils.getCurVoiceUri(str7);
                            if (curVoiceUri == null) {
                                Logger.e("sendEmail::fail to get voice uri");
                            } else {
                                arrayList3.add(curVoiceUri);
                            }
                        }
                    }
                }
            }
        }
        ArrayList<String> arrayList4 = new ArrayList<String>() { // from class: com.zui.notes.main.common.share.ShareUtils.1
            {
                add("com.tencent.qqmail.LaunchComposeMail");
                add("com.tencent.qqmail.launcher.third.LaunchComposeMail");
            }
        };
        PackageManager packageManager = activity.getPackageManager();
        if (packageManager == null) {
            Logger.e("sendEmail error packageManager is null.");
            return false;
        }
        Intent intent = new Intent(str);
        intent.setType(str3);
        intent.setType(str2);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            return false;
        }
        sTargetedShareIntents = new ArrayList();
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo.packageName.contains("mail") || activityInfo.packageName.equals("cn.cj.pe") || activityInfo.packageName.equals("com.asiainfo.android") || activityInfo.packageName.equals("com.google.android.gm") || activityInfo.packageName.equals("com.outlook.Z7") || activityInfo.packageName.equals("com.microsoft.office.outlook") || activityInfo.packageName.equals("com.google.android.apps.inbox")) {
                if (!activityInfo.packageName.equals("com.tencent.androidqqmail") || arrayList4.contains(activityInfo.name)) {
                    Intent intent2 = new Intent(str);
                    ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                    intent2.setType(str2);
                    intent2.putExtra("android.intent.extra.SUBJECT", title);
                    intent2.putExtra("android.intent.extra.TEXT", sb.toString());
                    if (arrayList3.size() > 0) {
                        intent2.addFlags(1);
                        intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
                    }
                    intent2.setComponent(componentName);
                    sTargetedShareIntents.add(intent2);
                }
            }
        }
        return sTargetedShareIntents.size() > 0;
    }
}
