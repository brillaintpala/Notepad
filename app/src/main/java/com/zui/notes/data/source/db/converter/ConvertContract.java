package com.zui.notes.data.source.db.converter;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConvertContract.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract;", "", "()V", "TU_YA_NAME", "", "TYPE", "TYPE_GRAFFITI", "", "TYPE_IMAGE", "TYPE_PLAIN", "TYPE_TODO", "TYPE_VOICE", "IMAGE", "PLAIN", "TODO", "TUYA", "VOICE", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConvertContract {
    public static final ConvertContract INSTANCE = new ConvertContract();
    public static final String TU_YA_NAME = "innk_";
    public static final String TYPE = "type";
    public static final int TYPE_GRAFFITI = 4;
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_PLAIN = 0;
    public static final int TYPE_TODO = 2;
    public static final int TYPE_VOICE = 3;

    private ConvertContract() {
    }

    /* JADX INFO: compiled from: ConvertContract.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract$PLAIN;", "", "()V", "TEXT", "", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PLAIN {
        public static final PLAIN INSTANCE = new PLAIN();
        public static final String TEXT = "text";

        private PLAIN() {
        }
    }

    /* JADX INFO: compiled from: ConvertContract.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract$IMAGE;", "", "()V", "FOLDER", "", "HEIGHT", "LINECOUNT", "LOCATION", "NAME", "SCALE", "SIZETYPE", "WIDTH", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class IMAGE {
        public static final String FOLDER = "folder";
        public static final String HEIGHT = "height";
        public static final IMAGE INSTANCE = new IMAGE();
        public static final String LINECOUNT = "line_count";
        public static final String LOCATION = "location";
        public static final String NAME = "name";
        public static final String SCALE = "scale";
        public static final String SIZETYPE = "sizeType";
        public static final String WIDTH = "width";

        private IMAGE() {
        }
    }

    /* JADX INFO: compiled from: ConvertContract.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract$TUYA;", "", "()V", "FOLDER", "", "HEIGHT", "NAME", "SCALE", "WIDTH", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TUYA {
        public static final String FOLDER = "folder";
        public static final String HEIGHT = "height";
        public static final TUYA INSTANCE = new TUYA();
        public static final String NAME = "name";
        public static final String SCALE = "scale";
        public static final String WIDTH = "width";

        private TUYA() {
        }
    }

    /* JADX INFO: compiled from: ConvertContract.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract$VOICE;", "", "()V", "FOLDER", "", "LENGTH", "NAME", "RESULT", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class VOICE {
        public static final String FOLDER = "folder";
        public static final VOICE INSTANCE = new VOICE();
        public static final String LENGTH = "length";
        public static final String NAME = "name";
        public static final String RESULT = "result";

        private VOICE() {
        }
    }

    /* JADX INFO: compiled from: ConvertContract.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zui/notes/data/source/db/converter/ConvertContract$TODO;", "", "()V", "CHECK", "", "TEXT", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TODO {
        public static final String CHECK = "check";
        public static final TODO INSTANCE = new TODO();
        public static final String TEXT = "text";

        private TODO() {
        }
    }
}
