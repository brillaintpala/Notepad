package com.zui.notes.share.vcard;

import android.telephony.PhoneNumberUtils;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import com.zui.notes.share.vcard.exception.VCardException;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes3.dex */
public class VCardUtils {
    private static final String LOG_TAG = "vCard";
    private static final Map<Integer, String> sKnownImPropNameMap_ItoS;
    private static final Map<String, Integer> sKnownPhoneTypeMap_StoI;
    private static final Map<Integer, String> sKnownPhoneTypesMap_ItoS;
    private static final Set<String> sMobilePhoneLabelSet;
    private static final Set<String> sPhoneTypesUnknownToContactsSet;
    private static final Set<Character> sUnAcceptableAsciiInV21WordSet = new HashSet(Arrays.asList('[', ']', '=', ':', '.', ',', ' '));
    private static final int[] sEscapeIndicatorsV30 = {58, 59, 44, 32};
    private static final int[] sEscapeIndicatorsV40 = {59, 58};

    static {
        HashMap map = new HashMap();
        sKnownPhoneTypesMap_ItoS = map;
        HashMap map2 = new HashMap();
        sKnownPhoneTypeMap_StoI = map2;
        map.put(9, "CAR");
        map2.put("CAR", 9);
        map.put(6, "PAGER");
        map2.put("PAGER", 6);
        map.put(11, "ISDN");
        map2.put("ISDN", 11);
        map2.put("HOME", 1);
        map2.put("WORK", 3);
        map2.put("CELL", 2);
        map2.put("OTHER", 7);
        map2.put("CALLBACK", 8);
        map2.put("COMPANY-MAIN", 10);
        map2.put("RADIO", 14);
        map2.put("TTY-TDD", 16);
        map2.put("ASSISTANT", 19);
        map2.put("VOICE", 7);
        HashSet hashSet = new HashSet();
        sPhoneTypesUnknownToContactsSet = hashSet;
        hashSet.add("MODEM");
        hashSet.add("MSG");
        hashSet.add("BBS");
        hashSet.add("VIDEO");
        HashMap map3 = new HashMap();
        sKnownImPropNameMap_ItoS = map3;
        map3.put(0, "X-AIM");
        map3.put(1, "X-MSN");
        map3.put(2, "X-YAHOO");
        map3.put(3, "X-SKYPE-USERNAME");
        map3.put(5, "X-GOOGLE-TALK");
        map3.put(6, "X-ICQ");
        map3.put(7, "X-JABBER");
        map3.put(4, "X-QQ");
        map3.put(8, "X-NETMEETING");
        sMobilePhoneLabelSet = new HashSet(Arrays.asList("MOBILE", "携帯電話", "携帯", "ケイタイ", "ｹｲﾀｲ"));
    }

    private VCardUtils() {
    }

    public static String getPhoneTypeString(Integer num) {
        return sKnownPhoneTypesMap_ItoS.get(num);
    }

