package com.zui.notes.share.vcard;

import com.zui.notes.share.vcard.exception.VCardException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class VCardParser {
    public abstract void addInterpreter(VCardInterpreter vCardInterpreter);

    public abstract void cancel();

    public abstract void parse(InputStream inputStream) throws IOException, VCardException;

    public abstract void parseOne(InputStream inputStream) throws IOException, VCardException;

    @Deprecated
    public void parse(InputStream inputStream, VCardInterpreter vCardInterpreter) throws IOException, VCardException {
        addInterpreter(vCardInterpreter);
        parse(inputStream);
    }
}
