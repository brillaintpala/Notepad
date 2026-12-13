package com.zui.notes.share.vcard;

import android.util.Log;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.share.vcard.exception.VCardException;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
class VCardParserImpl_V30 extends VCardParserImpl_V21 {
    private static final String LOG_TAG = "vCard";
    private boolean mEmittedAgentWarning;
    private String mPreviousLine;

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String getBase64(String str) throws IOException, VCardException {
        return str;
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected int getVersion() {
        return 1;
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String getVersionString() {
        return "3.0";
    }

    public VCardParserImpl_V30() {
        this.mEmittedAgentWarning = false;
    }

    public VCardParserImpl_V30(int i) {
        super(i);
        this.mEmittedAgentWarning = false;
    }

    public static String unescapeText(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\' && i < length - 1) {
                i++;
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == 'n' || cCharAt2 == 'N') {
                    sb.append(Constants.NLINE_CHAR);
                } else {
                    sb.append(cCharAt2);
                }
            } else {
                sb.append(cCharAt);
            }
            i++;
        }
        return sb.toString();
    }

    public static String unescapeCharacter(char c) {
        return (c == 'n' || c == 'N') ? Constants.NLINE_CHAR : String.valueOf(c);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String peekLine() throws IOException {
        String str = this.mPreviousLine;
        return str != null ? str : this.mReader.peekLine();
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String getLine() throws IOException {
        String str = this.mPreviousLine;
        if (str != null) {
            this.mPreviousLine = null;
            return str;
        }
        return this.mReader.readLine();
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String getNonEmptyLine() throws IOException, VCardException {
        String line;
        String string = null;
        StringBuilder sb = null;
        while (true) {
            line = this.mReader.readLine();
            if (line == null) {
                break;
            }
            if (line.length() != 0) {
                if (line.charAt(0) == ' ' || line.charAt(0) == '\t') {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    String str = this.mPreviousLine;
                    if (str != null) {
                        sb.append(str);
                        this.mPreviousLine = null;
                    }
                    sb.append(line.substring(1));
                } else {
                    if (sb != null || this.mPreviousLine != null) {
                        break;
                    }
                    this.mPreviousLine = line;
                }
            }
        }
        if (sb != null) {
            string = sb.toString();
        } else {
            String str2 = this.mPreviousLine;
            if (str2 != null) {
                string = str2;
            }
        }
        this.mPreviousLine = line;
        if (string != null) {
            return string;
        }
        throw new VCardException("Reached end of buffer.");
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected boolean readBeginVCard(boolean z) throws IOException, VCardException {
        return super.readBeginVCard(z);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected void handleParams(VCardProperty vCardProperty, String str) throws VCardException {
        try {
            super.handleParams(vCardProperty, str);
        } catch (VCardException unused) {
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length == 2) {
                handleAnyParam(vCardProperty, strArrSplit[0], strArrSplit[1]);
                return;
            }
            throw new VCardException("Unknown params value: " + str);
        }
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected void handleAnyParam(VCardProperty vCardProperty, String str, String str2) {
        splitAndPutParam(vCardProperty, str, str2);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected void handleParamWithoutName(VCardProperty vCardProperty, String str) {
        handleType(vCardProperty, str);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected void handleType(VCardProperty vCardProperty, String str) {
        splitAndPutParam(vCardProperty, "TYPE", str);
    }

    private void splitAndPutParam(VCardProperty vCardProperty, String str, String str2) {
        int length = str2.length();
        boolean z = false;
        StringBuilder sb = null;
        for (int i = 0; i < length; i++) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '\"') {
                if (z) {
                    if (sb != null) {
                        vCardProperty.addParameter(str, encodeParamValue(sb.toString()));
                        sb = null;
                    }
                    z = false;
                } else {
                    if (sb != null) {
                        if (sb.length() > 0) {
                            Log.w(LOG_TAG, "Unexpected Dquote inside property.");
                        } else {
                            vCardProperty.addParameter(str, encodeParamValue(sb.toString()));
                        }
                    }
                    z = true;
                }
            } else if (cCharAt != ',' || z) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(cCharAt);
            } else if (sb == null) {
                Log.w(LOG_TAG, "Comma is used before actual string comes. (" + str2 + ")");
            } else {
                vCardProperty.addParameter(str, encodeParamValue(sb.toString()));
                sb = null;
            }
        }
        if (z) {
            Log.d(LOG_TAG, "Dangling Dquote.");
        }
        if (sb != null) {
            if (sb.length() == 0) {
                Log.w(LOG_TAG, "Unintended behavior. We must not see empty StringBuilder at the end of parameter value parsing.");
            } else {
                vCardProperty.addParameter(str, encodeParamValue(sb.toString()));
            }
        }
    }

    protected String encodeParamValue(String str) {
        return VCardUtils.convertStringCharset(str, "ISO-8859-1", "UTF-8");
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected void handleAgent(VCardProperty vCardProperty) {
        if (this.mEmittedAgentWarning) {
            return;
        }
        Log.w(LOG_TAG, "AGENT in vCard 3.0 is not supported yet. Ignore it");
        this.mEmittedAgentWarning = true;
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String maybeUnescapeText(String str) {
        return unescapeText(str);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected String maybeUnescapeCharacter(char c) {
        return unescapeCharacter(c);
    }

    @Override // com.zui.notes.share.vcard.VCardParserImpl_V21
    protected Set<String> getKnownPropertyNameSet() {
        return VCardParser_V30.sKnownPropertyNameSet;
    }
}
