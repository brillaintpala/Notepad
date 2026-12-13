package com.zui.notes.main.widget.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.os.UserManagerCompat;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesListWidget extends AppWidgetProvider {
    private final String LIST_WIDGET = "com.zui.notes.main.widget.widget.NotesListWidget";

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();
        Logger.w("NotesListWidget action:" + action);
        if (action != null) {
            action.hashCode();
            int i = 0;
            switch (action) {
                case "com.zui.notes.main.widget.widget.CLICK_NOTES_ITEM_ACTION":
                    if (TextUtils.equals(intent.getStringExtra(NotesListRemoteViewsFactory.NOTES_TYPE_FLAG), NotesListRemoteViewsFactory.NOTES_EMPTY)) {
                        Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                        intent2.addFlags(268435456);
                        context.startActivity(intent2);
                    } else {
                        String stringExtra = intent.getStringExtra(Note.Columns.UUID);
                        Intent intent3 = new Intent(context, (Class<?>) MainActivity.class);
                        intent3.addFlags(268435456);
                        intent3.putExtra(Note.Columns.UUID, stringExtra);
                        intent3.putExtra(NotesListWidgetDeal.FLAG_FROM_WIDGET, true);
                        context.startActivity(intent3);
                    }
                    widgetListClick(new HashMap(), "1");
                    break;
                case "android.appwidget.action.APPWIDGET_DELETED":
                    addOrDeleteListWidget(new HashMap(), "0");
                    break;
                case "com.zui.notes.main.widget.widget.ADD_NOTES_ACTION":
                    Intent intent4 = new Intent(context, (Class<?>) MainActivity.class);
                    intent4.addFlags(268435456);
                    intent4.putExtra(NotesListWidgetDeal.NOTES_LIST_WIDGET, NotesListWidgetDeal.ADD_NOTES_ACTION);
                    context.startActivity(intent4);
                    widgetListClick(new HashMap(), "2");
                    break;
                case "com.zui.notes.main.widget.widget.CLICK_NOTES_ACTION":
                    Intent intent5 = new Intent(context, (Class<?>) MainActivity.class);
                    intent5.addFlags(268435456);
                    intent5.putExtra(NotesListWidgetDeal.TO_MAIN_FROM_WIDGET, true);
                    context.startActivity(intent5);
                    widgetListClick(new HashMap(), "3");
                    break;
                case "com.zui.notes.PACKAGE_DATA_CLEARED":
                    Logger.i("need update widget data when clear cache for list widget");
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                    int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesListWidget.class));
                    int length = appWidgetIds.length;
                    while (i < length) {
                        updateNotesListWidgetForClearCache(context, appWidgetManager, appWidgetIds[i]);
                        i++;
                    }
                    break;
                case "android.appwidget.action.APPWIDGET_ENABLED":
                    addOrDeleteListWidget(new HashMap(), "1");
                    break;
                case "com.zui.notes.main.widget.widget.NOTES_CHANGED_ACTION":
                    if (UserManagerCompat.isUserUnlocked(context)) {
                        AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context);
                        appWidgetManager2.notifyAppWidgetViewDataChanged(appWidgetManager2.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesListWidget.class)), R.id.widgetListView);
                        int[] appWidgetIds2 = appWidgetManager2.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesListWidget.class));
                        int length2 = appWidgetIds2.length;
                        while (i < length2) {
                            updateNotesListWidget(context, appWidgetManager2, appWidgetIds2[i]);
                            i++;
                        }
                        break;
                    } else {
                        Logger.w("isUserLocked");
                        break;
                    }
                    break;
                default:
                    AppWidgetManager appWidgetManager3 = AppWidgetManager.getInstance(context);
                    int[] appWidgetIds3 = appWidgetManager3.getAppWidgetIds(new ComponentName(context, (Class<?>) NotesListWidget.class));
                    int length3 = appWidgetIds3.length;
                    while (i < length3) {
                        updateNotesListWidget(context, appWidgetManager3, appWidgetIds3[i]);
                        i++;
                    }
                    break;
            }
        }
    }

    private void addOrDeleteListWidget(HashMap map, String str) {
        map.put("type", str);
        map.put(NoteBigDataEvent.WIDGET_NAME, "com.zui.notes.main.widget.widget.NotesListWidget");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO101, map);
        Logger.d("notesBigData zno101 addOrDeleteListWidget --> addOrDelete: " + map);
    }

    private void widgetListClick(HashMap map, String str) {
        map.put("type", str);
        map.put(NoteBigDataEvent.WIDGET_NAME, "com.zui.notes.main.widget.widget.NotesListWidget");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO103, map);
        Logger.d("notesBigData zno103 widgetListClick --> clickMap: " + map);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i : iArr) {
            updateNotesListWidget(context, appWidgetManager, i);
        }
    }

    private void updateNotesListWidgetForClearCache(Context context, AppWidgetManager appWidgetManager, int i) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notes_list_widget);
        remoteViews.setViewVisibility(R.id.widgetListView, 4);
        if (DeviceUtils.isRegionRow()) {
            remoteViews.setViewVisibility(R.id.widgetListTvNoDataRow, 0);
            remoteViews.setViewVisibility(R.id.widgetListTvNoData, 8);
        } else {
            remoteViews.setViewVisibility(R.id.widgetListTvNoDataRow, 8);
            remoteViews.setViewVisibility(R.id.widgetListTvNoData, 0);
        }
        appWidgetManager.updateAppWidget(i, remoteViews);
    }

    private void updateNotesListWidget(Context context, AppWidgetManager appWidgetManager, int i) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notes_list_widget);
        remoteViews.setViewVisibility(R.id.widgetListTvNoDataRow, 8);
        remoteViews.setViewVisibility(R.id.widgetListTvNoData, 8);
        remoteViews.setOnClickPendingIntent(R.id.widgetRlItem, PendingIntent.getBroadcast(context, R.id.widgetRlItem, new Intent(context, (Class<?>) NotesListWidget.class).setAction(NotesListWidgetDeal.CLICK_NOTES_ACTION), 201326592));
        remoteViews.setOnClickPendingIntent(R.id.widgetBtnAdd, PendingIntent.getBroadcast(context, R.id.widgetBtnAdd, new Intent(context, (Class<?>) NotesListWidget.class).setAction(NotesListWidgetDeal.ADD_NOTES_ACTION), 201326592));
        NotesListWidgetDeal.initNotesListView(remoteViews, context, i);
        remoteViews.setViewVisibility(R.id.widgetListView, 0);
        appWidgetManager.updateAppWidget(i, remoteViews);
    }
}
