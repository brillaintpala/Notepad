package com.zui.notes.main.ui.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.utils.Logger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnePxModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/OnePxModel;", "", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/DbRepository;)V", "insertUuid", "Landroidx/lifecycle/MutableLiveData;", "", "insertNote", "", "note", "Lcom/zui/notes/data/entity/Note;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OnePxModel {
    private final DbRepository dbRepository;
    private final MutableLiveData<String> insertUuid;

    @Inject
    public OnePxModel(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.dbRepository = dbRepository;
        this.insertUuid = new MutableLiveData<>();
    }

    public final void insertNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        Logger.d("insertNote note.uuid: " + note.getUuid());
        this.insertUuid.postValue(this.dbRepository.insert(note) > 0 ? note.getUuid() : "");
    }
}
