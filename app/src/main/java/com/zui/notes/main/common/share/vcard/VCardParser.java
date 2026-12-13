package com.zui.notes.main.common.share.vcard;

import com.zui.notes.main.common.share.vcard.exception.VCardException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VCardParser {
    public abstract void addInterpreter(VCardInterpreter vCardInterpreter);

    public abstract void cancel();

    public abstract void parse(InputStream inputStream) throws VCardException, IOException;

    public abstract void parseOne(InputStream inputStream) throws VCardException, IOException;

    @Deprecated
    public void parse(InputStream inputStream, VCardInterpreter vCardInterpreter) throws VCardException, IOException {
        addInterpreter(vCardInterpreter);
        parse(inputStream);
    }
}
