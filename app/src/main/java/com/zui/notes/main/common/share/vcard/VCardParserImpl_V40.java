package com.zui.notes.main.common.share.vcard;

import com.zui.notes.main.common.global.Constants;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class VCardParserImpl_V40 extends VCardParserImpl_V30 {
    @Override // com.zui.notes.main.common.share.vcard.VCardParserImpl_V30, com.zui.notes.main.common.share.vcard.VCardParserImpl_V21
    public int getVersion() {
        return 1;
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParserImpl_V30, com.zui.notes.main.common.share.vcard.VCardParserImpl_V21
    public String getVersionString() {
        return "4.0";
    }

    public VCardParserImpl_V40() {
    }

    public VCardParserImpl_V40(int i) {
        super(i);
    }

    public static String unescapeText(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\\' || i >= length - 1) {
                sb.append(cCharAt);
            } else {
                i++;
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == 'n' || cCharAt2 == 'N') {
                    sb.append(Constants.NLINE_CHAR);
                } else {
                    sb.append(cCharAt2);
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static String unescapeCharacter(char c) {
        return (c == 'n' || c == 'N') ? Constants.NLINE_CHAR : String.valueOf(c);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParserImpl_V30, com.zui.notes.main.common.share.vcard.VCardParserImpl_V21
    public String maybeUnescapeText(String str) {
        return unescapeText(str);
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardParserImpl_V30, com.zui.notes.main.common.share.vcard.VCardParserImpl_V21
    public Set<String> getKnownPropertyNameSet() {
        return VCardParser_V40.sKnownPropertyNameSet;
    }
}