    public static Object getPhoneTypeFromStrings(Collection<String> collection, String str) {
        boolean z;
        if (str == null) {
            str = "";
        }
        int iIntValue = -1;
        String str2 = null;
        boolean z2 = false;
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            z = false;
            boolean z3 = false;
            while (it.hasNext()) {
                String next = it.next();
                if (next != null) {
                    String upperCase = next.toUpperCase();
                    if (upperCase.equals("PREF")) {
                        z3 = true;
                    } else if (upperCase.equals("FAX")) {
                        z = true;
                    } else {
                        if (upperCase.startsWith("X-") && iIntValue < 0) {
                            next = next.substring(2);
                        }
                        if (next.length() != 0) {
                            Integer num = sKnownPhoneTypeMap_StoI.get(next.toUpperCase());
                            if (num != null) {
                                int iIntValue2 = num.intValue();
                                int iIndexOf = str.indexOf("@");
                                if ((iIntValue2 == 6 && iIndexOf > 0 && iIndexOf < str.length() - 1) || iIntValue < 0 || iIntValue == 0 || iIntValue == 7) {
                                    iIntValue = num.intValue();
                                }
                            } else if (iIntValue < 0) {
                                iIntValue = 0;
                                str2 = next;
                            }
                        }
                    }
                }
            }
            z2 = z3;
        } else {
            z = false;
        }
        if (iIntValue < 0) {
            iIntValue = z2 ? 12 : 1;
        }
        if (z) {
            if (iIntValue == 1) {
                iIntValue = 5;
            } else if (iIntValue == 3) {
                iIntValue = 4;
            } else if (iIntValue == 7) {
                iIntValue = 13;
            }
        }
        return iIntValue == 0 ? str2 : Integer.valueOf(iIntValue);
    }

    public static boolean isMobilePhoneLabel(String str) {
        return "_AUTO_CELL".equals(str) || sMobilePhoneLabelSet.contains(str);
    }

    public static boolean isValidInV21ButUnknownToContactsPhoteType(String str) {
        return sPhoneTypesUnknownToContactsSet.contains(str);
    }

    public static String getPropertyNameForIm(int i) {
        return sKnownImPropNameMap_ItoS.get(Integer.valueOf(i));
    }

    public static String[] sortNameElements(int i, String str, String str2, String str3) {
        String[] strArr = new String[3];
        int nameOrderType = VCardConfig.getNameOrderType(i);
        if (nameOrderType == 4) {
            strArr[0] = str2;
            strArr[1] = str3;
            strArr[2] = str;
        } else if (nameOrderType != 8) {
            strArr[0] = str3;
            strArr[1] = str2;
            strArr[2] = str;
        } else if (containsOnlyPrintableAscii(str) && containsOnlyPrintableAscii(str3)) {
            strArr[0] = str3;
            strArr[1] = str2;
            strArr[2] = str;
        } else {
            strArr[0] = str;
            strArr[1] = str2;
            strArr[2] = str3;
        }
        return strArr;
    }

    public static int getPhoneNumberFormat(int i) {
        return VCardConfig.isJapaneseDevice(i) ? 2 : 1;
    }

    public static String constructNameFromElements(int i, String str, String str2, String str3) {
        return constructNameFromElements(i, str, str2, str3, null, null);
    }

    public static String constructNameFromElements(int i, String str, String str2, String str3, String str4, String str5) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        String[] strArrSortNameElements = sortNameElements(i, str, str2, str3);
        if (TextUtils.isEmpty(str4)) {
            z = true;
        } else {
            sb.append(str4);
            z = false;
        }
        for (String str6 : strArrSortNameElements) {
            if (!TextUtils.isEmpty(str6)) {
                if (z) {
                    z = false;
                } else {
                    sb.append(' ');
                }
                sb.append(str6);
            }
        }
        if (!TextUtils.isEmpty(str5)) {
            if (!z) {
                sb.append(' ');
            }
            sb.append(str5);
        }
        return sb.toString();
    }

    public static List<String> constructListFromValue(String str, int i) {
        String strUnescapeCharacter;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return arrayList;
        }
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' && i2 < length - 1) {
                int i3 = i2 + 1;
                char cCharAt2 = str.charAt(i3);
                if (VCardConfig.isVersion40(i)) {
                    strUnescapeCharacter = VCardParserImpl_V40.unescapeCharacter(cCharAt2);
                } else if (VCardConfig.isVersion30(i)) {
                    strUnescapeCharacter = VCardParserImpl_V30.unescapeCharacter(cCharAt2);
                } else {
                    if (!VCardConfig.isVersion21(i)) {
                        Log.w(LOG_TAG, "Unknown vCard type");
                    }
                    strUnescapeCharacter = VCardParserImpl_V21.unescapeCharacter(cCharAt2);
                }
                if (strUnescapeCharacter != null) {
                    sb.append(strUnescapeCharacter);
                    i2 = i3;
                } else {
                    sb.append(cCharAt);
                }
            } else if (cCharAt == ';') {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static boolean containsOnlyPrintableAscii(String... strArr) {
        if (strArr == null) {
            return true;
        }
        return containsOnlyPrintableAscii(Arrays.asList(strArr));
    }

    public static boolean containsOnlyPrintableAscii(Collection<String> collection) {
        if (collection == null) {
            return true;
        }
        for (String str : collection) {
            if (!TextUtils.isEmpty(str) && !TextUtilsPort.isPrintableAsciiOnly(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsOnlyNonCrLfPrintableAscii(String... strArr) {
        if (strArr == null) {
            return true;
        }
        return containsOnlyNonCrLfPrintableAscii(Arrays.asList(strArr));
    }

    public static boolean containsOnlyNonCrLfPrintableAscii(Collection<String> collection) {
        if (collection == null) {
            return true;
        }
        for (String str : collection) {
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                for (int iOffsetByCodePoints = 0; iOffsetByCodePoints < length; iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1)) {
                    int iCodePointAt = str.codePointAt(iOffsetByCodePoints);
                    if (32 > iCodePointAt || iCodePointAt > 126) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean containsOnlyAlphaDigitHyphen(String... strArr) {
        if (strArr == null) {
            return true;
        }
        return containsOnlyAlphaDigitHyphen(Arrays.asList(strArr));
    }

    public static boolean containsOnlyAlphaDigitHyphen(Collection<String> collection) {
        if (collection == null) {
            return true;
        }
        for (String str : collection) {
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                for (int iOffsetByCodePoints = 0; iOffsetByCodePoints < length; iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1)) {
                    int iCodePointAt = str.codePointAt(iOffsetByCodePoints);
                    if ((97 > iCodePointAt || iCodePointAt >= 123) && ((65 > iCodePointAt || iCodePointAt >= 91) && ((48 > iCodePointAt || iCodePointAt >= 58) && iCodePointAt != 45))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean containsOnlyWhiteSpaces(String... strArr) {
        if (strArr == null) {
            return true;
        }
        return containsOnlyWhiteSpaces(Arrays.asList(strArr));
    }

    public static boolean containsOnlyWhiteSpaces(Collection<String> collection) {
        if (collection == null) {
            return true;
        }
        for (String str : collection) {
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                for (int iOffsetByCodePoints = 0; iOffsetByCodePoints < length; iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1)) {
                    if (!Character.isWhitespace(str.codePointAt(iOffsetByCodePoints))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean isV21Word(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        int length = str.length();
        int iOffsetByCodePoints = 0;
        while (iOffsetByCodePoints < length) {
            int iCodePointAt = str.codePointAt(iOffsetByCodePoints);
            if (32 > iCodePointAt || iCodePointAt > 126 || sUnAcceptableAsciiInV21WordSet.contains(Character.valueOf((char) iCodePointAt))) {
                return false;
            }
            iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        }
        return true;
    }

    public static String toStringAsV30ParamValue(String str) {
        return toStringAsParamValue(str, sEscapeIndicatorsV30);
    }

    public static String toStringAsV40ParamValue(String str) {
        return toStringAsParamValue(str, sEscapeIndicatorsV40);
    }

    private static String toStringAsParamValue(String str, int[] iArr) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int iOffsetByCodePoints = 0; iOffsetByCodePoints < length; iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1)) {
            int iCodePointAt = str.codePointAt(iOffsetByCodePoints);
            if (iCodePointAt >= 32 && iCodePointAt != 34) {
                sb.appendCodePoint(iCodePointAt);
                for (int i : iArr) {
                    if (iCodePointAt == i) {
                        z = true;
                        break;
                    }
                }
            }
        }
        String string = sb.toString();
        if (string.isEmpty() || containsOnlyWhiteSpaces(string)) {
            return "";
        }
        return z ? Typography.quote + string + Typography.quote : string;
    }

    public static String toHalfWidthString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int iOffsetByCodePoints = 0;
        while (iOffsetByCodePoints < length) {
            char cCharAt = str.charAt(iOffsetByCodePoints);
            String strTryGetHalfWidthText = JapaneseUtils.tryGetHalfWidthText(cCharAt);
            if (strTryGetHalfWidthText != null) {
                sb.append(strTryGetHalfWidthText);
            } else {
                sb.append(cCharAt);
            }
            iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        }
        return sb.toString();
    }

    public static String guessImageType(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70) {
            return "GIF";
        }
        if (bArr.length >= 4 && bArr[0] == -119 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71) {
            return "PNG";
        }
        if (bArr.length >= 2 && bArr[0] == -1 && bArr[1] == -40) {
            return "JPEG";
        }
        return null;
    }

    public static boolean areAllEmpty(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean appearsLikeAndroidVCardQuotedPrintable(String str) {
        int length = str.length() % 3;
        if (str.length() < 2 || !(length == 1 || length == 0)) {
            return false;
        }
        for (int i = 0; i < str.length(); i += 3) {
            if (str.charAt(i) != '=') {
                return false;
            }
        }
        return true;
    }

    public static String parseQuotedPrintable(String str, boolean z, String str2, String str3) {
        String[] strArrSplit;
        byte[] bytes;
        int i;
        char cCharAt;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 == '=' && i2 < length - 1 && ((cCharAt = str.charAt((i = i2 + 1))) == ' ' || cCharAt == '\t')) {
                sb.append(cCharAt);
                i2 = i;
            } else {
                sb.append(cCharAt2);
            }
            i2++;
        }
        String string = sb.toString();
        if (z) {
            strArrSplit = string.split("\r\n");
        } else {
            StringBuilder sb2 = new StringBuilder();
            int length2 = string.length();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < length2) {
                char cCharAt3 = string.charAt(i3);
                if (cCharAt3 == '\n') {
                    arrayList.add(sb2.toString());
                    sb2 = new StringBuilder();
                } else if (cCharAt3 == '\r') {
                    arrayList.add(sb2.toString());
                    sb2 = new StringBuilder();
                    if (i3 < length2 - 1) {
                        int i4 = i3 + 1;
                        if (string.charAt(i4) == '\n') {
                            i3 = i4;
                        }
                    }
                } else {
                    sb2.append(cCharAt3);
                }
                i3++;
            }
            String string2 = sb2.toString();
            if (string2.length() > 0) {
                arrayList.add(string2);
            }
            strArrSplit = (String[]) arrayList.toArray(new String[0]);
        }
        StringBuilder sb3 = new StringBuilder();
        for (String strSubstring : strArrSplit) {
            if (strSubstring.endsWith("=")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
            sb3.append(strSubstring);
        }
        String string3 = sb3.toString();
        if (TextUtils.isEmpty(string3)) {
            Log.w(LOG_TAG, "Given raw string is empty.");
        }
        try {
            bytes = string3.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            Log.w(LOG_TAG, "Failed to decode: " + str2);
            bytes = string3.getBytes();
        }
        try {
            bytes = QuotedPrintableCodecPort.decodeQuotedPrintable(bytes);
        } catch (DecoderException unused2) {
            Log.e(LOG_TAG, "DecoderException is thrown.");
        }
        try {
            return new String(bytes, str3);
        } catch (UnsupportedEncodingException unused3) {
            Log.e(LOG_TAG, "Failed to encode: charset=" + str3);
            return new String(bytes);
        }
    }

    public static VCardParser getAppropriateParser(int i) throws VCardException {
        if (VCardConfig.isVersion21(i)) {
            return new VCardParser_V21();
        }
        if (VCardConfig.isVersion30(i)) {
            return new VCardParser_V30();
        }
        if (VCardConfig.isVersion40(i)) {
            return new VCardParser_V40();
        }
        throw new VCardException("Version is not specified");
    }

    public static String convertStringCharset(String str, String str2, String str3) {
        if (str2.equalsIgnoreCase(str3)) {
            return str;
        }
        ByteBuffer byteBufferEncode = Charset.forName(str2).encode(str);
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        try {
            return new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            Log.e(LOG_TAG, "Failed to encode: charset=" + str3);
            return null;
        }
    }

    private static class DecoderException extends Exception {
        public DecoderException(String str) {
            super(str);
        }
    }

    private static class QuotedPrintableCodecPort {
        private QuotedPrintableCodecPort() {
        }

        public static byte[] decodeQuotedPrintable(byte[] bArr) throws DecoderException {
            if (bArr == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            while (i < bArr.length) {
                byte b = bArr[i];
                if (b == 61) {
                    int i2 = i + 1;
                    try {
                        int iDigit = Character.digit((char) bArr[i2], 16);
                        i = i2 + 1;
                        int iDigit2 = Character.digit((char) bArr[i], 16);
                        if (iDigit == -1 || iDigit2 == -1) {
                            throw new DecoderException("Invalid quoted-printable encoding");
                        }
                        byteArrayOutputStream.write((char) ((iDigit << 4) + iDigit2));
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new DecoderException("Invalid quoted-printable encoding");
                    }
                } else {
                    byteArrayOutputStream.write(b);
                }
                i++;
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class PhoneNumberUtilsPort {
        public static String formatNumber(String str, int i) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            PhoneNumberUtils.formatNumber(spannableStringBuilder, i);
            return spannableStringBuilder.toString();
        }
    }

    public static class TextUtilsPort {
        public static boolean isPrintableAscii(char c) {
            return (' ' <= c && c <= '~') || c == '\r' || c == '\n';
        }

        public static boolean isPrintableAsciiOnly(CharSequence charSequence) {
            int length = charSequence.length();
            for (int i = 0; i < length; i++) {
                if (!isPrintableAscii(charSequence.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    }
}
