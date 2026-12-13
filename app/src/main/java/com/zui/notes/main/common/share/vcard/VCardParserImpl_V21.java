package com.zui.notes.main.common.share.vcard;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ted.sdk.yellow.util.ProvinceUtils;
import com.zui.notes.main.common.share.vcard.exception.VCardAgentNotSupportedException;
import com.zui.notes.main.common.share.vcard.exception.VCardException;
import com.zui.notes.main.common.share.vcard.exception.VCardInvalidCommentLineException;
import com.zui.notes.main.common.share.vcard.exception.VCardInvalidLineException;
import com.zui.notes.main.common.share.vcard.exception.VCardVersionException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class VCardParserImpl_V21 {
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String DEFAULT_ENCODING = "8BIT";
    private static final String LOG_TAG = "vCard";
    private static final int STATE_GROUP_OR_PROPERTY_NAME = 0;
    private static final int STATE_PARAMS = 1;
    private static final int STATE_PARAMS_IN_DQUOTE = 2;
    private boolean mCanceled;
    protected String mCurrentCharset;
    protected String mCurrentEncoding;
    protected final String mIntermediateCharset;
    private final List<VCardInterpreter> mInterpreterList;
    protected CustomBufferedReader mReader;
    protected final Set<String> mUnknownTypeSet;
    protected final Set<String> mUnknownValueSet;

    private boolean isAsciiLetter(char c) {
        if (c < 'a' || c > 'z') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    protected String getDefaultCharset() {
        return "UTF-8";
    }

    protected String getDefaultEncoding() {
        return "8BIT";
    }

    protected int getVersion() {
        return 0;
    }

    protected String getVersionString() {
        return "2.1";
    }

    protected String maybeUnescapeText(String str) {
        return str;
    }

    public VCardParserImpl_V21() {
        this(VCardConfig.VCARD_TYPE_DEFAULT);
    }

    public VCardParserImpl_V21(int i) {
        this.mInterpreterList = new ArrayList();
        this.mUnknownTypeSet = new HashSet();
        this.mUnknownValueSet = new HashSet();
        this.mIntermediateCharset = "ISO-8859-1";
    }

    static String unescapeCharacter(char c) {
        if (c == '\\' || c == ';' || c == ':' || c == ',') {
            return String.valueOf(c);
        }
        return null;
    }

    protected boolean isValidPropertyName(String str) {
        if (!getKnownPropertyNameSet().contains(str.toUpperCase()) && !str.startsWith("X-") && !this.mUnknownTypeSet.contains(str)) {
            this.mUnknownTypeSet.add(str);
            Log.w(LOG_TAG, "Property name unsupported by vCard 2.1: " + str);
        }
        return true;
    }

    protected String getLine() throws IOException {
        return this.mReader.readLine();
    }

    protected String peekLine() throws IOException {
        return this.mReader.peekLine();
    }

    protected String getNonEmptyLine() throws VCardException, IOException {
        String line;
        do {
            line = getLine();
            if (line == null) {
                throw new VCardException("Reached end of buffer.");
            }
        } while (line.trim().length() <= 0);
        return line;
    }

    private boolean parseOneVCard() throws VCardException, IOException {
        this.mCurrentEncoding = "8BIT";
        this.mCurrentCharset = "UTF-8";
        if (!readBeginVCard(true)) {
            return false;
        }
        Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
        while (it.hasNext()) {
            it.next().onEntryStarted();
        }
        parseItems();
        Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
        while (it2.hasNext()) {
            it2.next().onEntryEnded();
        }
        return true;
    }

    protected boolean readBeginVCard(boolean z) throws VCardException, IOException {
        while (true) {
            String line = getLine();
            if (line == null) {
                return false;
            }
            if (line.trim().length() > 0) {
                String[] strArrSplit = line.split(ProvinceUtils.SEGMENT_INNER_SEPARATOR, 2);
                if (strArrSplit.length == 2 && strArrSplit[0].trim().equalsIgnoreCase("BEGIN") && strArrSplit[1].trim().equalsIgnoreCase("VCARD")) {
                    return true;
                }
                if (!z) {
                    throw new VCardException("Expected String \"BEGIN:VCARD\" did not come (Instead, \"" + line + "\" came)");
                }
                if (!z) {
                    throw new VCardException("Reached where must not be reached.");
                }
            }
        }
    }

    protected void parseItems() throws VCardException, IOException {
        boolean item;
        try {
            item = parseItem();
        } catch (VCardInvalidCommentLineException unused) {
            Log.e(LOG_TAG, "Invalid line which looks like some comment was found. Ignored.");
            item = false;
        }
        while (!item) {
            try {
                item = parseItem();
            } catch (VCardInvalidCommentLineException unused2) {
                Log.e(LOG_TAG, "Invalid line which looks like some comment was found. Ignored.");
            }
        }
    }

    protected boolean parseItem() throws VCardException, IOException {
        this.mCurrentEncoding = "8BIT";
        VCardProperty vCardPropertyConstructPropertyData = constructPropertyData(getNonEmptyLine());
        String upperCase = vCardPropertyConstructPropertyData.getName().toUpperCase();
        String rawValue = vCardPropertyConstructPropertyData.getRawValue();
        if (upperCase.equals("BEGIN")) {
            if (rawValue.equalsIgnoreCase("VCARD")) {
                handleNest();
                return false;
            }
            throw new VCardException("Unknown BEGIN type: " + rawValue);
        }
        if (!upperCase.equals("END")) {
            parseItemInter(vCardPropertyConstructPropertyData, upperCase);
            return false;
        }
        if (rawValue.equalsIgnoreCase("VCARD")) {
            return true;
        }
        throw new VCardException("Unknown END type: " + rawValue);
    }

    private void parseItemInter(VCardProperty vCardProperty, String str) throws VCardException, IOException {
        String rawValue = vCardProperty.getRawValue();
        if (str.equals("AGENT")) {
            handleAgent(vCardProperty);
        } else {
            if (!isValidPropertyName(str)) {
                throw new VCardException("Unknown property name: \"" + str + "\"");
            }
            if (!str.equals("VERSION") || rawValue.equals(getVersionString())) {
                handlePropertyValue(vCardProperty, str);
                return;
            }
            throw new VCardVersionException("Incompatible version: " + rawValue + " != " + getVersionString());
        }
    }

    private void handleNest() throws VCardException, IOException {
        Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
        while (it.hasNext()) {
            it.next().onEntryStarted();
        }
        parseItems();
        Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
        while (it2.hasNext()) {
            it2.next().onEntryEnded();
        }
    }

    protected VCardProperty constructPropertyData(String str) throws VCardException {
        VCardProperty vCardProperty = new VCardProperty();
        int length = str.length();
        int i = 0;
        if (length <= 0 || str.charAt(0) != '#') {
            char c = 0;
            int i2 = 0;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2 && cCharAt == '\"') {
                            if ("2.1".equalsIgnoreCase(getVersionString())) {
                                Log.w(LOG_TAG, "Double-quoted params found in vCard 2.1. Silently allow it");
                            }
                            c = 1;
                        }
                    } else if (cCharAt == '\"') {
                        if ("2.1".equalsIgnoreCase(getVersionString())) {
                            Log.w(LOG_TAG, "Double-quoted params found in vCard 2.1. Silently allow it");
                        }
                        c = 2;
                    } else if (cCharAt == ';') {
                        handleParams(vCardProperty, str.substring(i2, i));
                        i2 = i + 1;
                    } else if (cCharAt == ':') {
                        handleParams(vCardProperty, str.substring(i2, i));
                        vCardProperty.setRawValue(i < length - 1 ? str.substring(i + 1) : "");
                        return vCardProperty;
                    }
                } else {
                    if (cCharAt == ':') {
                        vCardProperty.setName(str.substring(i2, i));
                        vCardProperty.setRawValue(i < length - 1 ? str.substring(i + 1) : "");
                        return vCardProperty;
                    }
                    if (cCharAt == '.') {
                        String strSubstring = str.substring(i2, i);
                        if (strSubstring.length() == 0) {
                            Log.w(LOG_TAG, "Empty group found. Ignoring.");
                        } else {
                            vCardProperty.addGroup(strSubstring);
                        }
                        i2 = i + 1;
                    } else if (cCharAt == ';') {
                        vCardProperty.setName(str.substring(i2, i));
                        i2 = i + 1;
                        c = 1;
                    }
                }
                i++;
            }
            throw new VCardInvalidLineException("Invalid line: \"" + str + "\"");
        }
        throw new VCardInvalidCommentLineException();
    }

    protected void handleParams(VCardProperty vCardProperty, String str) throws VCardException {
        String[] strArrSplit = str.split("=", 2);
        if (strArrSplit.length == 2) {
            String upperCase = strArrSplit[0].trim().toUpperCase();
            String strTrim = strArrSplit[1].trim();
            if (upperCase.equals("TYPE")) {
                handleType(vCardProperty, strTrim);
                return;
            }
            if (upperCase.equals("VALUE")) {
                handleValue(vCardProperty, strTrim);
                return;
            }
            if (upperCase.equals("ENCODING")) {
                handleEncoding(vCardProperty, strTrim.toUpperCase());
                return;
            }
            if (upperCase.equals("CHARSET")) {
                handleCharset(vCardProperty, strTrim);
                return;
            } else if (upperCase.equals("LANGUAGE")) {
                handleLanguage(vCardProperty, strTrim);
                return;
            } else {
                if (upperCase.startsWith("X-")) {
                    handleAnyParam(vCardProperty, upperCase, strTrim);
                    return;
                }
                throw new VCardException("Unknown type \"" + upperCase + "\"");
            }
        }
        handleParamWithoutName(vCardProperty, strArrSplit[0]);
    }

    protected void handleParamWithoutName(VCardProperty vCardProperty, String str) {
        handleType(vCardProperty, str);
    }

    protected void handleType(VCardProperty vCardProperty, String str) {
        if (!getKnownTypeSet().contains(str.toUpperCase()) && !str.startsWith("X-") && !this.mUnknownTypeSet.contains(str)) {
            this.mUnknownTypeSet.add(str);
            Log.w(LOG_TAG, String.format("TYPE unsupported by %s: ", Integer.valueOf(getVersion()), str));
        }
        vCardProperty.addParameter("TYPE", str);
    }

    protected void handleValue(VCardProperty vCardProperty, String str) {
        if (!getKnownValueSet().contains(str.toUpperCase()) && !str.startsWith("X-") && !this.mUnknownValueSet.contains(str)) {
            this.mUnknownValueSet.add(str);
            Log.w(LOG_TAG, String.format("The value unsupported by TYPE of %s: ", Integer.valueOf(getVersion()), str));
        }
        vCardProperty.addParameter("VALUE", str);
    }

    protected void handleEncoding(VCardProperty vCardProperty, String str) throws VCardException {
        if (getAvailableEncodingSet().contains(str) || str.startsWith("X-")) {
            vCardProperty.addParameter("ENCODING", str);
            this.mCurrentEncoding = str.toUpperCase();
            return;
        }
        throw new VCardException("Unknown encoding \"" + str + "\"");
    }

    protected void handleCharset(VCardProperty vCardProperty, String str) {
        this.mCurrentCharset = str;
        vCardProperty.addParameter("CHARSET", str);
    }

    protected void handleLanguage(VCardProperty vCardProperty, String str) throws VCardException {
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                if (!isAsciiLetter(str2.charAt(i))) {
                    throw new VCardException("Invalid Language: \"" + str + "\"");
                }
            }
            String str3 = strArrSplit[1];
            int length2 = str3.length();
            for (int i2 = 0; i2 < length2; i2++) {
                if (!isAsciiLetter(str3.charAt(i2))) {
                    throw new VCardException("Invalid Language: \"" + str + "\"");
                }
            }
            vCardProperty.addParameter("LANGUAGE", str);
            return;
        }
        throw new VCardException("Invalid Language: \"" + str + "\"");
    }

    protected void handleAnyParam(VCardProperty vCardProperty, String str, String str2) {
        vCardProperty.addParameter(str, str2);
    }

    public void handlePropertyValue(VCardProperty vCardProperty, String str) throws VCardException, IOException {
        String upperCase = vCardProperty.getName().toUpperCase();
        String rawValue = vCardProperty.getRawValue();
        Collection<String> parameters = vCardProperty.getParameters("CHARSET");
        StringBuilder sb = null;
        String next = parameters != null ? parameters.iterator().next() : null;
        if (TextUtils.isEmpty(next)) {
            next = "UTF-8";
        }
        if (upperCase.equals("ADR") || upperCase.equals("ORG") || upperCase.equals("N")) {
            handleAdrOrgN(vCardProperty, rawValue, "ISO-8859-1", next);
            return;
        }
        if (this.mCurrentEncoding.equals("QUOTED-PRINTABLE") || (upperCase.equals("FN") && vCardProperty.getParameters("ENCODING") == null && VCardUtils.appearsLikeAndroidVCardQuotedPrintable(rawValue))) {
            String quotedPrintablePart = getQuotedPrintablePart(rawValue);
            String quotedPrintable = VCardUtils.parseQuotedPrintable(quotedPrintablePart, false, "ISO-8859-1", next);
            vCardProperty.setRawValue(quotedPrintablePart);
            vCardProperty.setValues(quotedPrintable);
            Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
            while (it.hasNext()) {
                it.next().onPropertyCreated(vCardProperty);
            }
            return;
        }
        if (this.mCurrentEncoding.equals("BASE64") || this.mCurrentEncoding.equals("B")) {
            try {
                try {
                    vCardProperty.setByteValue(Base64.decode(getBase64(rawValue), 0));
                    Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPropertyCreated(vCardProperty);
                    }
                    return;
                } catch (IllegalArgumentException unused) {
                    throw new VCardException("Decode error on base64: " + rawValue);
                }
            } catch (OutOfMemoryError unused2) {
                Log.e(LOG_TAG, "OutOfMemoryError happened during parsing BASE64 data!");
                Iterator<VCardInterpreter> it3 = this.mInterpreterList.iterator();
                while (it3.hasNext()) {
                    it3.next().onPropertyCreated(vCardProperty);
                }
                return;
            }
        }
        if (!this.mCurrentEncoding.equals("7BIT") && !this.mCurrentEncoding.equals("8BIT") && !this.mCurrentEncoding.startsWith("X-")) {
            Log.w(LOG_TAG, String.format("The encoding \"%s\" is unsupported by vCard %s", this.mCurrentEncoding, getVersionString()));
        }
        if (getVersion() == 0) {
            while (true) {
                String strPeekLine = peekLine();
                if (strPeekLine == null || TextUtils.isEmpty(strPeekLine) || strPeekLine.charAt(0) != ' ' || "END:VCARD".contains(strPeekLine.toUpperCase())) {
                    break;
                }
                getLine();
                if (sb == null) {
                    sb = new StringBuilder();
                    sb.append(rawValue);
                }
                sb.append(strPeekLine.substring(1));
            }
            if (sb != null) {
                rawValue = sb.toString();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((next == null || TextUtils.isEmpty(next)) ? "" : maybeUnescapeText(VCardUtils.convertStringCharset(rawValue, "ISO-8859-1", next)));
        vCardProperty.setValues(arrayList);
        Iterator<VCardInterpreter> it4 = this.mInterpreterList.iterator();
        while (it4.hasNext()) {
            it4.next().onPropertyCreated(vCardProperty);
        }
    }

    private void handleAdrOrgN(VCardProperty vCardProperty, String str, String str2, String str3) throws VCardException, IOException {
        ArrayList arrayList = new ArrayList();
        if (this.mCurrentEncoding.equals("QUOTED-PRINTABLE")) {
            String quotedPrintablePart = getQuotedPrintablePart(str);
            vCardProperty.setRawValue(quotedPrintablePart);
            List<String> listConstructListFromValue = VCardUtils.constructListFromValue(quotedPrintablePart, getVersion());
            if (listConstructListFromValue != null) {
                Iterator<String> it = listConstructListFromValue.iterator();
                while (it.hasNext()) {
                    arrayList.add(VCardUtils.parseQuotedPrintable(it.next(), false, str2, str3));
                }
            }
        } else {
            List<String> listConstructListFromValue2 = VCardUtils.constructListFromValue(VCardUtils.convertStringCharset(getPotentialMultiline(str), str2, str3), getVersion());
            if (listConstructListFromValue2 != null) {
                arrayList.addAll(listConstructListFromValue2);
            }
        }
        vCardProperty.setValues(arrayList);
        Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
        while (it2.hasNext()) {
            it2.next().onPropertyCreated(vCardProperty);
        }
    }

    private String getQuotedPrintablePart(String str) throws VCardException, IOException {
        if (!str.trim().endsWith("=")) {
            return str;
        }
        int length = str.length() - 1;
        while (str.charAt(length) != '=') {
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, length + 1));
        sb.append("\r\n");
        while (true) {
            String line = getLine();
            if (line == null) {
                throw new VCardException("File ended during parsing a Quoted-Printable String");
            }
            if (line.trim().endsWith("=")) {
                int length2 = line.length() - 1;
                while (line.charAt(length2) != '=') {
                }
                sb.append(line.substring(0, length2 + 1));
                sb.append("\r\n");
            } else {
                sb.append(line);
                return sb.toString();
            }
        }
    }

    private String getPotentialMultiline(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        while (true) {
            String strPeekLine = peekLine();
            if (!TextUtils.isEmpty(strPeekLine) || (!TextUtils.isEmpty(strPeekLine) && getPropertyNameUpperCase(strPeekLine) != null)) {
                break;
            }
            getLine();
            sb.append(" ").append(strPeekLine);
        }
        return sb.toString();
    }

    protected String getBase64(String str) throws VCardException, IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        while (true) {
            String strPeekLine = peekLine();
            if (strPeekLine != null) {
                String propertyNameUpperCase = getPropertyNameUpperCase(strPeekLine);
                if (getKnownPropertyNameSet().contains(propertyNameUpperCase) || "X-ANDROID-CUSTOM".equals(propertyNameUpperCase)) {
                    Log.w(LOG_TAG, "Found a next property during parsing a BASE64 string, which must not contain semi-colon or colon. Treat the line as next property.");
                    Log.w(LOG_TAG, "Problematic line: " + strPeekLine.trim());
                } else {
                    getLine();
                    if (strPeekLine.length() != 0) {
                        sb.append(strPeekLine.trim());
                    } else {
                        return sb.toString();
                    }
                }
            } else {
                throw new VCardException("File ended during parsing BASE64 binary");
            }
        }
    }

    private String getPropertyNameUpperCase(String str) {
        int iIndexOf = str.indexOf(";");
        if (iIndexOf <= -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf(";");
        if (iIndexOf2 != -1) {
            iIndexOf = Math.min(iIndexOf, iIndexOf2);
        }
        return str.substring(0, iIndexOf).toUpperCase();
    }

    protected void handleAgent(VCardProperty vCardProperty) throws VCardException {
        if (!vCardProperty.getRawValue().toUpperCase().contains("BEGIN:VCARD")) {
            Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
            while (it.hasNext()) {
                it.next().onPropertyCreated(vCardProperty);
            }
            return;
        }
        throw new VCardAgentNotSupportedException("AGENT Property is not supported now.");
    }

    protected String maybeUnescapeCharacter(char c) {
        return unescapeCharacter(c);
    }

    protected Set<String> getKnownPropertyNameSet() {
        return VCardParser_V21.sKnownPropertyNameSet;
    }

    protected Set<String> getKnownTypeSet() {
        return VCardParser_V21.sKnownTypeSet;
    }

    protected Set<String> getKnownValueSet() {
        return VCardParser_V21.sKnownValueSet;
    }

    protected Set<String> getAvailableEncodingSet() {
        return VCardParser_V21.sAvailableEncoding;
    }

    protected String getCurrentCharset() {
        return this.mCurrentCharset;
    }

    public void addInterpreter(VCardInterpreter vCardInterpreter) {
        this.mInterpreterList.add(vCardInterpreter);
    }

    public void parse(InputStream inputStream) throws VCardException, IOException {
        Objects.requireNonNull(inputStream, "InputStream must not be null.");
        this.mReader = new CustomBufferedReader(new InputStreamReader(inputStream, this.mIntermediateCharset));
        Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
        while (it.hasNext()) {
            it.next().onVCardStarted();
        }
        while (true) {
            synchronized (this) {
                if (!this.mCanceled) {
                    if (!parseOneVCard()) {
                    }
                } else {
                    Log.i(LOG_TAG, "Cancel request has come. exitting parse operation.");
                }
            }
        }
        Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
        while (it2.hasNext()) {
            it2.next().onVCardEnded();
        }
    }

    public void parseOne(InputStream inputStream) throws VCardException, IOException {
        Objects.requireNonNull(inputStream, "InputStream must not be null.");
        this.mReader = new CustomBufferedReader(new InputStreamReader(inputStream, this.mIntermediateCharset));
        Iterator<VCardInterpreter> it = this.mInterpreterList.iterator();
        while (it.hasNext()) {
            it.next().onVCardStarted();
        }
        parseOneVCard();
        Iterator<VCardInterpreter> it2 = this.mInterpreterList.iterator();
        while (it2.hasNext()) {
            it2.next().onVCardEnded();
        }
    }

    public final synchronized void cancel() {
        Log.i(LOG_TAG, "ParserImpl received cancel operation.");
        this.mCanceled = true;
    }

    protected static final class CustomBufferedReader extends BufferedReader {
        private String mNextLine;
        private boolean mNextLineIsValid;
        private long mTime;

        public CustomBufferedReader(Reader reader) {
            super(reader);
        }

        @Override // java.io.BufferedReader
        public String readLine() throws IOException {
            if (this.mNextLineIsValid) {
                String str = this.mNextLine;
                this.mNextLine = null;
                this.mNextLineIsValid = false;
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String line = super.readLine();
            this.mTime += System.currentTimeMillis() - jCurrentTimeMillis;
            return line;
        }

        public String peekLine() throws IOException {
            if (!this.mNextLineIsValid) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String line = super.readLine();
                this.mTime += System.currentTimeMillis() - jCurrentTimeMillis;
                this.mNextLine = line;
                this.mNextLineIsValid = true;
            }
            return this.mNextLine;
        }

        public long getTotalmillisecond() {
            return this.mTime;
        }
    }
}
