package com.zui.notes.sync.cloud;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.entity.OldNote;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.sync.utils.SyncUtil;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.sync.api.FileNode;
import com.zui.sync.api.IDataAccessProxy;
import com.zui.sync.api.TextNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DataAccessProxyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 72\u00020\u0001:\u00017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0016J&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0015H\u0002J.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0016J\u0012\u0010#\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010$\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\nH\u0002J\u001a\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0018\u0010*\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0016J.\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0016J\u0012\u0010,\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010\nH\u0002J\u0014\u0010.\u001a\u0004\u0018\u00010(2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010/\u001a\u00020\u0012H\u0002J\u001c\u00100\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\nH\u0002J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00020(0\u001b2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u000104H\u0002J \u00105\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J \u00106\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/zui/notes/sync/cloud/DataAccessProxyImpl;", "Lcom/zui/sync/api/IDataAccessProxy;", "context", "Landroid/content/Context;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Landroid/content/Context;Lcom/zui/notes/data/repository/DbRepository;)V", "currentShowNote", "Lcom/zui/notes/data/entity/Note;", "addFile", "", "userId", "path", "refid", "addText", "text", "changeNotesFolder", "info", "", "note", "deleteFile", "", "luid", "deleteText", "getFile", "Lcom/zui/sync/api/FileNode;", "getFileAll", "", "type", "getFileCount", "", "getFileList", "start", Constants.LOCATION_END, "isAll", "getFileLuidByPath", "getFilePathByLuid", "getNoteFilePath", "folder", "getText", "Lcom/zui/sync/api/TextNode;", "getTextAll", "getTextCount", "getTextList", "isNoteFolderUsed", "imgFolder", "noteToTextNode", "sendBroadcast", "textToNoteInfo", Note.Columns.UUID, "transTextList", OldNote.TABLE_NAME, "", "updateFile", "updateText", "Companion", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DataAccessProxyImpl implements IDataAccessProxy {
    public static final String LUID_SEPERATOR = "#";
    private final Context context;
    private Note currentShowNote;
    private final DbRepository dbRepository;

    public DataAccessProxyImpl(Context context, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.context = context;
        this.dbRepository = dbRepository;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public Iterator<TextNode> getTextAll(String userId, String type) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.d("getTextAll");
        DeviceUtils.dateClear();
        return transTextList(this.dbRepository.getAll());
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public Iterator<TextNode> getTextList(String userId, String type, int start, int end) {
        int i;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.i("getTextList");
        if (start - 1 < 0 || end - 1 < 0 || (i = end - start) < 0) {
            Logger.i("getTextList :: start or end value not correct");
            return transTextList(null);
        }
        return transTextList(this.dbRepository.getByLimit(start, i));
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public TextNode getText(String userId, String luid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        Logger.i("getText");
        TextNode textNodeNoteToTextNode = noteToTextNode(this.dbRepository.getByUuid(luid));
        if (TextUtils.isEmpty(textNodeNoteToTextNode != null ? textNodeNoteToTextNode.luid : null)) {
            Logger.e("getText - This note luid is empty");
            return null;
        }
        if (!TextUtils.isEmpty(textNodeNoteToTextNode != null ? textNodeNoteToTextNode.text : null)) {
            return textNodeNoteToTextNode;
        }
        Logger.e("getText - This note text is empty");
        return null;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public int getTextCount(String userId, String type) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.i("getTextCount");
        int allCount = this.dbRepository.getAllCount();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("getTextCount - text count is : %d", Arrays.copyOf(new Object[]{Integer.valueOf(allCount)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.d(str);
        return allCount;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public String addText(String userId, String text) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(text, "text");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("addText userId = %s, text = %s ", Arrays.copyOf(new Object[]{userId, text}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.d(str);
        Note noteTextToNoteInfo = textToNoteInfo(text, null);
        if (noteTextToNoteInfo == null || TextUtils.isEmpty(noteTextToNoteInfo.getUuid())) {
            return "";
        }
        if (!TextUtils.isEmpty(noteTextToNoteInfo.getImgFolder()) && isNoteFolderUsed(noteTextToNoteInfo.getImgFolder())) {
            noteTextToNoteInfo = changeNotesFolder(noteTextToNoteInfo);
        }
        this.dbRepository.insertAll(noteTextToNoteInfo);
        DeviceUtils.setRecordAddDeleteUpdateUUID(noteTextToNoteInfo.getUuid());
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("addText - text db rowid is : %d, luid is : %s", Arrays.copyOf(new Object[]{1, noteTextToNoteInfo.getUuid()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        Logger.d(str2);
        sendBroadcast();
        StringBuilder sbAppend = new StringBuilder().append("log   ");
        Long id = noteTextToNoteInfo.getId();
        Logger.d(sbAppend.append((id != null ? id.longValue() : 0L) > 0 ? noteTextToNoteInfo.getUuid() : "").append("       ").append(noteTextToNoteInfo.getId()).toString());
        return noteTextToNoteInfo.getUuid();
    }

    private final boolean isNoteFolderUsed(String imgFolder) {
        return (imgFolder == null || this.dbRepository.getByKey("img_folder", imgFolder) == null) ? false : true;
    }

    private final void sendBroadcast() {
        Intent intent = new Intent();
        intent.setAction("com.zui.notes.UPDATE_LIST");
        this.context.sendBroadcast(intent, "com.zui.notes.broadcast_PERMISSION");
    }

    private final Note changeNotesFolder(Note info) {
        Logger.i("changeNotesFolder");
        String strCreateFolder = DataUtil.INSTANCE.createFolder();
        if (!FileHelper.copyOrMoveDir(getNoteFilePath(info.getImgFolder()), getNoteFilePath(strCreateFolder), false)) {
            Logger.i("changeNotesFolder :: copy folder failed");
            return info;
        }
        try {
            JSONArray jSONArray = new JSONArray(info.getData());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    int i2 = ((JSONObject) obj).getInt("type");
                    if (i2 == 1) {
                        ((JSONObject) obj).put("folder", strCreateFolder);
                    }
                    if (i2 == 4) {
                        ((JSONObject) obj).put("folder", strCreateFolder);
                    }
                    if (i2 == 3) {
                        ((JSONObject) obj).put("folder", strCreateFolder);
                    }
                    if (i2 == 4) {
                        ((JSONObject) obj).put("folder", strCreateFolder);
                    }
                } else if (obj instanceof JSONArray) {
                    int length2 = ((JSONArray) obj).length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject jSONObject = ((JSONArray) obj).getJSONObject(i3);
                        if (jSONObject.getInt("type") == 1) {
                            jSONObject.put("folder", strCreateFolder);
                        }
                    }
                }
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
            info.setData(string);
        } catch (JSONException e) {
            Logger.e("changeNotesFolder change data folder failed :: " + e.getMessage());
        }
        info.setImgFolder(strCreateFolder);
        return info;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public boolean deleteText(String userId, String luid) {
        int iDeleteByUuid;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("deleteText userId = %s, luid = %s ", Arrays.copyOf(new Object[]{userId, luid}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.d(str);
        Note note = this.currentShowNote;
        if (Intrinsics.areEqual(note != null ? note.getUuid() : null, luid)) {
            LiveDataBus.getInstance("com.zui.notes.SYNC_DELETE_NOTE").postValue(luid);
            StringBuilder sbAppend = new StringBuilder().append("current show note title : ");
            Note note2 = this.currentShowNote;
            Logger.d(sbAppend.append(note2 != null ? note2.getTitle() : null).toString());
            iDeleteByUuid = -1;
        } else {
            iDeleteByUuid = this.dbRepository.deleteByUuid(luid);
            sendBroadcast();
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("deleteText - delete result is : %d", Arrays.copyOf(new Object[]{Integer.valueOf(iDeleteByUuid)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        Logger.i(str2);
        DeviceUtils.setRecordAddDeleteUpdateUUID(luid);
        return true;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public boolean updateText(String userId, String luid, String text) {
        long id;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        Intrinsics.checkNotNullParameter(text, "text");
        Note noteTextToNoteInfo = textToNoteInfo(text, luid);
        if (noteTextToNoteInfo == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("updateText - update info is null ", Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            Logger.i(str);
            return false;
        }
        Note byUuid = this.dbRepository.getByUuid(luid);
        if (byUuid == null || (id = byUuid.getId()) == null) {
            id = -1L;
        }
        noteTextToNoteInfo.setId(id);
        int iUpdate = this.dbRepository.update(noteTextToNoteInfo);
        DeviceUtils.setRecordAddDeleteUpdateUUID(luid);
        sendBroadcast();
        return iUpdate > 0;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public Iterator<FileNode> getFileAll(String userId, String type) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.i("getFileAll");
        return getFileList(0, 0, true);
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public Iterator<FileNode> getFileList(String userId, String type, int start, int end) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.i("getFileList :: Override");
        return getFileList(start, end, false);
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public FileNode getFile(String userId, String luid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        Logger.i("getFile");
        FileNode fileNode = new FileNode();
        fileNode.luid = luid;
        fileNode.path = getFilePathByLuid(luid);
        Object[] array = StringsKt.split$default((CharSequence) luid, new String[]{LUID_SEPERATOR}, false, 0, 6, (Object) null).toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length >= 2) {
            Note byKey = this.dbRepository.getByKey("img_folder", strArr[strArr.length - 2]);
            fileNode.refid = String.valueOf(byKey != null ? byKey.getId() : null);
        }
        return fileNode;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public int getFileCount(String userId, String type) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Logger.i("getFileCount");
        List<File> listListFilesInDir = FileHelper.listFilesInDir(DataUtil.INSTANCE.getRootPath(this.context));
        int size = (listListFilesInDir != null ? listListFilesInDir.size() : 0) + 0;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("getFileCount - File count is : %d", Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.d(str);
        return size;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public String addFile(String userId, String path, String refid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(refid, "refid");
        Logger.d("addFile :: path is : " + path + ", refid is : " + refid + ", return luid is : " + userId);
        return getFileLuidByPath(path);
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public boolean deleteFile(String userId, String luid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        Logger.i("deleteFile :: luid is : " + luid);
        return true;
    }

    @Override // com.zui.sync.api.IDataAccessProxy
    public boolean updateFile(String userId, String luid, String path) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(luid, "luid");
        Intrinsics.checkNotNullParameter(path, "path");
        Logger.d("updateFile :: luid is : " + luid + ", path is : " + path);
        DeviceUtils.addUpdateFile(path);
        return true;
    }

    private final Iterator<TextNode> transTextList(List<Note> notes) {
        ArrayList arrayList = new ArrayList();
        if (notes == null) {
            Logger.i("transTextList :: get notes list is null");
            Iterator<TextNode> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "texts.iterator()");
            return it;
        }
        Iterator<Note> it2 = notes.iterator();
        while (it2.hasNext()) {
            TextNode textNodeNoteToTextNode = noteToTextNode(it2.next());
            if (textNodeNoteToTextNode != null) {
                if (TextUtils.isEmpty(textNodeNoteToTextNode.luid) || TextUtils.isEmpty(textNodeNoteToTextNode.text)) {
                    Logger.i("transTextList - This node luid or text is empty");
                } else {
                    arrayList.add(textNodeNoteToTextNode);
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("transTextList - Text Node id is : %s , text is %s, updatetime is %s", Arrays.copyOf(new Object[]{textNodeNoteToTextNode.luid, textNodeNoteToTextNode.text, Long.valueOf(textNodeNoteToTextNode.updateTime)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                Logger.d(str);
            }
        }
        Logger.i("transTextList - Text counts is : " + arrayList.size());
        Iterator<TextNode> it3 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "texts.iterator()");
        return it3;
    }

    private final Iterator<FileNode> getFileList(int start, int end, boolean isAll) {
        ArrayList<FileNode> arrayList = new ArrayList();
        List<File> listListDirsInDir = FileHelper.listDirsInDir(DataUtil.INSTANCE.getRootPath(this.context));
        if (listListDirsInDir == null) {
            Logger.i("getFileList :: image folder is null, no images");
            Iterator<FileNode> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "fileList.iterator()");
            return it;
        }
        int i = 0;
        for (File file : listListDirsInDir) {
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "dir.path");
            String str = path;
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            Object[] array = StringsKt.split$default((CharSequence) str, new String[]{separator}, false, 0, 6, (Object) null).toArray(new String[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            String[] strArr = (String[]) array;
            if (strArr.length >= 2) {
                String str2 = strArr[strArr.length - 1];
                Note byKey = this.dbRepository.getByKey("img_folder", str2);
                Note byKey2 = this.dbRepository.getByKey(Note.Columns.VOICE_FOLDER, str2);
                Note byKey3 = this.dbRepository.getByKey(Note.Columns.INK_FOLDER, str2);
                List<File> listListFilesInDir = FileHelper.listFilesInDir(file);
                if (listListFilesInDir != null) {
                    Iterator<File> it2 = listListFilesInDir.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            File next = it2.next();
                            if (!isAll) {
                                if (i < start) {
                                    Logger.i("getFileList :: index < start continue");
                                } else if (i >= end) {
                                    Logger.i("getFileList :: index >= end break");
                                    break;
                                }
                            }
                            FileNode fileNode = new FileNode();
                            fileNode.path = next.getAbsolutePath();
                            fileNode.luid = getFileLuidByPath(fileNode.path);
                            if (byKey != null) {
                                fileNode.refid = byKey.getUuid();
                            } else if (byKey2 != null) {
                                fileNode.refid = byKey2.getUuid();
                            } else if (byKey3 != null) {
                                fileNode.refid = byKey3.getUuid();
                            } else {
                                fileNode.refid = "";
                            }
                            arrayList.add(fileNode);
                            if (!isAll) {
                                i++;
                            }
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str3 = String.format("getFileList - File Node id is : %s , path is %s, refid is %s", Arrays.copyOf(new Object[]{fileNode.luid, fileNode.path, fileNode.refid}, 3));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
                            Logger.d(str3);
                        }
                    }
                }
                break;
            }
            Logger.i("getFileList :: image folder is illegal");
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str4 = String.format("getFileList - File count is : %s", Arrays.copyOf(new Object[]{Integer.valueOf(arrayList.size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
        Logger.i(str4);
        for (FileNode fileNode2 : arrayList) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str5 = String.format("getFileList - uploaded: %s", Arrays.copyOf(new Object[]{fileNode2.path}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(format, *args)");
            Logger.d(str5);
        }
        Iterator<FileNode> it3 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "fileList.iterator()");
        return it3;
    }

    private final TextNode noteToTextNode(Note info) {
        if (info == null) {
            Logger.i("noteToTextNode :: info is null");
            return null;
        }
        JSONObject noteInfoJson = DataUtil.INSTANCE.getNoteInfoJson(info);
        if (noteInfoJson == null) {
            return null;
        }
        TextNode textNode = new TextNode();
        textNode.luid = info.getUuid();
        textNode.text = noteInfoJson.toString();
        textNode.updateTime = info.getModifiedTime();
        return textNode;
    }

    private final Note textToNoteInfo(String text, String uuid) {
        JSONObject jSONObject;
        try {
            if (text.length() == 0) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(text);
            }
            return SyncUtil.INSTANCE.getNoteInfoByJson(jSONObject, uuid);
        } catch (JSONException e) {
            Logger.e("textToNoteInfo error :: " + e.getMessage());
            return null;
        }
    }

    private final String getNoteFilePath(String folder) {
        if (folder == null) {
            Logger.i("getNoteFilePath :: folder is null");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(DataUtil.INSTANCE.getRootPath(this.context));
        stringBuffer.append(File.separator);
        stringBuffer.append(folder);
        stringBuffer.append(File.separator);
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    private final String getFileLuidByPath(String path) {
        if (path == null) {
            Logger.i("getFileLuidByPath :: path is null");
            return "";
        }
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        Object[] array = StringsKt.split$default((CharSequence) path, new String[]{separator}, false, 0, 6, (Object) null).toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr = (String[]) array;
        if (strArr.length < 2) {
            return "";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s%s%s", Arrays.copyOf(new Object[]{strArr[strArr.length - 2], LUID_SEPERATOR, strArr[strArr.length - 1]}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    private final String getFilePathByLuid(String luid) {
        if (luid == null) {
            Logger.i("getFilePathByLuid :: luid is null");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(DataUtil.INSTANCE.getRootPath(this.context));
        stringBuffer.append(File.separator);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        stringBuffer.append(StringsKt.replace$default(luid, LUID_SEPERATOR, separator, false, 4, (Object) null));
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public final void currentShowNote(Note note) {
        this.currentShowNote = note;
    }
}
