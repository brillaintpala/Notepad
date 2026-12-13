package com.zui.notes.main.widget.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.os.UserManagerCompat;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.MainDataUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesFirstWidget extends Hilt_NotesFirstWidget {
    private final String FIRST_WIDGET = "com.zui.notes.main.widget.widget.NotesFirstWidget";

    @Inject
    public DbRepository dbRepository;

    @Override // com.zui.notes.main.widget.widget.Hilt_NotesFirstWidget, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        Logger.w("NotesFirstWidget action:" + action);
        if (action != null) {
            action.hashCode();
            switch (action) {
                case "com.zui.notes.main.widget.widget.FIRST_CLICK_NOTES_ACTION":
                    Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                    intent2.addFlags(268435456);
                    intent2.putExtra(NotesListWidgetDeal.TO_MAIN_FROM_WIDGET, true);
                    context.startActivity(intent2);
                    widgetFirstClick(new HashMap(), "3");
                    break;
                case "com.zui.notes.main.widget.widget.FIRST_ADD_NOTES_ACTION":
                    Intent intent3 = new Intent(context, (Class<?>) MainActivity.class);
                    intent3.putExtra(NotesListWidgetDeal.NOTES_FIRST_WIDGET, NotesListWidgetDeal.FIRST_ADD_NOTES_ACTION);
                    intent3.addFlags(268435456);
                    context.startActivity(intent3);
                    widgetFirstClick(new HashMap(), "2");
                    break;
                case "android.appwidget.action.APPWIDGET_DELETED":
                    addOrDeleteFirstWidget(new HashMap(), "0");
                    break;
                case "com.zui.notes.main.widget.widget.FIRST_NOTES_ACTION":
                    String stringExtra = intent.getStringExtra(Note.Columns.UUID);
                    Intent intent4 = new Intent(context, (Class<?>) MainActivity.class);
                    intent4.addFlags(268435456);
                    intent4.putExtra(Note.Columns.UUID, stringExtra);
                    intent4.putExtra(NotesListWidgetDeal.FLAG_FROM_WIDGET, true);
                    context.startActivity(intent4);
                    widgetFirstClick(new HashMap(), "1");
                    break;
                case "com.zui.launcher.WALLPAPER_TEXT_COLOR":
                    if (UserManagerCompat.isUserUnlocked(context)) {
                        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                        updateNotesFirstWidget(context, appWidgetManager, appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesFirstWidget.class)));
                        Logger.i("Refresh NotesFirstWidget due to change UI mode");
                        break;
                    }
                    break;
                case "com.zui.notes.main.widget.widget.CLICK_NOTES_ACTION":
                    Intent intent5 = new Intent(context, (Class<?>) MainActivity.class);
                    intent5.addFlags(268435456);
                    intent5.putExtra(NotesListWidgetDeal.TO_MAIN_FROM_WIDGET, true);
                    context.startActivity(intent5);
                    break;
                case "com.zui.notes.PACKAGE_DATA_CLEARED":
                    Logger.i("need update widget data when clear cache");
                    AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context);
                    updateNotesFirstWidget(context, appWidgetManager2, appWidgetManager2.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesFirstWidget.class)));
                    break;
                case "android.appwidget.action.APPWIDGET_ENABLED":
                    addOrDeleteFirstWidget(new HashMap(), "1");
                    break;
                case "com.zui.notes.main.widget.widget.NOTES_CHANGED_ACTION":
                    if (UserManagerCompat.isUserUnlocked(context)) {
                        AppWidgetManager appWidgetManager3 = AppWidgetManager.getInstance(context);
                        updateNotesFirstWidget(context, appWidgetManager3, appWidgetManager3.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesFirstWidget.class)));
                        break;
                    } else {
                        Logger.w("isUserLocked");
                        break;
                    }
                    break;
            }
        }
    }

    private void addOrDeleteFirstWidget(HashMap map, String str) {
        map.put("type", str);
        map.put(NoteBigDataEvent.WIDGET_NAME, "com.zui.notes.main.widget.widget.NotesFirstWidget");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO101, map);
        Logger.d("notesBigData zno101 addOrDeleteFirstWidget --> addOrDelete: " + map);
    }

    private void widgetFirstClick(HashMap map, String str) {
        map.put("type", str);
        map.put(NoteBigDataEvent.WIDGET_NAME, "com.zui.notes.main.widget.widget.NotesFirstWidget");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO103, map);
        Logger.d("notesBigData zno103 widgetFirstClick --> clickMap: " + map);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        updateNotesFirstWidget(context, appWidgetManager, iArr);
    }

    private void updateNotesFirstWidget(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notes_first_widget);
        remoteViews.setOnClickPendingIntent(R.id.widgetTvTitle, PendingIntent.getBroadcast(context, R.id.widgetTvTitle, new Intent(context, (Class<?>) NotesFirstWidget.class).setAction(NotesListWidgetDeal.FIRST_CLICK_NOTES_ACTION), 201326592));
        remoteViews.setOnClickPendingIntent(R.id.widgetFirstRlItem, PendingIntent.getBroadcast(context, R.id.widgetFirstRlItem, new Intent(context, (Class<?>) NotesFirstWidget.class).setAction(NotesListWidgetDeal.CLICK_NOTES_ACTION), 201326592));
        remoteViews.setOnClickPendingIntent(R.id.widgetFirstBtnAdd, PendingIntent.getBroadcast(context, R.id.widgetFirstRlItem, new Intent(context, (Class<?>) NotesFirstWidget.class).setAction(NotesListWidgetDeal.FIRST_ADD_NOTES_ACTION), 201326592));
        Note latestNoteInfo = MainDataUtils.getLatestNoteInfo(this.dbRepository);
        if (latestNoteInfo != null) {
            remoteViews.setViewVisibility(R.id.widFirstLlNote, 0);
            remoteViews.setViewVisibility(R.id.widgetFirstTvNoData, 8);
            remoteViews.setViewVisibility(R.id.widgetFirstTvNoDataRow, 8);
            String title = latestNoteInfo.getTitle();
            if (title == null || title.isEmpty()) {
                latestNoteInfo.setTitle(context.getString(R.string.no_title));
            }
            remoteViews.setTextViewText(R.id.widFirstTvTitle, latestNoteInfo.getTitle());
            String summary = latestNoteInfo.getSummary();
            String data = latestNoteInfo.getData();
            String strNotesData = NotesListWidgetDeal.notesData(data);
            if (TextUtils.isEmpty(summary) && !TextUtils.isEmpty(strNotesData)) {
                summary = strNotesData;
            }
            remoteViews.setTextViewText(R.id.widFirstTvSubtitle, summary);
            remoteViews.setOnClickPendingIntent(R.id.widFirstLlNote, PendingIntent.getBroadcast(context, R.id.widFirstTvSubtitle, new Intent(context, (Class<?>) NotesFirstWidget.class).setAction(NotesListWidgetDeal.FIRST_NOTES_ACTION).putExtra(Note.Columns.UUID, latestNoteInfo.getUuid()), 201326592));
            if (NotesListWidgetDeal.isHasVoice(data)) {
                remoteViews.setViewVisibility(R.id.widFirstIvAudio, 0);
                remoteViews.setViewPadding(R.id.widFirstTvTitle, 0, 0, Utils.dp2px(context, 14.0f), 0);
            } else {
                remoteViews.setViewVisibility(R.id.widFirstIvAudio, 8);
                remoteViews.setViewPadding(R.id.widFirstTvTitle, 0, 0, 0, 0);
            }
            Bitmap firstImageOrGraffiti = NotesListWidgetDeal.getFirstImageOrGraffiti(context, latestNoteInfo, context.getResources().getDimension(R.dimen.widget_first_image_size));
            if (firstImageOrGraffiti != null) {
                remoteViews.setViewVisibility(R.id.widFirstIvImage, 0);
                remoteViews.setImageViewBitmap(R.id.widFirstIvImage, firstImageOrGraffiti);
            } else {
                remoteViews.setViewVisibility(R.id.widFirstIvImage, 8);
            }
            if (latestNoteInfo.isAiNoteType()) {
                remoteViews.setViewVisibility(R.id.widFirstAiType, 0);
                if (latestNoteInfo.getAiNotesType() == 1) {
                    remoteViews.setImageViewResource(R.id.widFirstAiType, R.drawable.icon_ai_note_online_call);
                } else if (latestNoteInfo.getAiNotesType() == 2) {
                    remoteViews.setImageViewResource(R.id.widFirstAiType, R.drawable.icon_ai_note_listening);
                } else {
                    remoteViews.setImageViewResource(R.id.widFirstAiType, R.drawable.icon_ai_note_offline_meeting);
                }
                if (latestNoteInfo.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                    remoteViews.setViewVisibility(R.id.widFirstAiState, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.widFirstAiState, 8);
                }
            } else {
                remoteViews.setViewVisibility(R.id.widFirstAiType, 8);
                remoteViews.setViewVisibility(R.id.widFirstAiState, 8);
            }
        } else {
            remoteViews.setViewVisibility(R.id.widFirstLlNote, 8);
            if (DeviceUtils.isRegionRow()) {
                remoteViews.setViewVisibility(R.id.widgetFirstTvNoDataRow, 0);
                remoteViews.setViewVisibility(R.id.widgetFirstTvNoData, 8);
            } else {
                remoteViews.setViewVisibility(R.id.widgetFirstTvNoDataRow, 8);
                remoteViews.setViewVisibility(R.id.widgetFirstTvNoData, 0);
            }
        }
        appWidgetManager.updateAppWidget(iArr, remoteViews);
    }
}
