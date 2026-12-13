package com.zui.notes.main.widget.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.MainDataUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NotesListWidgetService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\b\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zui/notes/main/widget/widget/NotesListRemoteViewsFactory;", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Landroid/content/Context;Landroid/content/Intent;Lcom/zui/notes/data/repository/DbRepository;)V", "item", "Lcom/zui/notes/data/entity/Note;", "mAppWidgetId", "", "mWidgetItems", "", "buildLoadingRemoteViews", "Landroid/widget/RemoteViews;", "buildNoRemoteViews", "getCount", "getItemId", "", "position", "getLoadingView", "getViewAt", "getViewTypeCount", "hasNotesView", "", "remoteViews", "hasStableIds", "", "loadData", "", "onCreate", "onDataSetChanged", "onDestroy", "refreshNotesListWidget", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotesListRemoteViewsFactory implements RemoteViewsService.RemoteViewsFactory {
    public static final String NOTES_EMPTY = "NOTES EMPTY";
    public static final String NOTES_LIST = "NOTES LIST";
    public static final String NOTES_TYPE_FLAG = "NOTES TYPE FLAG";
    private static final int TYPE_SIZE = 2;
    private final Context context;
    private final DbRepository dbRepository;
    private Note item;
    private int mAppWidgetId;
    private List<Note> mWidgetItems;

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public boolean hasStableIds() {
        return true;
    }

    public NotesListRemoteViewsFactory(Context context, Intent intent, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.context = context;
        this.dbRepository = dbRepository;
        this.mWidgetItems = new ArrayList();
        if (intent != null) {
            this.mAppWidgetId = intent.getIntExtra("appWidgetId", 0);
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onCreate() {
        Logger.d("oncreate:");
        this.mWidgetItems.clear();
        List<Note> listLoadData = loadData(this.dbRepository);
        if (listLoadData != null) {
            this.mWidgetItems.addAll(listLoadData);
        }
        if (this.mWidgetItems.isEmpty()) {
            this.mWidgetItems.add(new Note(false));
        }
        Logger.w("oncreate:mWidgetItems:" + this.mWidgetItems.size());
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDataSetChanged() {
        onCreate();
        Logger.d("onDataSetchanged:");
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public void onDestroy() {
        Logger.d("onDestroy:");
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public int getCount() {
        refreshNotesListWidget();
        Logger.d("getCount:" + this.mWidgetItems.size());
        return this.mWidgetItems.size();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getViewAt(int position) {
        RemoteViews remoteViews;
        Logger.d("getviewAt");
        if (position >= this.mWidgetItems.size()) {
            return buildNoRemoteViews();
        }
        this.item = this.mWidgetItems.get(position);
        if (this.mWidgetItems.size() == 1) {
            Note note = this.item;
            Intrinsics.checkNotNull(note);
            if (note.getData().length() == 0) {
                remoteViews = buildNoRemoteViews();
            } else {
                remoteViews = new RemoteViews(this.context.getPackageName(), R.layout.widget_notes_list_item);
                Note note2 = this.item;
                Intrinsics.checkNotNull(note2);
                hasNotesView(remoteViews, note2);
            }
        } else {
            remoteViews = new RemoteViews(this.context.getPackageName(), R.layout.widget_notes_list_item);
            Note note3 = this.item;
            Intrinsics.checkNotNull(note3);
            hasNotesView(remoteViews, note3);
        }
        Logger.d("remoteviews:" + remoteViews.getLayoutId());
        return remoteViews;
    }

    private final void hasNotesView(RemoteViews remoteViews, Note item) {
        remoteViews.setViewVisibility(R.id.widItemLl, 0);
        remoteViews.setViewVisibility(R.id.widItemTvTitle, 0);
        remoteViews.setViewVisibility(R.id.widItemTvSubtitle, 0);
        remoteViews.setViewVisibility(R.id.widgetListTvNoData, 8);
        remoteViews.setViewVisibility(R.id.widgetListTvNoDataRow, 8);
        String title = item.getTitle();
        String title2 = item.getTitle();
        if (title2 == null || title2.length() == 0) {
            title = this.context.getString(R.string.no_title);
            Intrinsics.checkNotNullExpressionValue(title, "context.getString(R.string.no_title)");
        }
        remoteViews.setTextViewText(R.id.widItemTvTitle, title);
        String summary = item.getSummary();
        String data = item.getData();
        String strNotesData = NotesListWidgetDeal.notesData(data);
        Intrinsics.checkNotNullExpressionValue(strNotesData, "notesData(data)");
        Logger.d("notesData: " + strNotesData + ";  summary: " + summary + ";  data: " + data);
        String str = summary;
        if ((str == null || StringsKt.isBlank(str)) && !TextUtils.isEmpty(strNotesData)) {
            summary = strNotesData;
        }
        remoteViews.setTextViewText(R.id.widItemTvSubtitle, summary);
        Intent intent = new Intent();
        intent.putExtra(NOTES_TYPE_FLAG, NOTES_LIST);
        intent.putExtra(Note.Columns.UUID, item.getUuid());
        if (DeviceUtils.isPad()) {
            remoteViews.setViewVisibility(R.id.widItemTvSubtitle, 0);
        } else {
            remoteViews.setViewVisibility(R.id.widItemTvSubtitle, 8);
        }
        if (NotesListWidgetDeal.isHasVoice(item.getData())) {
            remoteViews.setViewVisibility(R.id.widItemIvAudio, 0);
            remoteViews.setViewPadding(R.id.widItemTvTitle, 0, 0, Utils.dp2px(this.context, 14.0f), 0);
        } else {
            remoteViews.setViewVisibility(R.id.widItemIvAudio, 8);
            remoteViews.setViewPadding(R.id.widItemTvTitle, 0, 0, 0, 0);
        }
        Bitmap firstImageOrGraffiti = NotesListWidgetDeal.getFirstImageOrGraffiti(this.context, item, this.context.getResources().getDimension(R.dimen.widget_item_image_size));
        if (firstImageOrGraffiti != null) {
            remoteViews.setViewVisibility(R.id.widItemIvImage, 0);
            remoteViews.setImageViewBitmap(R.id.widItemIvImage, firstImageOrGraffiti);
        } else {
            remoteViews.setViewVisibility(R.id.widItemIvImage, 8);
        }
        remoteViews.setOnClickFillInIntent(R.id.widItemLl, intent);
        if (item.isAiNoteType()) {
            remoteViews.setViewVisibility(R.id.widItemAiType, 0);
            if (item.getAiNotesType() == 1) {
                remoteViews.setImageViewResource(R.id.widItemAiType, R.drawable.icon_ai_note_online_call);
            } else if (item.getAiNotesType() == 2) {
                remoteViews.setImageViewResource(R.id.widItemAiType, R.drawable.icon_ai_note_listening);
            } else {
                remoteViews.setImageViewResource(R.id.widItemAiType, R.drawable.icon_ai_note_offline_meeting);
            }
            if (item.getAiNoteStatus() == AINotesHelper.AI_NOTES_IS_RECORDING) {
                remoteViews.setViewVisibility(R.id.widItemAiState, 0);
                return;
            } else {
                remoteViews.setViewVisibility(R.id.widItemAiState, 8);
                return;
            }
        }
        remoteViews.setViewVisibility(R.id.widItemAiType, 8);
        remoteViews.setViewVisibility(R.id.widItemAiState, 8);
    }

    private final RemoteViews buildNoRemoteViews() {
        RemoteViews remoteViews = new RemoteViews(this.context.getPackageName(), R.layout.widget_notes_list_no_data_item);
        Note note = this.mWidgetItems.get(0);
        if (this.mWidgetItems.size() == 1 && note.getData().length() == 0) {
            if (DeviceUtils.isRegionRow()) {
                remoteViews.setViewVisibility(R.id.widgetTvNoDataRow, 0);
                remoteViews.setViewVisibility(R.id.widgetTvNoData, 8);
            } else {
                remoteViews.setViewVisibility(R.id.widgetTvNoDataRow, 8);
                remoteViews.setViewVisibility(R.id.widgetTvNoData, 0);
            }
        } else {
            remoteViews.setViewVisibility(R.id.widgetTvNoDataRow, 8);
            remoteViews.setViewVisibility(R.id.widgetTvNoData, 8);
            remoteViews = new RemoteViews(this.context.getPackageName(), R.layout.widget_notes_list_item);
            Note note2 = this.item;
            if (note2 != null) {
                hasNotesView(remoteViews, note2);
            }
        }
        Logger.w("size:" + this.mWidgetItems.size());
        Intent intent = new Intent();
        intent.putExtra(NOTES_TYPE_FLAG, NOTES_EMPTY);
        remoteViews.setOnClickFillInIntent(R.id.widgetNoDataItem, intent);
        return remoteViews;
    }

    private final RemoteViews buildLoadingRemoteViews() {
        RemoteViews remoteViews = new RemoteViews(this.context.getPackageName(), R.layout.widget_notes_list_item);
        remoteViews.setViewVisibility(R.id.widItemLl, 4);
        return remoteViews;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public RemoteViews getLoadingView() {
        Logger.d("getLoadingView");
        return buildLoadingRemoteViews();
    }

    private final List<Note> loadData(DbRepository dbRepository) {
        Logger.d("加载便签列表数据");
        return MainDataUtils.getAllNotesInfo(dbRepository);
    }

    private final void refreshNotesListWidget() {
        this.mWidgetItems.clear();
        List<Note> listLoadData = loadData(this.dbRepository);
        if (listLoadData != null) {
            this.mWidgetItems.addAll(listLoadData);
        }
        if (this.mWidgetItems.isEmpty()) {
            this.mWidgetItems.add(new Note(false));
        }
        Logger.d("NotesList has been refreshed.");
    }
}
