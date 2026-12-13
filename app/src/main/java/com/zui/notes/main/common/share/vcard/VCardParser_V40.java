package com.zui.notes.main.common.share.vcard;

import com.zui.notes.main.common.share.vcard.exception.VCardException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class VCardParser_V40 extends VCardParser {
    static final Set<String> sAcceptableEncoding = Collections.unmodifiableSet(new HashSet(Arrays.asList("8BIT", "B")));
    static final Set<String> sKnownPropertyNameSet = Collections.unmodifiableSet(new HashSet(Arrays.asList("BEGIN", "END", "VERSION", "SOURCE", "KIND", "FN", "N", "NICKNAME", "PHOTO", "BDAY", "ANNIVERSARY", "GENDER", "ADR", "TEL", "EMAIL", "IMPP", "LANG", "TZ", "GEO", "TITLE", "ROLE", "LOGO", "ORG", "MEMBER", "RELATED", "CATEGORIES", "NOTE", "PRODID", "REV", "SOUND", "UID", "CLIENTPIDMAP", "URL", "KEY", "FBURL", "CALENDRURI", "CALURI", "XML")));
    private final VCardParserImpl_V40 mVCardParserImpl;

    public VCardParser_V40() {
        this.mVCardParserImpl = new VCardParserImpl_V40();
    }

    public VCardParser_V40(int i) {
        this.mVCardParserImpl = new VCardParserImpl_V40(i);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParser
    public void addInterpreter(VCardInterpreter vCardInterpreter) {
        this.mVCardParserImpl.addInterpreter(vCardInterpreter);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParser
    public void parse(InputStream inputStream) throws VCardException, IOException {
        this.mVCardParserImpl.parse(inputStream);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParser
    public void parseOne(InputStream inputStream) throws VCardException, IOException {
        this.mVCardParserImpl.parseOne(inputStream);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParser
    public void cancel() {
        this.mVCardParserImpl.cancel();
    }
}
