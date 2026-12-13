package com.zui.notes.main.common.share.vcard;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class VCardBuilder {
    public static final int DEFAULT_EMAIL_TYPE = 3;
    public static final int DEFAULT_PHONE_TYPE = 1;
    public static final int DEFAULT_POSTAL_TYPE = 1;
    private static final String LOG_TAG = "vCard";
    private static final String SHIFT_JIS = "SHIFT_JIS";
    private static final String VCARD_DATA_PUBLIC = "PUBLIC";
    private static final String VCARD_DATA_SEPARATOR = ":";
    private static final String VCARD_DATA_VCARD = "VCARD";
    public static final String VCARD_END_OF_LINE = "\r\n";
    private static final String VCARD_ITEM_SEPARATOR = ";";
    private static final String VCARD_PARAM_ENCODING_BASE64_AS_B = "ENCODING=B";
    private static final String VCARD_PARAM_ENCODING_BASE64_V21 = "ENCODING=BASE64";
    private static final String VCARD_PARAM_ENCODING_QP = "ENCODING=QUOTED-PRINTABLE";
    private static final String VCARD_PARAM_EQUAL = "=";
    private static final String VCARD_PARAM_SEPARATOR = ";";
    private static final String VCARD_WS = " ";
    private static final Set<String> sAllowedAndroidPropertySet = Collections.unmodifiableSet(new HashSet(Arrays.asList("vnd.android.cursor.item/nickname", "vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/relation")));
    private static final Map<Integer, Integer> sPostalTypePriorityMap;
    private final boolean mAppendTypeParamName;
    private StringBuilder mBuilder;
    private final String mCharset;
    private boolean mEndAppended;
    private final boolean mIsDoCoMo;
    private final boolean mIsJapaneseMobilePhone;
    private final boolean mIsV30OrV40;
    private final boolean mNeedsToConvertPhoneticString;
    private final boolean mOnlyOneNoteFieldIsAvailable;
    private final boolean mRefrainsQPToNameProperties;
    private final boolean mShouldAppendCharsetParam;
    private final boolean mShouldUseQuotedPrintable;
    private final boolean mUsesAndroidProperty;
    private final boolean mUsesDefactProperty;
    private final String mVCardCharsetParameter;
    private final int mVCardType;

    static {
        HashMap map = new HashMap();
        sPostalTypePriorityMap = map;
        map.put(1, 0);
        map.put(2, 1);
        map.put(3, 2);
        map.put(0, 3);
    }

    public VCardBuilder(int i) {
        this(i, null);
    }

    public VCardBuilder(int i, String str) {
        this.mVCardType = i;
        if (VCardConfig.isVersion40(i)) {
            Log.w(LOG_TAG, "Should not use vCard 4.0 when building vCard. It is not officially published yet.");
        }
        boolean z = true;
        this.mIsV30OrV40 = VCardConfig.isVersion30(i) || VCardConfig.isVersion40(i);
        this.mShouldUseQuotedPrintable = VCardConfig.shouldUseQuotedPrintable(i);
        this.mIsDoCoMo = VCardConfig.isDoCoMo(i);
        this.mIsJapaneseMobilePhone = VCardConfig.needsToConvertPhoneticString(i);
        this.mOnlyOneNoteFieldIsAvailable = VCardConfig.onlyOneNoteFieldIsAvailable(i);
        this.mUsesAndroidProperty = VCardConfig.usesAndroidSpecificProperty(i);
        this.mUsesDefactProperty = VCardConfig.usesDefactProperty(i);
        this.mRefrainsQPToNameProperties = VCardConfig.shouldRefrainQPToNameProperties(i);
        this.mAppendTypeParamName = VCardConfig.appendTypeParamName(i);
        this.mNeedsToConvertPhoneticString = VCardConfig.needsToConvertPhoneticString(i);
        if (VCardConfig.isVersion30(i) && "UTF-8".equalsIgnoreCase(str)) {
            z = false;
        }
        this.mShouldAppendCharsetParam = z;
        if (VCardConfig.isDoCoMo(i)) {
            if (!SHIFT_JIS.equalsIgnoreCase(str) && TextUtils.isEmpty(str)) {
                this.mCharset = SHIFT_JIS;
            } else {
                this.mCharset = str;
            }
            this.mVCardCharsetParameter = "CHARSET=SHIFT_JIS";
        } else if (TextUtils.isEmpty(str)) {
            Log.i(LOG_TAG, "Use the charset \"UTF-8\" for export.");
            this.mCharset = "UTF-8";
            this.mVCardCharsetParameter = "CHARSET=UTF-8";
        } else {
            this.mCharset = str;
            this.mVCardCharsetParameter = "CHARSET=" + str;
        }
        clear();
    }

    public void clear() {
        this.mBuilder = new StringBuilder();
        this.mEndAppended = false;
        appendLine("BEGIN", VCARD_DATA_VCARD);
        if (VCardConfig.isVersion40(this.mVCardType)) {
            appendLine("VERSION", "4.0");
        } else {
            if (VCardConfig.isVersion30(this.mVCardType)) {
                appendLine("VERSION", "3.0");
                return;
            }
            if (!VCardConfig.isVersion21(this.mVCardType)) {
                Log.w(LOG_TAG, "Unknown vCard version detected.");
            }
            appendLine("VERSION", "2.1");
        }
    }

    private boolean containsNonEmptyName(ContentValues contentValues) {
        return (TextUtils.isEmpty(contentValues.getAsString("data3")) && TextUtils.isEmpty(contentValues.getAsString("data5")) && TextUtils.isEmpty(contentValues.getAsString("data2")) && TextUtils.isEmpty(contentValues.getAsString("data4")) && TextUtils.isEmpty(contentValues.getAsString("data6")) && TextUtils.isEmpty(contentValues.getAsString("data9")) && TextUtils.isEmpty(contentValues.getAsString("data8")) && TextUtils.isEmpty(contentValues.getAsString("data7")) && TextUtils.isEmpty(contentValues.getAsString("data1"))) ? false : true;
    }

    private ContentValues getPrimaryContentValueWithStructuredName(List<ContentValues> list) {
        ContentValues contentValues = null;
        ContentValues contentValues2 = null;
        for (ContentValues contentValues3 : list) {
            if (contentValues3 != null) {
                Integer asInteger = contentValues3.getAsInteger("is_super_primary");
                if (asInteger != null && asInteger.intValue() > 0) {
                    contentValues = contentValues3;
                    break;
                }
                if (contentValues == null) {
                    Integer asInteger2 = contentValues3.getAsInteger("is_primary");
                    if (asInteger2 != null && asInteger2.intValue() > 0 && containsNonEmptyName(contentValues3)) {
                        contentValues = contentValues3;
                    } else if (contentValues2 == null && containsNonEmptyName(contentValues3)) {
                        contentValues2 = contentValues3;
                    }
                }
            }
        }
        if (contentValues != null) {
            return contentValues;
        }
        return contentValues2 != null ? contentValues2 : new ContentValues();
    }

    private VCardBuilder appendNamePropertiesV40(List<ContentValues> list) {
        String str;
        if (this.mIsDoCoMo || this.mNeedsToConvertPhoneticString) {
            Log.w(LOG_TAG, "Invalid flag is used in vCard 4.0 construction. Ignored.");
        }
        if (list != null && !list.isEmpty()) {
            ContentValues primaryContentValueWithStructuredName = getPrimaryContentValueWithStructuredName(list);
            String asString = primaryContentValueWithStructuredName.getAsString("data3");
            String asString2 = primaryContentValueWithStructuredName.getAsString("data5");
            String asString3 = primaryContentValueWithStructuredName.getAsString("data2");
            String asString4 = primaryContentValueWithStructuredName.getAsString("data4");
            String asString5 = primaryContentValueWithStructuredName.getAsString("data6");
            String asString6 = primaryContentValueWithStructuredName.getAsString("data1");
            if (!TextUtils.isEmpty(asString) || !TextUtils.isEmpty(asString3) || !TextUtils.isEmpty(asString2) || !TextUtils.isEmpty(asString4) || !TextUtils.isEmpty(asString5)) {
                str = asString;
            } else {
                if (TextUtils.isEmpty(asString6)) {
                    appendLine("FN", "");
                    return this;
                }
                str = asString6;
            }
            String asString7 = primaryContentValueWithStructuredName.getAsString("data9");
            String asString8 = primaryContentValueWithStructuredName.getAsString("data8");
            String asString9 = primaryContentValueWithStructuredName.getAsString("data7");
            String strEscapeCharacters = escapeCharacters(str);
            String strEscapeCharacters2 = escapeCharacters(asString3);
            String strEscapeCharacters3 = escapeCharacters(asString2);
            String strEscapeCharacters4 = escapeCharacters(asString4);
            String strEscapeCharacters5 = escapeCharacters(asString5);
            this.mBuilder.append("N");
            if (!TextUtils.isEmpty(asString7) || !TextUtils.isEmpty(asString8) || !TextUtils.isEmpty(asString9)) {
                this.mBuilder.append(";");
                this.mBuilder.append("SORT-AS=").append(VCardUtils.toStringAsV40ParamValue(escapeCharacters(asString7) + ';' + escapeCharacters(asString9) + ';' + escapeCharacters(asString8)));
            }
            this.mBuilder.append(":");
            this.mBuilder.append(strEscapeCharacters);
            this.mBuilder.append(";");
            this.mBuilder.append(strEscapeCharacters2);
            this.mBuilder.append(";");
            this.mBuilder.append(strEscapeCharacters3);
            this.mBuilder.append(";");
            this.mBuilder.append(strEscapeCharacters4);
            this.mBuilder.append(";");
            this.mBuilder.append(strEscapeCharacters5);
            this.mBuilder.append("\r\n");
            if (TextUtils.isEmpty(asString6)) {
                Log.w(LOG_TAG, "DISPLAY_NAME is empty.");
                appendLine("FN", escapeCharacters(VCardUtils.constructNameFromElements(VCardConfig.getNameOrderType(this.mVCardType), str, asString2, asString3, asString4, asString5)));
            } else {
                String strEscapeCharacters6 = escapeCharacters(asString6);
                this.mBuilder.append("FN");
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters6);
                this.mBuilder.append("\r\n");
            }
            appendPhoneticNameFields(primaryContentValueWithStructuredName);
            return this;
        }
        appendLine("FN", "");
        return this;
    }

    public VCardBuilder appendNameProperties(List<ContentValues> list) {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        String strEscapeCharacters4;
        String strEscapeCharacters5;
        String str;
        if (VCardConfig.isVersion40(this.mVCardType)) {
            return appendNamePropertiesV40(list);
        }
        if (list == null || list.isEmpty()) {
            if (VCardConfig.isVersion30(this.mVCardType)) {
                appendLine("N", "");
                appendLine("FN", "");
            } else if (this.mIsDoCoMo) {
                appendLine("N", "");
            }
            return this;
        }
        ContentValues primaryContentValueWithStructuredName = getPrimaryContentValueWithStructuredName(list);
        String asString = primaryContentValueWithStructuredName.getAsString("data3");
        String asString2 = primaryContentValueWithStructuredName.getAsString("data5");
        String asString3 = primaryContentValueWithStructuredName.getAsString("data2");
        String asString4 = primaryContentValueWithStructuredName.getAsString("data4");
        String asString5 = primaryContentValueWithStructuredName.getAsString("data6");
        String asString6 = primaryContentValueWithStructuredName.getAsString("data1");
        if (!TextUtils.isEmpty(asString) || !TextUtils.isEmpty(asString3)) {
            boolean z = false;
            boolean zShouldAppendCharsetParam = shouldAppendCharsetParam(asString, asString3, asString2, asString4, asString5);
            boolean z2 = (this.mRefrainsQPToNameProperties || (VCardUtils.containsOnlyNonCrLfPrintableAscii(asString) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString4) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString5))) ? false : true;
            if (TextUtils.isEmpty(asString6)) {
                asString6 = VCardUtils.constructNameFromElements(VCardConfig.getNameOrderType(this.mVCardType), asString, asString2, asString3, asString4, asString5);
            }
            boolean zShouldAppendCharsetParam2 = shouldAppendCharsetParam(asString6);
            if (!this.mRefrainsQPToNameProperties && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString6)) {
                z = true;
            }
            if (z2) {
                strEscapeCharacters = encodeQuotedPrintable(asString);
                strEscapeCharacters2 = encodeQuotedPrintable(asString3);
                strEscapeCharacters3 = encodeQuotedPrintable(asString2);
                strEscapeCharacters4 = encodeQuotedPrintable(asString4);
                strEscapeCharacters5 = encodeQuotedPrintable(asString5);
            } else {
                strEscapeCharacters = escapeCharacters(asString);
                strEscapeCharacters2 = escapeCharacters(asString3);
                strEscapeCharacters3 = escapeCharacters(asString2);
                strEscapeCharacters4 = escapeCharacters(asString4);
                strEscapeCharacters5 = escapeCharacters(asString5);
            }
            String strEncodeQuotedPrintable = z ? encodeQuotedPrintable(asString6) : escapeCharacters(asString6);
            this.mBuilder.append("N");
            if (this.mIsDoCoMo) {
                if (zShouldAppendCharsetParam) {
                    this.mBuilder.append(":");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z2) {
                    str = ";";
                    this.mBuilder.append(str);
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                } else {
                    str = ";";
                }
                this.mBuilder.append(":");
                this.mBuilder.append(asString6);
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
            } else {
                str = ";";
                if (zShouldAppendCharsetParam) {
                    this.mBuilder.append(":");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z2) {
                    this.mBuilder.append(str);
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters);
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters2);
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters3);
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters4);
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters5);
            }
            this.mBuilder.append("\r\n");
            this.mBuilder.append("FN");
            if (zShouldAppendCharsetParam2) {
                this.mBuilder.append(":");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z) {
                this.mBuilder.append(str);
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(":");
            this.mBuilder.append(strEncodeQuotedPrintable);
            this.mBuilder.append("\r\n");
        } else if (!TextUtils.isEmpty(asString6)) {
            buildSinglePartNameField("N", asString6);
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append("\r\n");
            buildSinglePartNameField("FN", asString6);
            this.mBuilder.append("\r\n");
        } else if (VCardConfig.isVersion30(this.mVCardType)) {
            appendLine("N", "");
            appendLine("FN", "");
        } else if (this.mIsDoCoMo) {
            appendLine("N", "");
        }
        appendPhoneticNameFields(primaryContentValueWithStructuredName);
        return this;
    }

    private void buildSinglePartNameField(String str, String str2) {
        String strEscapeCharacters;
        boolean z = (this.mRefrainsQPToNameProperties || VCardUtils.containsOnlyNonCrLfPrintableAscii(str2)) ? false : true;
        if (z) {
            strEscapeCharacters = encodeQuotedPrintable(str2);
        } else {
            strEscapeCharacters = escapeCharacters(str2);
        }
        this.mBuilder.append(str);
        if (shouldAppendCharsetParam(str2)) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(":");
        this.mBuilder.append(strEscapeCharacters);
    }

    private void appendPhoneticNameFields(ContentValues contentValues) {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        String strEscapeCharacters4;
        String strEncodeQuotedPrintable;
        String strEncodeQuotedPrintable2;
        boolean z;
        String asString = contentValues.getAsString("data9");
        String asString2 = contentValues.getAsString("data8");
        String asString3 = contentValues.getAsString("data7");
        if (this.mNeedsToConvertPhoneticString) {
            asString = VCardUtils.toHalfWidthString(asString);
            asString2 = VCardUtils.toHalfWidthString(asString2);
            asString3 = VCardUtils.toHalfWidthString(asString3);
        }
        if (TextUtils.isEmpty(asString) && TextUtils.isEmpty(asString2) && TextUtils.isEmpty(asString3)) {
            if (this.mIsDoCoMo) {
                this.mBuilder.append("SOUND");
                this.mBuilder.append(":");
                this.mBuilder.append("X-IRMC-N");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append(":");
                this.mBuilder.append("\r\n");
                return;
            }
            return;
        }
        if (!VCardConfig.isVersion40(this.mVCardType)) {
            if (VCardConfig.isVersion30(this.mVCardType)) {
                String strConstructNameFromElements = VCardUtils.constructNameFromElements(this.mVCardType, asString, asString2, asString3);
                this.mBuilder.append("SORT-STRING");
                if (VCardConfig.isVersion30(this.mVCardType) && shouldAppendCharsetParam(strConstructNameFromElements)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                this.mBuilder.append(":");
                this.mBuilder.append(escapeCharacters(strConstructNameFromElements));
                this.mBuilder.append("\r\n");
            } else if (this.mIsJapaneseMobilePhone) {
                this.mBuilder.append("SOUND");
                this.mBuilder.append(";");
                this.mBuilder.append("X-IRMC-N");
                String strEscapeCharacters5 = "";
                if (!this.mRefrainsQPToNameProperties && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3)) {
                    strEscapeCharacters4 = encodeQuotedPrintable(asString);
                    strEncodeQuotedPrintable2 = encodeQuotedPrintable(asString2);
                    strEncodeQuotedPrintable = encodeQuotedPrintable(asString3);
                } else {
                    strEscapeCharacters4 = (asString == null || TextUtils.isEmpty(asString)) ? "" : escapeCharacters(asString);
                    String strEscapeCharacters6 = (asString2 == null || TextUtils.isEmpty(asString2)) ? "" : escapeCharacters(asString2);
                    if (asString3 != null && !TextUtils.isEmpty(asString3)) {
                        strEscapeCharacters5 = escapeCharacters(asString3);
                    }
                    String str = strEscapeCharacters6;
                    strEncodeQuotedPrintable = strEscapeCharacters5;
                    strEncodeQuotedPrintable2 = str;
                }
                if (shouldAppendCharsetParam(strEscapeCharacters4, strEncodeQuotedPrintable2, strEncodeQuotedPrintable)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                this.mBuilder.append(":");
                if (TextUtils.isEmpty(strEscapeCharacters4)) {
                    z = true;
                } else {
                    this.mBuilder.append(strEscapeCharacters4);
                    z = false;
                }
                if (!TextUtils.isEmpty(strEncodeQuotedPrintable2)) {
                    if (z) {
                        z = false;
                    } else {
                        this.mBuilder.append(' ');
                    }
                    this.mBuilder.append(strEncodeQuotedPrintable2);
                }
                if (!TextUtils.isEmpty(strEncodeQuotedPrintable)) {
                    if (!z) {
                        this.mBuilder.append(' ');
                    }
                    this.mBuilder.append(strEncodeQuotedPrintable);
                }
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append("\r\n");
            }
        }
        if (this.mUsesDefactProperty) {
            if (asString3 != null && !TextUtils.isEmpty(asString3)) {
                boolean z2 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3);
                if (z2) {
                    strEscapeCharacters3 = encodeQuotedPrintable(asString3);
                } else {
                    strEscapeCharacters3 = escapeCharacters(asString3);
                }
                this.mBuilder.append("X-PHONETIC-FIRST-NAME");
                if (shouldAppendCharsetParam(asString3)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z2) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters3);
                this.mBuilder.append("\r\n");
            }
            if (asString2 != null && !TextUtils.isEmpty(asString2)) {
                boolean z3 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2);
                if (z3) {
                    strEscapeCharacters2 = encodeQuotedPrintable(asString2);
                } else {
                    strEscapeCharacters2 = escapeCharacters(asString2);
                }
                this.mBuilder.append("X-PHONETIC-FIRST-NAME");
                if (shouldAppendCharsetParam(asString2)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z3) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(":");
                this.mBuilder.append(strEscapeCharacters2);
                this.mBuilder.append("\r\n");
            }
            if (asString == null || !TextUtils.isEmpty(asString)) {
                return;
            }
            boolean z4 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString);
            if (z4) {
                strEscapeCharacters = encodeQuotedPrintable(asString);
            } else {
                strEscapeCharacters = escapeCharacters(asString);
            }
            this.mBuilder.append("X-PHONETIC-FIRST-NAME");
            if (shouldAppendCharsetParam(asString)) {
                this.mBuilder.append(";");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z4) {
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(":");
            this.mBuilder.append(strEscapeCharacters);
            this.mBuilder.append("\r\n");
        }
    }

    public VCardBuilder appendNickNames(List<ContentValues> list) {
        boolean z;
        if (this.mIsV30OrV40) {
            z = false;
        } else {
            if (!this.mUsesAndroidProperty) {
                return this;
            }
            z = true;
        }
        if (list != null) {
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (!TextUtils.isEmpty(asString)) {
                    if (z) {
                        appendAndroidSpecificProperty("vnd.android.cursor.item/nickname", contentValues);
                    } else {
                        appendLineWithCharsetAndQPDetection("NICKNAME", asString);
                    }
                }
            }
        }
        return this;
    }

    public VCardBuilder appendPhones(List<ContentValues> list, VCardPhoneNumberTranslationCallback vCardPhoneNumberTranslationCallback) {
        boolean z;
        if (list != null) {
            HashSet hashSet = new HashSet();
            Iterator<ContentValues> it = list.iterator();
            Iterator<ContentValues> it2 = null;
            VCardPhoneNumberTranslationCallback vCardPhoneNumberTranslationCallback2 = vCardPhoneNumberTranslationCallback;
            z = false;
            while (it != null && it.hasNext()) {
                ContentValues next = it.next();
                Integer asInteger = next.getAsInteger("data2");
                String asString = next.getAsString("data3");
                Integer asInteger2 = next.getAsInteger("is_primary");
                boolean z2 = asInteger2 != null && asInteger2.intValue() > 0;
                String asString2 = next.getAsString("data1");
                if (asString2 != null) {
                    asString2 = asString2.trim();
                }
                if (!TextUtils.isEmpty(asString2)) {
                    int iIntValue = asInteger != null ? asInteger.intValue() : 1;
                    if (vCardPhoneNumberTranslationCallback2 != null) {
                        String strOnValueReceived = vCardPhoneNumberTranslationCallback2.onValueReceived(asString2, iIntValue, asString, z2);
                        if (!hashSet.contains(strOnValueReceived)) {
                            hashSet.add(strOnValueReceived);
                            appendTelLine(Integer.valueOf(iIntValue), asString, strOnValueReceived, z2);
                        }
                    } else {
                        if (iIntValue != 6 && !VCardConfig.refrainPhoneNumberFormatting(this.mVCardType)) {
                            List<String> listSplitPhoneNumbers = splitPhoneNumbers(asString2);
                            if (listSplitPhoneNumbers.isEmpty()) {
                                it = it2;
                            } else {
                                for (String str : listSplitPhoneNumbers) {
                                    if (!hashSet.contains(str)) {
                                        String strReplace = str.replace(',', 'p').replace(';', 'w');
                                        if (TextUtils.equals(strReplace, str)) {
                                            StringBuilder sb = new StringBuilder();
                                            int length = str.length();
                                            int i = 0;
                                            while (i < length) {
                                                char cCharAt = str.charAt(i);
                                                if (!Character.isDigit(cCharAt) && cCharAt != '+') {
                                                    i++;
                                                }
                                                sb.append(cCharAt);
                                                i++;
                                            }
                                            strReplace = VCardUtils.PhoneNumberUtilsPort.formatNumber(sb.toString(), VCardUtils.getPhoneNumberFormat(this.mVCardType));
                                        }
                                        if (VCardConfig.isVersion40(this.mVCardType) && !TextUtils.isEmpty(strReplace) && !strReplace.startsWith("tel:")) {
                                            strReplace = "tel:" + strReplace;
                                        }
                                        hashSet.add(str);
                                        appendTelLine(Integer.valueOf(iIntValue), asString, strReplace, z2);
                                    }
                                }
                            }
                        }
                        if (!hashSet.contains(asString2)) {
                            hashSet.add(asString2);
                            appendTelLine(Integer.valueOf(iIntValue), asString, asString2, z2);
                        }
                        z = true;
                    }
                    vCardPhoneNumberTranslationCallback2 = vCardPhoneNumberTranslationCallback;
                    it2 = it;
                }
            }
        } else {
            z = false;
        }
        if (!z && this.mIsDoCoMo) {
            appendTelLine(1, "", "", false);
        }
        return this;
    }

    private List<String> splitPhoneNumbers(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\n' || sb.length() <= 0) {
                sb.append(cCharAt);
            } else {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public VCardBuilder appendEmails(List<ContentValues> list) {
        boolean z;
        if (list != null) {
            HashSet hashSet = new HashSet();
            z = false;
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                if (!TextUtils.isEmpty(asString)) {
                    Integer asInteger = contentValues.getAsInteger("data2");
                    int iIntValue = asInteger != null ? asInteger.intValue() : 3;
                    String asString2 = contentValues.getAsString("data3");
                    Integer asInteger2 = contentValues.getAsInteger("is_primary");
                    boolean z2 = asInteger2 != null && asInteger2.intValue() > 0;
                    if (!hashSet.contains(asString)) {
                        hashSet.add(asString);
                        appendEmailLine(iIntValue, asString2, asString, z2);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (!z && this.mIsDoCoMo) {
            appendEmailLine(1, "", "", false);
        }
        return this;
    }

    public VCardBuilder appendPostals(List<ContentValues> list) {
        if (list == null || list.isEmpty()) {
            if (this.mIsDoCoMo) {
                this.mBuilder.append("ADR");
                this.mBuilder.append(";");
                this.mBuilder.append("HOME");
                this.mBuilder.append(":");
                this.mBuilder.append("\r\n");
            }
        } else if (this.mIsDoCoMo) {
            appendPostalsForDoCoMo(list);
        } else {
            appendPostalsForGeneric(list);
        }
        return this;
    }

    private void appendPostalsForDoCoMo(List<ContentValues> list) {
        ContentValues contentValues;
        int i;
        Iterator<ContentValues> it = list.iterator();
        ContentValues contentValues2 = null;
        int iIntValue = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                contentValues = contentValues2;
                i = iIntValue;
                break;
            }
            ContentValues next = it.next();
            if (next != null) {
                Integer asInteger = next.getAsInteger("data2");
                Integer num = sPostalTypePriorityMap.get(asInteger);
                if (asInteger == null) {
                    asInteger = 0;
                }
                int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (iIntValue2 < i2) {
                    iIntValue = asInteger.intValue();
                    if (iIntValue2 == 0) {
                        i = iIntValue;
                        contentValues = next;
                        break;
                    } else {
                        contentValues2 = next;
                        i2 = iIntValue2;
                    }
                } else {
                    continue;
                }
            }
        }
        if (contentValues == null) {
            Log.w(LOG_TAG, "Should not come here. Must have at least one postal data.");
        } else {
            appendPostalLine(i, contentValues.getAsString("data3"), contentValues, false, true);
        }
    }

    private void appendPostalsForGeneric(List<ContentValues> list) {
        for (ContentValues contentValues : list) {
            if (contentValues != null) {
                Integer asInteger = contentValues.getAsInteger("data2");
                int iIntValue = asInteger != null ? asInteger.intValue() : 1;
                String asString = contentValues.getAsString("data3");
                Integer asInteger2 = contentValues.getAsInteger("is_primary");
                appendPostalLine(iIntValue, asString, contentValues, asInteger2 != null && asInteger2.intValue() > 0, false);
            }
        }
    }

    private PostalStruct tryConstructPostalStruct(ContentValues contentValues) {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        String strEscapeCharacters4;
        String strEscapeCharacters5;
        String strEscapeCharacters6;
        String strEscapeCharacters7;
        String asString = contentValues.getAsString("data5");
        String asString2 = contentValues.getAsString("data6");
        String asString3 = contentValues.getAsString("data4");
        String asString4 = contentValues.getAsString("data7");
        String asString5 = contentValues.getAsString("data8");
        String asString6 = contentValues.getAsString("data9");
        String asString7 = contentValues.getAsString("data10");
        boolean z = false;
        String[] strArr = {asString, asString2, asString3, asString4, asString5, asString6, asString7};
        if (!VCardUtils.areAllEmpty(strArr)) {
            if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(strArr)) {
                z = true;
            }
            boolean z2 = !VCardUtils.containsOnlyPrintableAscii(strArr);
            if (TextUtils.isEmpty(asString4)) {
                if (TextUtils.isEmpty(asString2)) {
                    asString2 = "";
                }
            } else {
                asString2 = TextUtils.isEmpty(asString2) ? asString4 : asString4 + VCARD_WS + asString2;
            }
            if (z) {
                strEscapeCharacters2 = encodeQuotedPrintable(asString);
                strEscapeCharacters3 = encodeQuotedPrintable(asString3);
                strEscapeCharacters4 = encodeQuotedPrintable(asString2);
                strEscapeCharacters5 = encodeQuotedPrintable(asString5);
                strEscapeCharacters6 = encodeQuotedPrintable(asString6);
                strEscapeCharacters7 = encodeQuotedPrintable(asString7);
            } else {
                strEscapeCharacters2 = escapeCharacters(asString);
                strEscapeCharacters3 = escapeCharacters(asString3);
                strEscapeCharacters4 = escapeCharacters(asString2);
                strEscapeCharacters5 = escapeCharacters(asString5);
                strEscapeCharacters6 = escapeCharacters(asString6);
                strEscapeCharacters7 = escapeCharacters(asString7);
            }
            return new PostalStruct(z, z2, strEscapeCharacters2 + ";;" + strEscapeCharacters3 + ";" + strEscapeCharacters4 + ";" + strEscapeCharacters5 + ";" + strEscapeCharacters6 + ";" + strEscapeCharacters7);
        }
        String asString8 = contentValues.getAsString("data1");
        if (TextUtils.isEmpty(asString8)) {
            return null;
        }
        boolean z3 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString8);
        boolean z4 = !VCardUtils.containsOnlyPrintableAscii(asString8);
        if (z3) {
            strEscapeCharacters = encodeQuotedPrintable(asString8);
        } else {
            strEscapeCharacters = escapeCharacters(asString8);
        }
        return new PostalStruct(z3, z4, ";" + strEscapeCharacters + ";;;;;");
    }

    public VCardBuilder appendIms(List<ContentValues> list) {
        String propertyNameForIm;
        if (list != null) {
            for (ContentValues contentValues : list) {
                Integer asInteger = contentValues.getAsInteger("data5");
                if (asInteger != null && (propertyNameForIm = VCardUtils.getPropertyNameForIm(asInteger.intValue())) != null) {
                    String asString = contentValues.getAsString("data1");
                    if (asString != null) {
                        asString = asString.trim();
                    }
                    if (!TextUtils.isEmpty(asString)) {
                        Integer asInteger2 = contentValues.getAsInteger("data2");
                        int iIntValue = asInteger2 != null ? asInteger2.intValue() : 3;
                        String str = null;
                        if (iIntValue == 0) {
                            String asString2 = contentValues.getAsString("data3");
                            if (asString2 != null) {
                                str = "X-" + asString2;
                            }
                        } else if (iIntValue == 1) {
                            str = "HOME";
                        } else if (iIntValue == 2) {
                            str = "WORK";
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                        Integer asInteger3 = contentValues.getAsInteger("is_primary");
                        if (asInteger3 != null && asInteger3.intValue() > 0) {
                            arrayList.add("PREF");
                        }
                        appendLineWithCharsetAndQPDetection(propertyNameForIm, arrayList, asString);
                    }
                }
            }
        }
        return this;
    }

    public VCardBuilder appendWebsites(List<ContentValues> list) {
        if (list != null) {
            Iterator<ContentValues> it = list.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                if (!TextUtils.isEmpty(asString)) {
                    appendLineWithCharsetAndQPDetection("URL", asString);
                }
            }
        }
        return this;
    }

    public VCardBuilder appendOrganizations(List<ContentValues> list) {
        if (list != null) {
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                String asString2 = contentValues.getAsString("data5");
                if (asString2 != null) {
                    asString2 = asString2.trim();
                }
                String asString3 = contentValues.getAsString("data4");
                if (asString3 != null) {
                    asString3 = asString3.trim();
                }
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(asString)) {
                    sb.append(asString);
                }
                if (!TextUtils.isEmpty(asString2)) {
                    if (sb.length() > 0) {
                        sb.append(';');
                    }
                    sb.append(asString);
                }
                String string = sb.toString();
                appendLine("ORG", string, !VCardUtils.containsOnlyPrintableAscii(string), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(string));
                if (!TextUtils.isEmpty(asString3)) {
                    appendLine("TITLE", asString3, !VCardUtils.containsOnlyPrintableAscii(asString3), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3));
                }
            }
        }
        return this;
    }

    public VCardBuilder appendPhotos(List<ContentValues> list) {
        byte[] asByteArray;
        if (list != null) {
            for (ContentValues contentValues : list) {
                if (contentValues != null && (asByteArray = contentValues.getAsByteArray("data15")) != null) {
                    String strGuessImageType = VCardUtils.guessImageType(asByteArray);
                    if (strGuessImageType == null) {
                        Log.d(LOG_TAG, "Unknown photo type. Ignored.");
                    } else {
                        String str = new String(Base64.encode(asByteArray, 2));
                        if (!TextUtils.isEmpty(str)) {
                            appendPhotoLine(str, strGuessImageType);
                        }
                    }
                }
            }
        }
        return this;
    }

    public VCardBuilder appendNotes(List<ContentValues> list) {
        if (list != null) {
            boolean z = false;
            if (this.mOnlyOneNoteFieldIsAvailable) {
                StringBuilder sb = new StringBuilder();
                Iterator<ContentValues> it = list.iterator();
                boolean z2 = true;
                while (it.hasNext()) {
                    String asString = it.next().getAsString("data1");
                    if (asString == null) {
                        asString = "";
                    }
                    if (asString.length() > 0) {
                        if (z2) {
                            z2 = false;
                        } else {
                            sb.append('\n');
                        }
                        sb.append(asString);
                    }
                }
                String string = sb.toString();
                boolean z3 = !VCardUtils.containsOnlyPrintableAscii(string);
                if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(string)) {
                    z = true;
                }
                appendLine("NOTE", string, z3, z);
            } else {
                Iterator<ContentValues> it2 = list.iterator();
                while (it2.hasNext()) {
                    String asString2 = it2.next().getAsString("data1");
                    if (!TextUtils.isEmpty(asString2)) {
                        boolean z4 = !VCardUtils.containsOnlyPrintableAscii(asString2);
                        if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2)) {
                            appendLine("NOTE", asString2, z4, true);
                        }
                        appendLine("NOTE", asString2, z4, false);
                    }
                }
            }
        }
        return this;
    }

    public VCardBuilder appendEvents(List<ContentValues> list) {
        if (list != null) {
            String str = null;
            String str2 = null;
            for (ContentValues contentValues : list) {
                if (contentValues != null) {
                    Integer asInteger = contentValues.getAsInteger("data2");
                    if ((asInteger != null ? asInteger.intValue() : 2) == 3) {
                        String asString = contentValues.getAsString("data1");
                        if (asString != null) {
                            Integer asInteger2 = contentValues.getAsInteger("is_super_primary");
                            if (asInteger2 != null && asInteger2.intValue() > 0) {
                                str = asString;
                                break;
                            }
                            Integer asInteger3 = contentValues.getAsInteger("is_primary");
                            if (asInteger3 != null && asInteger3.intValue() > 0) {
                                str = asString;
                            } else if (str2 == null) {
                                str2 = asString;
                            }
                        } else {
                            continue;
                        }
                    } else if (this.mUsesAndroidProperty) {
                        appendAndroidSpecificProperty("vnd.android.cursor.item/contact_event", contentValues);
                    }
                }
            }
            if (str != null) {
                appendLineWithCharsetAndQPDetection("BDAY", str.trim());
            } else if (str2 != null) {
                appendLineWithCharsetAndQPDetection("BDAY", str2.trim());
            }
        }
        return this;
    }

    public VCardBuilder appendRelation(List<ContentValues> list) {
        if (this.mUsesAndroidProperty && list != null) {
            for (ContentValues contentValues : list) {
                if (contentValues != null) {
                    appendAndroidSpecificProperty("vnd.android.cursor.item/relation", contentValues);
                }
            }
        }
        return this;
    }

    public void appendPostalLine(int i, String str, ContentValues contentValues, boolean z, boolean z2) {
        String str2;
        boolean z3;
        boolean z4;
        PostalStruct postalStructTryConstructPostalStruct = tryConstructPostalStruct(contentValues);
        if (postalStructTryConstructPostalStruct != null) {
            z3 = postalStructTryConstructPostalStruct.reallyUseQuotedPrintable;
            z4 = postalStructTryConstructPostalStruct.appendCharset;
            str2 = postalStructTryConstructPostalStruct.addressData;
        } else {
            if (!z2) {
                return;
            }
            str2 = "";
            z3 = false;
            z4 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("PREF");
        }
        if (i != 0) {
            if (i == 1) {
                arrayList.add("HOME");
            } else if (i == 2) {
                arrayList.add("WORK");
            } else if (i != 3) {
                Log.e(LOG_TAG, "Unknown StructuredPostal type: " + i);
            }
        } else if (!TextUtils.isEmpty(str) && VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
            arrayList.add("X-" + str);
        }
        this.mBuilder.append("ADR");
        if (!arrayList.isEmpty()) {
            this.mBuilder.append(";");
            appendTypeParameters(arrayList);
        }
        if (z4) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z3) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(":");
        this.mBuilder.append(str2);
        this.mBuilder.append("\r\n");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    public void appendEmailLine(int i, String str, String str2, boolean z) {
        String str3 = "CELL";
        if (i != 0) {
            if (i == 1) {
                str3 = "HOME";
            } else if (i == 2) {
                str3 = "WORK";
            } else if (i == 3) {
                str3 = null;
            } else if (i != 4) {
                Log.e(LOG_TAG, "Unknown Email type: " + i);
                str3 = null;
            }
        } else if (!VCardUtils.isMobilePhoneLabel(str)) {
            if (TextUtils.isEmpty(str) || !VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
                str3 = null;
            } else {
                str3 = "X-" + str;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("PREF");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3);
        }
        appendLineWithCharsetAndQPDetection("EMAIL", arrayList, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void appendTelLine(Integer num, String str, String str2, boolean z) {
        this.mBuilder.append("TEL");
        this.mBuilder.append(";");
        int iIntValue = num == null ? 7 : num.intValue();
        ArrayList arrayList = new ArrayList();
        switch (iIntValue) {
            case 0:
                if (!TextUtils.isEmpty(str)) {
                    if (!VCardUtils.isMobilePhoneLabel(str)) {
                        if (!this.mIsV30OrV40) {
                            String upperCase = str.toUpperCase();
                            if (!VCardUtils.isValidInV21ButUnknownToContactsPhoteType(upperCase)) {
                                if (VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
                                    arrayList.add("X-" + str);
                                }
                            } else {
                                arrayList.add(upperCase);
                            }
                        } else {
                            arrayList.add(str);
                        }
                    } else {
                        arrayList.add("CELL");
                    }
                } else {
                    arrayList.add("VOICE");
                }
                break;
            case 1:
                arrayList.addAll(Arrays.asList("HOME"));
                break;
            case 2:
                arrayList.add("CELL");
                break;
            case 3:
                arrayList.addAll(Arrays.asList("WORK"));
                break;
            case 4:
                arrayList.addAll(Arrays.asList("WORK", "FAX"));
                break;
            case 5:
                arrayList.addAll(Arrays.asList("HOME", "FAX"));
                break;
            case 6:
                if (!this.mIsDoCoMo) {
                    arrayList.add("PAGER");
                } else {
                    arrayList.add("VOICE");
                }
                break;
            case 7:
                arrayList.add("VOICE");
                break;
            case 9:
                arrayList.add("CAR");
                break;
            case 10:
                arrayList.add("WORK");
                z = true;
                break;
            case 11:
                arrayList.add("ISDN");
                break;
            case 12:
                z = true;
                break;
            case 13:
                arrayList.add("FAX");
                break;
            case 15:
                arrayList.add("TLX");
                break;
            case 17:
                arrayList.addAll(Arrays.asList("WORK", "CELL"));
                break;
            case 18:
                arrayList.add("WORK");
                if (!this.mIsDoCoMo) {
                    arrayList.add("PAGER");
                } else {
                    arrayList.add("VOICE");
                }
                break;
            case 20:
                arrayList.add("MSG");
                break;
        }
        if (z) {
            arrayList.add("PREF");
        }
        if (arrayList.isEmpty()) {
            appendUncommonPhoneType(this.mBuilder, Integer.valueOf(iIntValue));
        } else {
            appendTypeParameters(arrayList);
        }
        this.mBuilder.append(":");
        this.mBuilder.append(str2);
        this.mBuilder.append("\r\n");
    }

    private void appendUncommonPhoneType(StringBuilder sb, Integer num) {
        if (this.mIsDoCoMo) {
            sb.append("VOICE");
            return;
        }
        String phoneTypeString = VCardUtils.getPhoneTypeString(num);
        if (phoneTypeString != null) {
            appendTypeParameter(phoneTypeString);
        } else {
            Log.e(LOG_TAG, "Unknown or unsupported (by vCard) Phone type: " + num);
        }
    }

    public void appendPhotoLine(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("PHOTO");
        sb.append(";");
        if (this.mIsV30OrV40) {
            sb.append(VCARD_PARAM_ENCODING_BASE64_AS_B);
        } else {
            sb.append(VCARD_PARAM_ENCODING_BASE64_V21);
        }
        sb.append(";");
        appendTypeParameter(sb, str2);
        sb.append(":");
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int length = string.length();
        int i = 73;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            sb2.append(string.charAt(i3));
            i2++;
            if (i2 > i) {
                sb2.append("\r\n");
                sb2.append(VCARD_WS);
                i = 72;
                i2 = 0;
            }
        }
        this.mBuilder.append(sb2.toString());
        this.mBuilder.append("\r\n");
        this.mBuilder.append("\r\n");
    }

    public VCardBuilder appendSipAddresses(List<ContentValues> list) {
        boolean z;
        if (this.mIsV30OrV40) {
            z = false;
        } else {
            if (!this.mUsesDefactProperty) {
                return this;
            }
            z = true;
        }
        if (list != null) {
            Iterator<ContentValues> it = list.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString("data1");
                if (!TextUtils.isEmpty(asString)) {
                    if (z) {
                        if (asString.startsWith("sip:") && asString.length() != 4) {
                            asString = asString.substring(4);
                        }
                        appendLineWithCharsetAndQPDetection("X-SIP", asString);
                    } else {
                        if (!asString.startsWith("sip:")) {
                            asString = "sip:" + asString;
                        }
                        appendLineWithCharsetAndQPDetection(VCardConfig.isVersion40(this.mVCardType) ? "TEL" : "IMPP", asString);
                    }
                }
            }
        }
        return this;
    }

    public void appendAndroidSpecificProperty(String str, ContentValues contentValues) {
        String strEscapeCharacters;
        if (sAllowedAndroidPropertySet.contains(str)) {
            ArrayList<String> arrayList = new ArrayList();
            for (int i = 1; i <= 15; i++) {
                String asString = contentValues.getAsString("data" + i);
                if (asString == null) {
                    asString = "";
                }
                arrayList.add(asString);
            }
            boolean z = this.mShouldAppendCharsetParam && !VCardUtils.containsOnlyNonCrLfPrintableAscii(arrayList);
            boolean z2 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(arrayList);
            this.mBuilder.append("X-ANDROID-CUSTOM");
            if (z) {
                this.mBuilder.append(";");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z2) {
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(":");
            this.mBuilder.append(str);
            for (String str2 : arrayList) {
                if (z2) {
                    strEscapeCharacters = encodeQuotedPrintable(str2);
                } else {
                    strEscapeCharacters = escapeCharacters(str2);
                }
                this.mBuilder.append(";");
                this.mBuilder.append(strEscapeCharacters);
            }
            this.mBuilder.append("\r\n");
        }
    }

    public void appendLineWithCharsetAndQPDetection(String str, String str2) {
        appendLineWithCharsetAndQPDetection(str, (List<String>) null, str2);
    }

    public void appendLineWithCharsetAndQPDetection(String str, List<String> list) {
        appendLineWithCharsetAndQPDetection(str, (List<String>) null, list);
    }

    public void appendLineWithCharsetAndQPDetection(String str, List<String> list, String str2) {
        boolean z = !VCardUtils.containsOnlyPrintableAscii(str2);
        if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(str2)) {
            appendLine(str, list, str2, z, true);
        }
        appendLine(str, list, str2, z, false);
    }

    public void appendLineWithCharsetAndQPDetection(String str, List<String> list, List<String> list2) {
        appendLine(str, list, list2, this.mShouldAppendCharsetParam && !VCardUtils.containsOnlyNonCrLfPrintableAscii(list2), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(list2));
    }

    public void appendLine(String str, String str2) {
        appendLine(str, str2, false, false);
    }

    public void appendLine(String str, List<String> list) {
        appendLine(str, list, false, false);
    }

    public void appendLine(String str, String str2, boolean z, boolean z2) {
        appendLine(str, (List<String>) null, str2, z, z2);
    }

    public void appendLine(String str, List<String> list, String str2) {
        appendLine(str, list, str2, false, false);
    }

    public void appendLine(String str, List<String> list, String str2, boolean z, boolean z2) {
        String strEscapeCharacters;
        this.mBuilder.append(str);
        if (list != null && list.size() > 0) {
            this.mBuilder.append(";");
            appendTypeParameters(list);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z2) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            strEscapeCharacters = encodeQuotedPrintable(str2);
        } else {
            strEscapeCharacters = escapeCharacters(str2);
        }
        this.mBuilder.append(":");
        this.mBuilder.append(strEscapeCharacters);
        this.mBuilder.append("\r\n");
    }

    public void appendLine(String str, List<String> list, boolean z, boolean z2) {
        appendLine(str, (List<String>) null, list, z, z2);
    }

    public void appendLine(String str, List<String> list, List<String> list2, boolean z, boolean z2) {
        String strEscapeCharacters;
        this.mBuilder.append(str);
        if (list != null && list.size() > 0) {
            this.mBuilder.append(";");
            appendTypeParameters(list);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z2) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(":");
        boolean z3 = true;
        for (String str2 : list2) {
            if (z2) {
                strEscapeCharacters = encodeQuotedPrintable(str2);
            } else {
                strEscapeCharacters = escapeCharacters(str2);
            }
            if (z3) {
                z3 = false;
            } else {
                this.mBuilder.append(";");
            }
            this.mBuilder.append(strEscapeCharacters);
        }
        this.mBuilder.append("\r\n");
    }

    private void appendTypeParameters(List<String> list) {
        String stringAsV30ParamValue;
        boolean z = true;
        for (String str : list) {
            if (VCardConfig.isVersion30(this.mVCardType) || VCardConfig.isVersion40(this.mVCardType)) {
                if (VCardConfig.isVersion40(this.mVCardType)) {
                    stringAsV30ParamValue = VCardUtils.toStringAsV40ParamValue(str);
                } else {
                    stringAsV30ParamValue = VCardUtils.toStringAsV30ParamValue(str);
                }
                if (!TextUtils.isEmpty(stringAsV30ParamValue)) {
                    if (z) {
                        z = false;
                    } else {
                        this.mBuilder.append(";");
                    }
                    appendTypeParameter(stringAsV30ParamValue);
                }
            } else if (VCardUtils.isV21Word(str)) {
                if (z) {
                    z = false;
                } else {
                    this.mBuilder.append(";");
                }
                appendTypeParameter(str);
            }
        }
    }

    private void appendTypeParameter(String str) {
        appendTypeParameter(this.mBuilder, str);
    }

    private void appendTypeParameter(StringBuilder sb, String str) {
        if (VCardConfig.isVersion40(this.mVCardType) || ((VCardConfig.isVersion30(this.mVCardType) || this.mAppendTypeParamName) && !this.mIsDoCoMo)) {
            sb.append("TYPE").append(VCARD_PARAM_EQUAL);
        }
        sb.append(str);
    }

    private boolean shouldAppendCharsetParam(String... strArr) {
        if (!this.mShouldAppendCharsetParam) {
            return false;
        }
        for (String str : strArr) {
            if (!VCardUtils.containsOnlyPrintableAscii(str)) {
                return true;
            }
        }
        return false;
    }

    private String encodeQuotedPrintable(String str) {
        byte[] bytes;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            bytes = str.getBytes(this.mCharset);
        } catch (UnsupportedEncodingException unused) {
            Log.e(LOG_TAG, "Charset " + this.mCharset + " cannot be used. Try default charset");
            bytes = str.getBytes();
        }
        int i = 0;
        int i2 = 0;
        while (i < bytes.length) {
            sb.append(String.format("=%02X", Byte.valueOf(bytes[i])));
            i++;
            i2 += 3;
            if (i2 >= 67) {
                sb.append("=\r\n");
                i2 = 0;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    private String escapeCharacters(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt != '\r') {
                if (cCharAt != ',') {
                    if (cCharAt == '>') {
                        if (this.mIsDoCoMo) {
                            sb.append('\\');
                            sb.append(cCharAt);
                        } else {
                            sb.append(cCharAt);
                        }
                    } else if (cCharAt != '\\') {
                        if (cCharAt == ';') {
                            sb.append('\\');
                            sb.append(';');
                        } else if (cCharAt == '<') {
                            if (this.mIsDoCoMo) {
                                sb.append('\\');
                                sb.append(cCharAt);
                            } else {
                                sb.append(cCharAt);
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    } else if (this.mIsV30OrV40) {
                        sb.append("\\\\");
                    } else if (this.mIsDoCoMo) {
                        sb.append('\\');
                        sb.append(cCharAt);
                    } else {
                        sb.append(cCharAt);
                    }
                } else if (this.mIsV30OrV40) {
                    sb.append("\\,");
                } else {
                    sb.append(cCharAt);
                }
            } else if (i + 1 >= length || str.charAt(i) != '\n') {
                sb.append("\\n");
            }
        }
        return sb.toString();
    }

    public String toString() {
        if (!this.mEndAppended) {
            if (this.mIsDoCoMo) {
                appendLine("X-CLASS", VCARD_DATA_PUBLIC);
                appendLine("X-REDUCTION", "");
                appendLine("X-NO", "");
                appendLine("X-DCM-HMN-MODE", "");
            }
            appendLine("END", VCARD_DATA_VCARD);
            this.mEndAppended = true;
        }
        return this.mBuilder.toString();
    }

    private static class PostalStruct {
        final String addressData;
        final boolean appendCharset;
        final boolean reallyUseQuotedPrintable;

        public PostalStruct(boolean z, boolean z2, String str) {
            this.reallyUseQuotedPrintable = z;
            this.appendCharset = z2;
            this.addressData = str;
        }
    }
}
