package com.zui.notes.main.utils;

import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MainDataUtils {
    public static List<Note> getAllNotesInfo(DbRepository dbRepository) {
        try {
            List<Note> all = dbRepository.getAll();
            if (all != null && all.size() > 1) {
                all.sort(Comparator.comparing(MainDataUtils$$ExternalSyntheticLambda0.INSTANCE).reversed());
            }
            return all;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }

    public static List<Note> getSearchNotes(DbRepository dbRepository, String str) {
        List<Note> listSearchByKeyword = dbRepository.searchByKeyword(str);
        if (listSearchByKeyword != null && listSearchByKeyword.size() > 1) {
            listSearchByKeyword.sort(Comparator.comparing(MainDataUtils$$ExternalSyntheticLambda0.INSTANCE).reversed());
        }
        return listSearchByKeyword;
    }

    public static Note getLatestNoteInfo(DbRepository dbRepository) {
        List<Note> allNotesInfo = getAllNotesInfo(dbRepository);
        Logger.d("allNotes :" + allNotesInfo);
        if (allNotesInfo == null || allNotesInfo.isEmpty()) {
            return null;
        }
        return allNotesInfo.get(0);
    }
}
