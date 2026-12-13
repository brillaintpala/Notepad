package com.zui.notes.main.widget.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.imageloader.ImageLoader;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NotesListWidgetDeal {
    public static final String ADD_NOTES_ACTION = "com.zui.notes.main.widget.widget.ADD_NOTES_ACTION";
    public static final String CLEAR_CACHE_ACTION = "com.zui.notes.PACKAGE_DATA_CLEARED";
    public static final String CLICK_NOTES_ACTION = "com.zui.notes.main.widget.widget.CLICK_NOTES_ACTION";
    public static final String CLICK_NOTES_ITEM_ACTION = "com.zui.notes.main.widget.widget.CLICK_NOTES_ITEM_ACTION";
    public static final String FIRST_ADD_NOTES_ACTION = "com.zui.notes.main.widget.widget.FIRST_ADD_NOTES_ACTION";
    public static final String FIRST_CLICK_NOTES_ACTION = "com.zui.notes.main.widget.widget.FIRST_CLICK_NOTES_ACTION";
    public static final String FIRST_NOTES_ACTION = "com.zui.notes.main.widget.widget.FIRST_NOTES_ACTION";
    public static final String FLAG_FROM_WIDGET = "fromWidget";
    public static final String NOTES_APPWIDGET_DELETED = "android.appwidget.action.APPWIDGET_DELETED";
    public static final String NOTES_APPWIDGET_ENABLED = "android.appwidget.action.APPWIDGET_ENABLED";
    public static final String NOTES_CHANGED_ACTION = "com.zui.notes.main.widget.widget.NOTES_CHANGED_ACTION";
    public static final String NOTES_FIRST_WIDGET = "notesFirstWidget";
    public static final String NOTES_LIST_WIDGET = "notesListWidget";
    public static final String STATUS_UIMODE = "com.zui.launcher.WALLPAPER_TEXT_COLOR";
    public static final String TO_MAIN_FROM_WIDGET = "toMainFromWidget";

    public static void sendNotesChangedBroadcast(Context context) {
        if (context == null) {
            Logger.w("sendNotesChangedBroadcast：context is null");
            return;
        }
        if (ifWidgetExists(context, NotesListWidget.class)) {
            Intent intent = new Intent(NOTES_CHANGED_ACTION);
            intent.setComponent(new ComponentName(context, (Class<?>) NotesListWidget.class));
            context.sendBroadcast(intent);
        }
        if (ifWidgetExists(context, NotesFirstWidget.class)) {
            Intent intent2 = new Intent(NOTES_CHANGED_ACTION);
            intent2.setComponent(new ComponentName(context, (Class<?>) NotesFirstWidget.class));
            context.sendBroadcast(intent2);
        }
    }

    public static boolean ifWidgetExists(Context context, Class<?> cls) {
        AppWidgetManager appWidgetManager;
        if (context == null || (appWidgetManager = AppWidgetManager.getInstance(context)) == null) {
            return false;
        }
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, cls));
        Logger.i("cls = " + cls + ",  appWidgetIds.length = " + appWidgetIds.length);
        return appWidgetIds.length != 0;
    }

    public static boolean isHasVoice(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if ((obj instanceof JSONObject) && ((JSONObject) obj).getInt("type") == 3) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e) {
            Logger.e(String.valueOf(e));
            return false;
        }
    }

    public static String notesData(String str) {
        String string = "";
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    string = ((JSONObject) obj).getString("text");
                    if (!TextUtils.isEmpty(string)) {
                        return string;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return string;
    }

    public static <T> void startNewTaskActivity(Context context) {
        Intent intent = new Intent(context, (Class<?>) Object.class);
        intent.addFlags(268468224);
        context.startActivity(intent);
    }

    public static Bitmap getFirstImage(Context context, Note note, float f) {
        String imgFiles;
        if (TextUtils.isEmpty(note.getImgFiles())) {
            imgFiles = note.getFirstImg();
        } else {
            imgFiles = note.getImgFiles();
        }
        String[] strArrSplit = imgFiles.split(",");
        String imageAbsolutePath = (strArrSplit.length == 0 || strArrSplit[0].isEmpty()) ? null : ImageUtils.getImageAbsolutePath(strArrSplit[0], note.getImgFolder());
        if (imageAbsolutePath == null || context == null) {
            return null;
        }
        int i = (int) f;
        return ImageLoader.build(context).getRoundBitmapToPath(imageAbsolutePath, i, i);
    }

    public static Bitmap getFirstImageOrGraffiti(Context context, Note note, float f) {
        List<String> listFindImgs = findImgs(note);
        if (listFindImgs == null || listFindImgs.size() <= 0) {
            return null;
        }
        int i = (int) f;
        return ImageLoader.build(context).getRoundBitmapToPath(listFindImgs.get(0), i, i);
    }

    private static List<String> findImgs(Note note) {
        ArrayList arrayList = new ArrayList();
        if (note.getData().length() == 0) {
            Logger.d("findImgs :: data is empty!");
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(note.getData());
            loop0: for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i2 = jSONObject.getInt("type");
                    if (i2 == 1) {
                        String imageAbsolutePath = ImageUtils.getImageAbsolutePath(jSONObject.getString("name"), note.getImgFolder());
                        File file = new File(imageAbsolutePath);
                        if (file.exists() && file.length() > 0) {
                            arrayList.add(imageAbsolutePath);
                        }
                    }
                    if (i2 == 4) {
                        String string = jSONObject.getString("name");
                        boolean zIsModeNight = ModeNightUtils.isModeNight();
                        Logger.d("modeNight: " + zIsModeNight + " ,name: " + string);
                        if (zIsModeNight) {
                            string = string + Constants.CANVAS_NIGHT_NAME;
                        }
                        Logger.d("name: " + string);
                        String strCreateIINKImgName = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsolutePath(string, note.getImgFolder()));
                        File file2 = new File(strCreateIINKImgName);
                        if (file2.exists() && file2.length() > 0) {
                            arrayList.add(strCreateIINKImgName);
                        }
                    }
                    if (arrayList.size() >= 3) {
                        break;
                    }
                } else {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj;
                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                            if (jSONObject2.getInt("type") == 1) {
                                String imageAbsolutePath2 = ImageUtils.getImageAbsolutePath(jSONObject2.getString("name"), note.getImgFolder());
                                File file3 = new File(imageAbsolutePath2);
                                if (file3.exists() && file3.length() > 0) {
                                    arrayList.add(imageAbsolutePath2);
                                }
                                if (arrayList.size() >= 3) {
                                    break loop0;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("convert() error :: " + e.getMessage());
            e.printStackTrace();
        }
        return arrayList;
    }

    public static void initNotesListView(RemoteViews remoteViews, Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) NotesListWidgetService.class);
        intent.putExtra("appWidgetId", i);
        intent.setData(Uri.parse(intent.toUri(1)));
        remoteViews.setRemoteAdapter(R.id.widgetListView, intent);
        Intent intent2 = new Intent(context, (Class<?>) NotesListWidget.class);
        intent2.setAction(CLICK_NOTES_ITEM_ACTION);
        intent2.putExtra("appWidgetId", i);
        intent2.setData(Uri.parse(intent2.toUri(1)));
        remoteViews.setPendingIntentTemplate(R.id.widgetListView, PendingIntent.getBroadcast(context, new Random().nextInt(100), intent2, 167772160));
    }
}
