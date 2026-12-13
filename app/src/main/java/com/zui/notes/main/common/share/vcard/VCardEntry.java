package com.zui.notes.main.common.share.vcard;

import android.accounts.Account;
import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.net.Uri;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.zui.notes.main.common.global.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class VCardEntry {
    private static final int DEFAULT_ORGANIZATION_TYPE = 1;
    private static final String LOG_TAG = "vCard";
    private static final List<String> sEmptyList = Collections.unmodifiableList(new ArrayList(0));
    private static final Map<String, Integer> sImMap;
    private final Account mAccount;
    private List<AndroidCustomData> mAndroidCustomDataList;
    private AnniversaryData mAnniversary;
    private BirthdayData mBirthday;
    private List<VCardEntry> mChildren;
    private List<EmailData> mEmailList;
    private List<ImData> mImList;
    private final NameData mNameData;
    private List<NicknameData> mNicknameList;
    private List<NoteData> mNoteList;
    private List<OrganizationData> mOrganizationList;
    private List<PhoneData> mPhoneList;
    private List<PhotoData> mPhotoList;
    private List<PostalData> mPostalList;
    private List<SipData> mSipList;
    private List<Pair<String, String>> mUnknownXData;
    private final int mVCardType;
    private List<WebsiteData> mWebsiteList;

    public interface EntryElement {
        void constructInsertOperation(List<ContentProviderOperation> list, int i);

        EntryLabel getEntryLabel();

        boolean isEmpty();
    }

    public interface EntryElementIterator {
        boolean onElement(EntryElement entryElement);

        void onElementGroupEnded();

        void onElementGroupStarted(EntryLabel entryLabel);

        void onIterationEnded();

        void onIterationStarted();
    }

    public enum EntryLabel {
        NAME,
        PHONE,
        EMAIL,
        POSTAL_ADDRESS,
        ORGANIZATION,
        IM,
        PHOTO,
        WEBSITE,
        SIP,
        NICKNAME,
        NOTE,
        BIRTHDAY,
        ANNIVERSARY,
        ANDROID_CUSTOM
    }

    public static VCardEntry buildFromResolver(ContentResolver contentResolver, Uri uri) {
        return null;
    }

    static {
        HashMap map = new HashMap();
        sImMap = map;
        map.put("X-AIM", 0);
        map.put("X-MSN", 1);
        map.put("X-YAHOO", 2);
        map.put("X-ICQ", 6);
        map.put("X-JABBER", 7);
        map.put("X-SKYPE-USERNAME", 3);
        map.put("X-GOOGLE-TALK", 5);
        map.put("X-GOOGLE TALK", 5);
    }

    public VCardEntry() {
        this(-1073741824);
    }

    public VCardEntry(int i) {
        this(i, null);
    }

    public VCardEntry(int i, Account account) {
        this.mNameData = new NameData();
        this.mVCardType = i;
        this.mAccount = account;
    }

    public static VCardEntry buildFromResolver(ContentResolver contentResolver) {
        return buildFromResolver(contentResolver, ContactsContract.Contacts.CONTENT_URI);
    }

    public final void iterateAllData(EntryElementIterator entryElementIterator) {
        entryElementIterator.onIterationStarted();
        entryElementIterator.onElementGroupStarted(this.mNameData.getEntryLabel());
        entryElementIterator.onElement(this.mNameData);
        entryElementIterator.onElementGroupEnded();
        iterateOneList(this.mPhoneList, entryElementIterator);
        iterateOneList(this.mEmailList, entryElementIterator);
        iterateOneList(this.mPostalList, entryElementIterator);
        iterateOneList(this.mOrganizationList, entryElementIterator);
        iterateOneList(this.mImList, entryElementIterator);
        iterateOneList(this.mPhotoList, entryElementIterator);
        iterateOneList(this.mWebsiteList, entryElementIterator);
        iterateOneList(this.mSipList, entryElementIterator);
        iterateOneList(this.mNicknameList, entryElementIterator);
        iterateOneList(this.mNoteList, entryElementIterator);
        iterateOneList(this.mAndroidCustomDataList, entryElementIterator);
        BirthdayData birthdayData = this.mBirthday;
        if (birthdayData != null) {
            entryElementIterator.onElementGroupStarted(birthdayData.getEntryLabel());
            entryElementIterator.onElement(this.mBirthday);
            entryElementIterator.onElementGroupEnded();
        }
        AnniversaryData anniversaryData = this.mAnniversary;
        if (anniversaryData != null) {
            entryElementIterator.onElementGroupStarted(anniversaryData.getEntryLabel());
            entryElementIterator.onElement(this.mAnniversary);
            entryElementIterator.onElementGroupEnded();
        }
        entryElementIterator.onIterationEnded();
    }

    private void iterateOneList(List<? extends EntryElement> list, EntryElementIterator entryElementIterator) {
        if (list == null || list.size() <= 0) {
            return;
        }
        entryElementIterator.onElementGroupStarted(list.get(0).getEntryLabel());
        Iterator<? extends EntryElement> it = list.iterator();
        while (it.hasNext()) {
            entryElementIterator.onElement(it.next());
        }
        entryElementIterator.onElementGroupEnded();
    }

    public String toString() {
        ToStringIterator toStringIterator = new ToStringIterator();
        iterateAllData(toStringIterator);
        return toStringIterator.toString();
    }

    private void addPhone(int i, String str, String str2, boolean z) {
        if (this.mPhoneList == null) {
            this.mPhoneList = new ArrayList();
        }
        StringBuilder sb = new StringBuilder();
        String strTrim = !TextUtils.isEmpty(str) ? str.trim() : "";
        if (i != 6 && !VCardConfig.refrainPhoneNumberFormatting(this.mVCardType)) {
            int length = strTrim.length();
            boolean z2 = false;
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = strTrim.charAt(i2);
                if (cCharAt == 'p' || cCharAt == 'P') {
                    sb.append(',');
                } else {
                    if (cCharAt == 'w' || cCharAt == 'W') {
                        sb.append(';');
                    } else if (PhoneNumberUtils.is12Key(cCharAt) || (i2 == 0 && cCharAt == '+')) {
                        sb.append(cCharAt);
                    }
                }
                z2 = true;
            }
            strTrim = !z2 ? VCardUtils.PhoneNumberUtilsPort.formatNumber(sb.toString(), VCardUtils.getPhoneNumberFormat(this.mVCardType)) : sb.toString();
        }
        this.mPhoneList.add(new PhoneData(strTrim, i, str2, z));
    }

    private void addSip(String str, int i, String str2, boolean z) {
        if (this.mSipList == null) {
            this.mSipList = new ArrayList();
        }
        this.mSipList.add(new SipData(str, i, str2, z));
    }

    private void addNickName(String str) {
        if (this.mNicknameList == null) {
            this.mNicknameList = new ArrayList();
        }
        this.mNicknameList.add(new NicknameData(str));
    }

    private void addEmail(int i, String str, String str2, boolean z) {
        if (this.mEmailList == null) {
            this.mEmailList = new ArrayList();
        }
        this.mEmailList.add(new EmailData(str, i, str2, z));
    }

    private void addPostal(int i, List<String> list, String str, boolean z) {
        if (this.mPostalList == null) {
            this.mPostalList = new ArrayList(0);
        }
        this.mPostalList.add(PostalData.constructPostalData(list, i, str, z, this.mVCardType));
    }

    private void addNewOrganization(String str, String str2, String str3, String str4, int i, boolean z) {
        if (this.mOrganizationList == null) {
            this.mOrganizationList = new ArrayList();
        }
        this.mOrganizationList.add(new OrganizationData(str, str2, str3, str4, i, z));
    }

    private String buildSinglePhoneticNameFromSortAsParam(Map<String, Collection<String>> map) {
        Collection<String> collection = map.get("SORT-AS");
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (collection.size() > 1) {
            Log.w(LOG_TAG, "Incorrect multiple SORT_AS parameters detected: " + Arrays.toString(collection.toArray()));
        }
        List<String> listConstructListFromValue = VCardUtils.constructListFromValue(collection.iterator().next(), this.mVCardType);
        StringBuilder sb = new StringBuilder();
        if (listConstructListFromValue != null) {
            Iterator<String> it = listConstructListFromValue.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    private void handleOrgValue(int i, List<String> list, Map<String, Collection<String>> map, boolean z) {
        String str;
        String str2;
        String string;
        List<OrganizationData> list2;
        String strBuildSinglePhoneticNameFromSortAsParam = buildSinglePhoneticNameFromSortAsParam(map);
        if (list == null) {
            list = sEmptyList;
        }
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                str = list.get(0);
            } else {
                String str3 = list.get(0);
                StringBuilder sb = new StringBuilder();
                for (int i2 = 1; i2 < size; i2++) {
                    if (i2 > 1) {
                        sb.append(' ');
                    }
                    sb.append(list.get(i2));
                }
                string = sb.toString();
                str2 = str3;
            }
            list2 = this.mOrganizationList;
            if (list2 == null) {
                addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z);
                return;
            }
            for (OrganizationData organizationData : list2) {
                if (organizationData.mOrganizationName != null && organizationData.mDepartmentName == null) {
                    organizationData.mOrganizationName = str2;
                    organizationData.mDepartmentName = string;
                    organizationData.mIsPrimary = z;
                    return;
                }
            }
            addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z);
        }
        str = "";
        str2 = str;
        string = null;
        list2 = this.mOrganizationList;
        if (list2 == null) {
            addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z);
            return;
        }
        while (r9.hasNext()) {
            if (organizationData.mOrganizationName != null) {
            }
        }
        addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z);
    }

    private void handleTitleValue(String str) {
        List<OrganizationData> list = this.mOrganizationList;
        if (list == null) {
            addNewOrganization(null, null, str, null, 1, false);
            return;
        }
        for (OrganizationData organizationData : list) {
            if (organizationData.mTitle == null) {
                organizationData.mTitle = str;
                return;
            }
        }
        addNewOrganization(null, null, str, null, 1, false);
    }

    private void addIm(int i, String str, String str2, int i2, boolean z) {
        if (this.mImList == null) {
            this.mImList = new ArrayList();
        }
        this.mImList.add(new ImData(i, str, str2, i2, z));
    }

    private void addNote(String str) {
        if (this.mNoteList == null) {
            this.mNoteList = new ArrayList(1);
        }
        this.mNoteList.add(new NoteData(str));
    }

    private void addPhotoBytes(String str, byte[] bArr, boolean z) {
        if (this.mPhotoList == null) {
            this.mPhotoList = new ArrayList(1);
        }
        this.mPhotoList.add(new PhotoData(str, bArr, z));
    }

    private void tryHandleSortAsName(Map<String, Collection<String>> map) {
        Collection<String> collection;
        if ((VCardConfig.isVersion30(this.mVCardType) && (!TextUtils.isEmpty(this.mNameData.mPhoneticFamily) || !TextUtils.isEmpty(this.mNameData.mPhoneticMiddle) || !TextUtils.isEmpty(this.mNameData.mPhoneticGiven))) || (collection = map.get("SORT-AS")) == null || collection.size() == 0) {
            return;
        }
        if (collection.size() > 1) {
            Log.w(LOG_TAG, "Incorrect multiple SORT_AS parameters detected: " + Arrays.toString(collection.toArray()));
        }
        List<String> listConstructListFromValue = VCardUtils.constructListFromValue(collection.iterator().next(), this.mVCardType);
        if (listConstructListFromValue != null) {
            int size = listConstructListFromValue.size();
            if (size > 3) {
                size = 3;
            }
            if (size == 2) {
                this.mNameData.mPhoneticGiven = listConstructListFromValue.get(1);
            } else if (size == 3) {
                this.mNameData.mPhoneticMiddle = listConstructListFromValue.get(2);
                this.mNameData.mPhoneticGiven = listConstructListFromValue.get(1);
            }
            this.mNameData.mPhoneticFamily = listConstructListFromValue.get(0);
        }
    }

    private void handleNProperty(List<String> list, Map<String, Collection<String>> map) {
        int size;
        tryHandleSortAsName(map);
        if (list == null || (size = list.size()) < 1) {
            return;
        }
        if (size > 5) {
            size = 5;
        }
        if (size == 2) {
            this.mNameData.mGiven = list.get(1);
        } else {
            if (size != 3) {
                if (size != 4) {
                    if (size == 5) {
                        this.mNameData.mSuffix = list.get(4);
                    }
                }
                this.mNameData.mPrefix = list.get(3);
            }
            this.mNameData.mMiddle = list.get(2);
            this.mNameData.mGiven = list.get(1);
        }
        this.mNameData.mFamily = list.get(0);
    }

    private void handlePhoneticNameFromSound(List<String> list) {
        int size;
        boolean z;
        if (TextUtils.isEmpty(this.mNameData.mPhoneticFamily) && TextUtils.isEmpty(this.mNameData.mPhoneticMiddle) && TextUtils.isEmpty(this.mNameData.mPhoneticGiven) && list != null && (size = list.size()) >= 1) {
            if (size > 3) {
                size = 3;
            }
            if (list.get(0).length() > 0) {
                int i = 1;
                while (true) {
                    if (i >= size) {
                        z = true;
                        break;
                    } else {
                        if (list.get(i).length() > 0) {
                            z = false;
                            break;
                        }
                        i++;
                    }
                }
                if (z) {
                    String[] strArrSplit = list.get(0).split(" ");
                    int length = strArrSplit.length;
                    if (length == 3) {
                        this.mNameData.mPhoneticFamily = strArrSplit[0];
                        this.mNameData.mPhoneticMiddle = strArrSplit[1];
                        this.mNameData.mPhoneticGiven = strArrSplit[2];
                        return;
                    } else if (length == 2) {
                        this.mNameData.mPhoneticFamily = strArrSplit[0];
                        this.mNameData.mPhoneticGiven = strArrSplit[1];
                        return;
                    } else {
                        this.mNameData.mPhoneticGiven = list.get(0);
                        return;
                    }
                }
            }
            if (size == 2) {
                this.mNameData.mPhoneticGiven = list.get(1);
            } else if (size == 3) {
                this.mNameData.mPhoneticMiddle = list.get(2);
                this.mNameData.mPhoneticGiven = list.get(1);
            }
            this.mNameData.mPhoneticFamily = list.get(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0243  */
    public void addProperty(VCardProperty vCardProperty) {
        boolean z;
        int i;
        boolean z2;
        String strSubstring;
        boolean z3;
        int iIntValue;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        int i3;
        boolean z7;
        String name = vCardProperty.getName();
        Map<String, Collection<String>> parameterMap = vCardProperty.getParameterMap();
        List<String> valueList = vCardProperty.getValueList();
        byte[] byteValue = vCardProperty.getByteValue();
        if ((valueList == null || valueList.size() == 0) && byteValue == null) {
            return;
        }
        String string = null;
        String strTrim = valueList != null ? listToString(valueList).trim() : null;
        if (name.equals("VERSION")) {
            return;
        }
        if (!name.equals("FN")) {
            if (!name.equals("NAME")) {
                if (name.equals("N")) {
                    handleNProperty(valueList, parameterMap);
                    return;
                }
                if (!name.equals("SORT-STRING")) {
                    if (name.equals("NICKNAME") || name.equals("X-NICKNAME")) {
                        addNickName(strTrim);
                        return;
                    }
                    if (name.equals("SOUND")) {
                        Collection<String> collection = parameterMap.get("TYPE");
                        if (collection == null || !collection.contains("X-IRMC-N")) {
                            return;
                        }
                        handlePhoneticNameFromSound(VCardUtils.constructListFromValue(strTrim, this.mVCardType));
                        return;
                    }
                    if (name.equals("ADR")) {
                        if (valueList == null || valueList.size() <= 0) {
                            z6 = true;
                            break;
                        }
                        Iterator<String> it = valueList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!TextUtils.isEmpty(it.next())) {
                                    z6 = false;
                                    break;
                                }
                            } else {
                                z6 = true;
                                break;
                            }
                        }
                        if (z6) {
                            return;
                        }
                        Collection<String> collection2 = parameterMap.get("TYPE");
                        if (collection2 != null) {
                            i3 = -1;
                            z7 = false;
                            for (String str : collection2) {
                                String upperCase = str.toUpperCase();
                                if (upperCase.equals("PREF")) {
                                    z7 = true;
                                } else if (upperCase.equals("HOME")) {
                                    i3 = 1;
                                } else {
                                    if (!upperCase.equals("WORK") && !upperCase.equalsIgnoreCase("COMPANY") && !upperCase.equals("PARCEL") && !upperCase.equals("DOM") && !upperCase.equals("INTL") && i3 < 0 && upperCase.startsWith("X-")) {
                                        str.substring(2);
                                    }
                                    i3 = 2;
                                }
                            }
                        } else {
                            i3 = -1;
                            z7 = false;
                        }
                        addPostal(i3 >= 0 ? i3 : 1, valueList, null, z7);
                        return;
                    }
                    if (name.equals("EMAIL")) {
                        Collection<String> collection3 = parameterMap.get("TYPE");
                        if (collection3 != null) {
                            int i4 = -1;
                            boolean z8 = false;
                            for (String str2 : collection3) {
                                String upperCase2 = str2.toUpperCase();
                                if (upperCase2.equals("PREF")) {
                                    z8 = true;
                                } else if (upperCase2.equals("HOME")) {
                                    i4 = 1;
                                } else if (upperCase2.equals("WORK")) {
                                    i4 = 2;
                                } else if (upperCase2.equals("CELL")) {
                                    i4 = 4;
                                } else if (i4 < 0) {
                                    string = upperCase2.startsWith("X-") ? str2.substring(2) : str2;
                                    i4 = 0;
                                }
                            }
                            i2 = i4;
                            z5 = z8;
                        } else {
                            i2 = -1;
                            z5 = false;
                        }
                        if (i2 < 0) {
                            i2 = 3;
                        }
                        addEmail(i2, strTrim, string, z5);
                        return;
                    }
                    if (name.equals("ORG")) {
                        Collection<String> collection4 = parameterMap.get("TYPE");
                        if (collection4 != null) {
                            Iterator<String> it2 = collection4.iterator();
                            z4 = false;
                            while (it2.hasNext()) {
                                if (it2.next().equals("PREF")) {
                                    z4 = true;
                                }
                            }
                        } else {
                            z4 = false;
                        }
                        handleOrgValue(1, valueList, parameterMap, z4);
                        return;
                    }
                    if (name.equals("TITLE")) {
                        handleTitleValue(strTrim);
                        return;
                    }
                    if (name.equals("ROLE")) {
                        return;
                    }
                    if (name.equals("PHOTO") || name.equals("LOGO")) {
                        Collection<String> collection5 = parameterMap.get("VALUE");
                        if (collection5 == null || !collection5.contains("URL")) {
                            Collection<String> collection6 = parameterMap.get("TYPE");
                            if (collection6 != null) {
                                z = false;
                                for (String str3 : collection6) {
                                    if ("PREF".equals(str3)) {
                                        z = true;
                                    } else if (string == null) {
                                        string = str3;
                                    }
                                }
                            } else {
                                z = false;
                            }
                            addPhotoBytes(string, byteValue, z);
                            return;
                        }
                        return;
                    }
                    if (name.equals("TEL")) {
                        if (!VCardConfig.isVersion40(this.mVCardType)) {
                            strSubstring = strTrim;
                            z3 = false;
                        } else if (TextUtils.isEmpty(strTrim) || !strTrim.startsWith("sip:")) {
                            if (TextUtils.isEmpty(strTrim) || !strTrim.startsWith("tel:")) {
                                strSubstring = strTrim;
                            } else {
                                strSubstring = strTrim.substring(4);
                            }
                            z3 = false;
                        } else {
                            strSubstring = null;
                            z3 = true;
                        }
                        if (z3) {
                            handleSipCase(strTrim, parameterMap.get("TYPE"));
                            return;
                        }
                        if (TextUtils.isEmpty(strTrim) || strTrim.length() == 0) {
                            return;
                        }
                        Collection<String> collection7 = parameterMap.get("TYPE");
                        Object phoneTypeFromStrings = VCardUtils.getPhoneTypeFromStrings(collection7, strSubstring);
                        if (phoneTypeFromStrings instanceof Integer) {
                            iIntValue = ((Integer) phoneTypeFromStrings).intValue();
                        } else {
                            string = phoneTypeFromStrings.toString();
                            iIntValue = 0;
                        }
                        addPhone(iIntValue, strSubstring, string, collection7 != null && collection7.contains("PREF"));
                        return;
                    }
                    if (name.equals("X-SKYPE-PSTNNUMBER")) {
                        Collection<String> collection8 = parameterMap.get("TYPE");
                        addPhone(7, strTrim, null, collection8 != null && collection8.contains("PREF"));
                        return;
                    }
                    Map<String, Integer> map = sImMap;
                    if (map.containsKey(name)) {
                        int iIntValue2 = map.get(name).intValue();
                        Collection<String> collection9 = parameterMap.get("TYPE");
                        if (collection9 != null) {
                            i = -1;
                            z2 = false;
                            for (String str4 : collection9) {
                                if (str4.equals("PREF")) {
                                    z2 = true;
                                } else if (i < 0) {
                                    if (str4.equalsIgnoreCase("HOME")) {
                                        i = 1;
                                    } else if (str4.equalsIgnoreCase("WORK")) {
                                        i = 2;
                                    }
                                }
                            }
                        } else {
                            i = -1;
                            z2 = false;
                        }
                        addIm(iIntValue2, null, strTrim, i < 0 ? 1 : i, z2);
                        return;
                    }
                    if (name.equals("NOTE")) {
                        addNote(strTrim);
                        return;
                    }
                    if (name.equals("URL")) {
                        if (this.mWebsiteList == null) {
                            this.mWebsiteList = new ArrayList(1);
                        }
                        this.mWebsiteList.add(new WebsiteData(strTrim));
                        return;
                    }
                    if (name.equals("BDAY")) {
                        this.mBirthday = new BirthdayData(strTrim);
                        return;
                    }
                    if (name.equals("ANNIVERSARY")) {
                        this.mAnniversary = new AnniversaryData(strTrim);
                        return;
                    }
                    if (!name.equals("X-PHONETIC-FIRST-NAME")) {
                        if (!name.equals("X-PHONETIC-MIDDLE-NAME")) {
                            if (!name.equals("X-PHONETIC-LAST-NAME")) {
                                if (name.equals("IMPP")) {
                                    if (TextUtils.isEmpty(strTrim) || !strTrim.startsWith("sip:")) {
                                        return;
                                    }
                                    handleSipCase(strTrim, parameterMap.get("TYPE"));
                                    return;
                                }
                                if (name.equals("X-SIP")) {
                                    if (TextUtils.isEmpty(strTrim)) {
                                        return;
                                    }
                                    handleSipCase(strTrim, parameterMap.get("TYPE"));
                                    return;
                                } else if (name.equals("X-ANDROID-CUSTOM")) {
                                    handleAndroidCustomProperty(VCardUtils.constructListFromValue(strTrim, this.mVCardType));
                                    return;
                                } else {
                                    if (name.toUpperCase().startsWith("X-")) {
                                        if (this.mUnknownXData == null) {
                                            this.mUnknownXData = new ArrayList();
                                        }
                                        this.mUnknownXData.add(new Pair<>(name, strTrim));
                                        return;
                                    }
                                    return;
                                }
                            }
                            this.mNameData.mPhoneticFamily = strTrim;
                            return;
                        }
                        this.mNameData.mPhoneticMiddle = strTrim;
                        return;
                    }
                    this.mNameData.mPhoneticGiven = strTrim;
                    return;
                }
                this.mNameData.mSortString = strTrim;
                return;
            }
            if (TextUtils.isEmpty(this.mNameData.mFormatted)) {
                this.mNameData.mFormatted = strTrim;
                return;
            }
            return;
        }
        this.mNameData.mFormatted = strTrim;
    }

    private void handleSipCase(String str, Collection<String> collection) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("sip:")) {
            str = str.substring(4);
            if (str.length() == 0) {
                return;
            }
        }
        int i = -1;
        String strSubstring = null;
        boolean z = false;
        if (collection != null) {
            boolean z2 = false;
            for (String str2 : collection) {
                String upperCase = str2.toUpperCase();
                if (upperCase.equals("PREF")) {
                    z2 = true;
                } else if (upperCase.equals("HOME")) {
                    i = 1;
                } else if (upperCase.equals("WORK")) {
                    i = 2;
                } else if (i < 0) {
                    strSubstring = upperCase.startsWith("X-") ? str2.substring(2) : str2;
                    i = 0;
                }
            }
            z = z2;
        }
        if (i < 0) {
            i = 3;
        }
        addSip(str, i, strSubstring, z);
    }

    public void addChild(VCardEntry vCardEntry) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList();
        }
        this.mChildren.add(vCardEntry);
    }

    private void handleAndroidCustomProperty(List<String> list) {
        if (this.mAndroidCustomDataList == null) {
            this.mAndroidCustomDataList = new ArrayList();
        }
        this.mAndroidCustomDataList.add(AndroidCustomData.constructAndroidCustomData(list));
    }

    private String constructDisplayName() {
        String formattedString;
        if (TextUtils.isEmpty(this.mNameData.mFormatted)) {
            if (this.mNameData.emptyStructuredName()) {
                if (this.mNameData.emptyPhoneticStructuredName()) {
                    List<EmailData> list = this.mEmailList;
                    if (list == null || list.size() <= 0) {
                        List<PhoneData> list2 = this.mPhoneList;
                        if (list2 == null || list2.size() <= 0) {
                            List<PostalData> list3 = this.mPostalList;
                            if (list3 == null || list3.size() <= 0) {
                                List<OrganizationData> list4 = this.mOrganizationList;
                                formattedString = (list4 == null || list4.size() <= 0) ? null : this.mOrganizationList.get(0).getFormattedString();
                            } else {
                                formattedString = this.mPostalList.get(0).getFormattedAddress(this.mVCardType);
                            }
                        } else {
                            formattedString = this.mPhoneList.get(0).mNumber;
                        }
                    } else {
                        formattedString = this.mEmailList.get(0).mAddress;
                    }
                } else {
                    formattedString = VCardUtils.constructNameFromElements(this.mVCardType, this.mNameData.mPhoneticFamily, this.mNameData.mPhoneticMiddle, this.mNameData.mPhoneticGiven);
                }
            } else {
                formattedString = VCardUtils.constructNameFromElements(this.mVCardType, this.mNameData.mFamily, this.mNameData.mMiddle, this.mNameData.mGiven, this.mNameData.mPrefix, this.mNameData.mSuffix);
            }
        } else {
            formattedString = this.mNameData.mFormatted;
        }
        return formattedString == null ? "" : formattedString;
    }

    public void consolidateFields() {
        this.mNameData.displayName = constructDisplayName();
    }

    public boolean isIgnorable() {
        IsIgnorableIterator isIgnorableIterator = new IsIgnorableIterator();
        iterateAllData(isIgnorableIterator);
        return isIgnorableIterator.getResult();
    }

    public ArrayList<ContentProviderOperation> constructInsertOperations(ContentResolver contentResolver, ArrayList<ContentProviderOperation> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (isIgnorable()) {
            return arrayList;
        }
        int size = arrayList.size();
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
        Account account = this.mAccount;
        if (account != null) {
            builderNewInsert.withValue("account_name", account.name);
            builderNewInsert.withValue("account_type", this.mAccount.type);
        } else {
            builderNewInsert.withValue("account_name", null);
            builderNewInsert.withValue("account_type", null);
        }
        arrayList.add(builderNewInsert.build());
        iterateAllData(new InsertOperationConstrutor(arrayList, size));
        return arrayList;
    }

    private String listToString(List<String> list) {
        int size = list.size();
        if (size <= 1) {
            return size == 1 ? list.get(0) : "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (size - 1 > 0) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public final NameData getNameData() {
        return this.mNameData;
    }

    public final List<NicknameData> getNickNameList() {
        return this.mNicknameList;
    }

    public final String getBirthday() {
        BirthdayData birthdayData = this.mBirthday;
        if (birthdayData != null) {
            return birthdayData.mBirthday;
        }
        return null;
    }

    public final List<NoteData> getNotes() {
        return this.mNoteList;
    }

    public final List<PhoneData> getPhoneList() {
        return this.mPhoneList;
    }

    public final List<EmailData> getEmailList() {
        return this.mEmailList;
    }

    public final List<PostalData> getPostalList() {
        return this.mPostalList;
    }

    public final List<OrganizationData> getOrganizationList() {
        return this.mOrganizationList;
    }

    public final List<ImData> getImList() {
        return this.mImList;
    }

    public final List<PhotoData> getPhotoList() {
        return this.mPhotoList;
    }

    public final List<WebsiteData> getWebsiteList() {
        return this.mWebsiteList;
    }

    public final List<VCardEntry> getChildlen() {
        return this.mChildren;
    }

    public String getDisplayName() {
        if (this.mNameData.displayName == null) {
            this.mNameData.displayName = constructDisplayName();
        }
        return this.mNameData.displayName;
    }

    public List<Pair<String, String>> getUnknownXData() {
        return this.mUnknownXData;
    }

    public static class NameData implements EntryElement {
        public String displayName;
        private String mFamily;
        private String mFormatted;
        private String mGiven;
        private String mMiddle;
        private String mPhoneticFamily;
        private String mPhoneticGiven;
        private String mPhoneticMiddle;
        private String mPrefix;
        private String mSortString;
        private String mSuffix;

        public boolean emptyStructuredName() {
            return TextUtils.isEmpty(this.mFamily) && TextUtils.isEmpty(this.mGiven) && TextUtils.isEmpty(this.mMiddle) && TextUtils.isEmpty(this.mPrefix) && TextUtils.isEmpty(this.mSuffix);
        }

        public boolean emptyPhoneticStructuredName() {
            return TextUtils.isEmpty(this.mPhoneticFamily) && TextUtils.isEmpty(this.mPhoneticGiven) && TextUtils.isEmpty(this.mPhoneticMiddle);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(this.mGiven)) {
                builderNewInsert.withValue("data2", this.mGiven);
            }
            if (!TextUtils.isEmpty(this.mFamily)) {
                builderNewInsert.withValue("data3", this.mFamily);
            }
            if (!TextUtils.isEmpty(this.mMiddle)) {
                builderNewInsert.withValue("data5", this.mMiddle);
            }
            if (!TextUtils.isEmpty(this.mPrefix)) {
                builderNewInsert.withValue("data4", this.mPrefix);
            }
            if (!TextUtils.isEmpty(this.mSuffix)) {
                builderNewInsert.withValue("data6", this.mSuffix);
            }
            boolean z = false;
            boolean z2 = true;
            if (!TextUtils.isEmpty(this.mPhoneticGiven)) {
                builderNewInsert.withValue("data7", this.mPhoneticGiven);
                z = true;
            }
            if (!TextUtils.isEmpty(this.mPhoneticFamily)) {
                builderNewInsert.withValue("data9", this.mPhoneticFamily);
                z = true;
            }
            if (TextUtils.isEmpty(this.mPhoneticMiddle)) {
                z2 = z;
            } else {
                builderNewInsert.withValue("data8", this.mPhoneticMiddle);
            }
            if (!z2) {
                builderNewInsert.withValue("data7", this.mSortString);
            }
            builderNewInsert.withValue("data1", this.displayName);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mFamily) && TextUtils.isEmpty(this.mMiddle) && TextUtils.isEmpty(this.mGiven) && TextUtils.isEmpty(this.mPrefix) && TextUtils.isEmpty(this.mSuffix) && TextUtils.isEmpty(this.mFormatted) && TextUtils.isEmpty(this.mPhoneticFamily) && TextUtils.isEmpty(this.mPhoneticMiddle) && TextUtils.isEmpty(this.mPhoneticGiven) && TextUtils.isEmpty(this.mSortString);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NameData)) {
                return false;
            }
            NameData nameData = (NameData) obj;
            return TextUtils.equals(this.mFamily, nameData.mFamily) && TextUtils.equals(this.mMiddle, nameData.mMiddle) && TextUtils.equals(this.mGiven, nameData.mGiven) && TextUtils.equals(this.mPrefix, nameData.mPrefix) && TextUtils.equals(this.mSuffix, nameData.mSuffix) && TextUtils.equals(this.mFormatted, nameData.mFormatted) && TextUtils.equals(this.mPhoneticFamily, nameData.mPhoneticFamily) && TextUtils.equals(this.mPhoneticMiddle, nameData.mPhoneticMiddle) && TextUtils.equals(this.mPhoneticGiven, nameData.mPhoneticGiven) && TextUtils.equals(this.mSortString, nameData.mSortString);
        }

        public int hashCode() {
            String[] strArr = {this.mFamily, this.mMiddle, this.mGiven, this.mPrefix, this.mSuffix, this.mFormatted, this.mPhoneticFamily, this.mPhoneticMiddle, this.mPhoneticGiven, this.mSortString};
            int iHashCode = 0;
            for (int i = 0; i < 10; i++) {
                String str = strArr[i];
                iHashCode = (iHashCode * 31) + (str != null ? str.hashCode() : 0);
            }
            return iHashCode;
        }

        public String toString() {
            return String.format("family: %s, given: %s, middle: %s, prefix: %s, suffix: %s", this.mFamily, this.mGiven, this.mMiddle, this.mPrefix, this.mSuffix);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.NAME;
        }

        public String getFamily() {
            return this.mFamily;
        }

        public void setFamily(String str) {
            this.mFamily = str;
        }

        public String getMiddle() {
            return this.mMiddle;
        }

        public void setMiddle(String str) {
            this.mMiddle = str;
        }

        public String getGiven() {
            return this.mGiven;
        }

        public void setGiven(String str) {
            this.mGiven = str;
        }

        public String getPrefix() {
            return this.mPrefix;
        }

        public void setPrefix(String str) {
            this.mPrefix = str;
        }

        public String getSuffix() {
            return this.mSuffix;
        }

        public void setSuffix(String str) {
            this.mSuffix = str;
        }

        public String getFormatted() {
            return this.mFormatted;
        }

        public String getSortString() {
            return this.mSortString;
        }
    }

    public static class PhoneData implements EntryElement {
        private boolean mIsPrimary;
        private final String mLabel;
        private final String mNumber;
        private final int mType;

        public PhoneData(String str, int i, String str2, boolean z) {
            this.mNumber = str;
            this.mType = i;
            this.mLabel = str2;
            this.mIsPrimary = z;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/phone_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            builderNewInsert.withValue("data1", this.mNumber);
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNumber);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhoneData)) {
                return false;
            }
            PhoneData phoneData = (PhoneData) obj;
            return this.mType == phoneData.mType && TextUtils.equals(this.mNumber, phoneData.mNumber) && TextUtils.equals(this.mLabel, phoneData.mLabel) && this.mIsPrimary == phoneData.mIsPrimary;
        }

        public int hashCode() {
            int i = this.mType * 31;
            String str = this.mNumber;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mLabel;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
        }

        public String toString() {
            return String.format("type: %d, data: %s, label: %s, isPrimary: %s", Integer.valueOf(this.mType), this.mNumber, this.mLabel, Boolean.valueOf(this.mIsPrimary));
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.PHONE;
        }

        public String getNumber() {
            return this.mNumber;
        }

        public int getType() {
            return this.mType;
        }

        public String getLabel() {
            return this.mLabel;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class EmailData implements EntryElement {
        private final String mAddress;
        private final boolean mIsPrimary;
        private final String mLabel;
        private final int mType;

        public EmailData(String str, int i, String str2, boolean z) {
            this.mType = i;
            this.mAddress = str;
            this.mLabel = str2;
            this.mIsPrimary = z;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/email_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            builderNewInsert.withValue("data1", this.mAddress);
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAddress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmailData)) {
                return false;
            }
            EmailData emailData = (EmailData) obj;
            return this.mType == emailData.mType && TextUtils.equals(this.mAddress, emailData.mAddress) && TextUtils.equals(this.mLabel, emailData.mLabel) && this.mIsPrimary == emailData.mIsPrimary;
        }

        public int hashCode() {
            int i = this.mType * 31;
            String str = this.mAddress;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mLabel;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
        }

        public String toString() {
            return String.format("type: %d, data: %s, label: %s, isPrimary: %s", Integer.valueOf(this.mType), this.mAddress, this.mLabel, Boolean.valueOf(this.mIsPrimary));
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.EMAIL;
        }

        public String getAddress() {
            return this.mAddress;
        }

        public int getType() {
            return this.mType;
        }

        public String getLabel() {
            return this.mLabel;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class PostalData implements EntryElement {
        private static final int ADDR_MAX_DATA_SIZE = 7;
        private final String mCountry;
        private final String mExtendedAddress;
        private boolean mIsPrimary;
        private final String mLabel;
        private final String mLocalty;
        private final String mPobox;
        private final String mPostalCode;
        private final String mRegion;
        private final String mStreet;
        private final int mType;
        private int mVCardType;

        public PostalData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, boolean z, int i2) {
            this.mType = i;
            this.mPobox = str;
            this.mExtendedAddress = str2;
            this.mStreet = str3;
            this.mLocalty = str4;
            this.mRegion = str5;
            this.mPostalCode = str6;
            this.mCountry = str7;
            this.mLabel = str8;
            this.mIsPrimary = z;
            this.mVCardType = i2;
        }

        public static PostalData constructPostalData(List<String> list, int i, String str, boolean z, int i2) {
            String[] strArr = new String[7];
            int size = list.size();
            if (size > 7) {
                size = 7;
            }
            Iterator<String> it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                strArr[i3] = it.next();
                i3++;
                if (i3 >= size) {
                    break;
                }
            }
            while (i3 < 7) {
                strArr[i3] = null;
                i3++;
            }
            return new PostalData(strArr[0], strArr[1], strArr[2], strArr[3], strArr[4], strArr[5], strArr[6], i, str, z, i2);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            String str;
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/postal-address_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            if (TextUtils.isEmpty(this.mStreet)) {
                str = TextUtils.isEmpty(this.mExtendedAddress) ? null : this.mExtendedAddress;
            } else if (TextUtils.isEmpty(this.mExtendedAddress)) {
                str = this.mStreet;
            } else {
                str = this.mStreet + " " + this.mExtendedAddress;
            }
            builderNewInsert.withValue("data5", this.mPobox);
            builderNewInsert.withValue("data4", str);
            builderNewInsert.withValue("data7", this.mLocalty);
            builderNewInsert.withValue("data8", this.mRegion);
            builderNewInsert.withValue("data9", this.mPostalCode);
            builderNewInsert.withValue("data10", this.mCountry);
            builderNewInsert.withValue("data1", getFormattedAddress(this.mVCardType));
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        public String getFormattedAddress(int i) {
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            String[] strArr = {this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry};
            if (VCardConfig.isJapaneseDevice(i)) {
                for (int i2 = 6; i2 >= 0; i2--) {
                    String str = strArr[i2];
                    if (!TextUtils.isEmpty(str)) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(' ');
                        }
                        sb.append(str);
                    }
                }
            } else {
                for (int i3 = 0; i3 < 7; i3++) {
                    String str2 = strArr[i3];
                    if (!TextUtils.isEmpty(str2)) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(' ');
                        }
                        sb.append(str2);
                    }
                }
            }
            return sb.toString().trim();
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mPobox) && TextUtils.isEmpty(this.mExtendedAddress) && TextUtils.isEmpty(this.mStreet) && TextUtils.isEmpty(this.mLocalty) && TextUtils.isEmpty(this.mRegion) && TextUtils.isEmpty(this.mPostalCode) && TextUtils.isEmpty(this.mCountry);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PostalData)) {
                return false;
            }
            PostalData postalData = (PostalData) obj;
            int i = this.mType;
            return i == postalData.mType && (i != 0 || TextUtils.equals(this.mLabel, postalData.mLabel)) && this.mIsPrimary == postalData.mIsPrimary && TextUtils.equals(this.mPobox, postalData.mPobox) && TextUtils.equals(this.mExtendedAddress, postalData.mExtendedAddress) && TextUtils.equals(this.mStreet, postalData.mStreet) && TextUtils.equals(this.mLocalty, postalData.mLocalty) && TextUtils.equals(this.mRegion, postalData.mRegion) && TextUtils.equals(this.mPostalCode, postalData.mPostalCode) && TextUtils.equals(this.mCountry, postalData.mCountry);
        }

        public int hashCode() {
            int i = this.mType * 31;
            String str = this.mLabel;
            int iHashCode = ((i + (str != null ? str.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
            String[] strArr = {this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry};
            for (int i2 = 0; i2 < 7; i2++) {
                String str2 = strArr[i2];
                iHashCode = (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
            }
            return iHashCode;
        }

        public String toString() {
            return String.format("type: %d, label: %s, isPrimary: %s, pobox: %s, extendedAddress: %s, street: %s, localty: %s, region: %s, postalCode %s, country: %s", Integer.valueOf(this.mType), this.mLabel, Boolean.valueOf(this.mIsPrimary), this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.POSTAL_ADDRESS;
        }

        public String getPobox() {
            return this.mPobox;
        }

        public String getExtendedAddress() {
            return this.mExtendedAddress;
        }

        public String getStreet() {
            return this.mStreet;
        }

        public String getLocalty() {
            return this.mLocalty;
        }

        public String getRegion() {
            return this.mRegion;
        }

        public String getPostalCode() {
            return this.mPostalCode;
        }

        public String getCountry() {
            return this.mCountry;
        }

        public int getType() {
            return this.mType;
        }

        public String getLabel() {
            return this.mLabel;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class OrganizationData implements EntryElement {
        private String mDepartmentName;
        private boolean mIsPrimary;
        private String mOrganizationName;
        private final String mPhoneticName;
        private String mTitle;
        private final int mType;

        public OrganizationData(String str, String str2, String str3, String str4, int i, boolean z) {
            this.mType = i;
            this.mOrganizationName = str;
            this.mDepartmentName = str2;
            this.mTitle = str3;
            this.mPhoneticName = str4;
            this.mIsPrimary = z;
        }

        public String getFormattedString() {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.mOrganizationName)) {
                sb.append(this.mOrganizationName);
            }
            if (!TextUtils.isEmpty(this.mDepartmentName)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.mDepartmentName);
            }
            if (!TextUtils.isEmpty(this.mTitle)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.mTitle);
            }
            return sb.toString();
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/organization");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            String str = this.mOrganizationName;
            if (str != null) {
                builderNewInsert.withValue("data1", str);
            }
            String str2 = this.mDepartmentName;
            if (str2 != null) {
                builderNewInsert.withValue("data5", str2);
            }
            String str3 = this.mTitle;
            if (str3 != null) {
                builderNewInsert.withValue("data4", str3);
            }
            String str4 = this.mPhoneticName;
            if (str4 != null) {
                builderNewInsert.withValue("data8", str4);
            }
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mOrganizationName) && TextUtils.isEmpty(this.mDepartmentName) && TextUtils.isEmpty(this.mTitle) && TextUtils.isEmpty(this.mPhoneticName);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OrganizationData)) {
                return false;
            }
            OrganizationData organizationData = (OrganizationData) obj;
            return this.mType == organizationData.mType && TextUtils.equals(this.mOrganizationName, organizationData.mOrganizationName) && TextUtils.equals(this.mDepartmentName, organizationData.mDepartmentName) && TextUtils.equals(this.mTitle, organizationData.mTitle) && this.mIsPrimary == organizationData.mIsPrimary;
        }

        public int hashCode() {
            int i = this.mType * 31;
            String str = this.mOrganizationName;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mDepartmentName;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.mTitle;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
        }

        public String toString() {
            return String.format("type: %d, organization: %s, department: %s, title: %s, isPrimary: %s", Integer.valueOf(this.mType), this.mOrganizationName, this.mDepartmentName, this.mTitle, Boolean.valueOf(this.mIsPrimary));
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.ORGANIZATION;
        }

        public String getOrganizationName() {
            return this.mOrganizationName;
        }

        public String getDepartmentName() {
            return this.mDepartmentName;
        }

        public String getTitle() {
            return this.mTitle;
        }

        public String getPhoneticName() {
            return this.mPhoneticName;
        }

        public int getType() {
            return this.mType;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class ImData implements EntryElement {
        private final String mAddress;
        private final String mCustomProtocol;
        private final boolean mIsPrimary;
        private final int mProtocol;
        private final int mType;

        public ImData(int i, String str, String str2, int i2, boolean z) {
            this.mProtocol = i;
            this.mCustomProtocol = str;
            this.mType = i2;
            this.mAddress = str2;
            this.mIsPrimary = z;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/im");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            builderNewInsert.withValue("data5", Integer.valueOf(this.mProtocol));
            builderNewInsert.withValue("data1", this.mAddress);
            if (this.mProtocol == -1) {
                builderNewInsert.withValue("data6", this.mCustomProtocol);
            }
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAddress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImData)) {
                return false;
            }
            ImData imData = (ImData) obj;
            return this.mType == imData.mType && this.mProtocol == imData.mProtocol && TextUtils.equals(this.mCustomProtocol, imData.mCustomProtocol) && TextUtils.equals(this.mAddress, imData.mAddress) && this.mIsPrimary == imData.mIsPrimary;
        }

        public int hashCode() {
            int i = ((this.mType * 31) + this.mProtocol) * 31;
            String str = this.mCustomProtocol;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mAddress;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
        }

        public String toString() {
            return String.format("type: %d, protocol: %d, custom_protcol: %s, data: %s, isPrimary: %s", Integer.valueOf(this.mType), Integer.valueOf(this.mProtocol), this.mCustomProtocol, this.mAddress, Boolean.valueOf(this.mIsPrimary));
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.IM;
        }

        public String getAddress() {
            return this.mAddress;
        }

        public int getProtocol() {
            return this.mProtocol;
        }

        public String getCustomProtocol() {
            return this.mCustomProtocol;
        }

        public int getType() {
            return this.mType;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class PhotoData implements EntryElement {
        private final byte[] mBytes;
        private final String mFormat;
        private Integer mHashCode = null;
        private final boolean mIsPrimary;

        public PhotoData(String str, byte[] bArr, boolean z) {
            this.mFormat = str;
            this.mBytes = bArr;
            this.mIsPrimary = z;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/photo");
            builderNewInsert.withValue("data15", this.mBytes);
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            byte[] bArr = this.mBytes;
            return bArr == null || bArr.length == 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhotoData)) {
                return false;
            }
            PhotoData photoData = (PhotoData) obj;
            return TextUtils.equals(this.mFormat, photoData.mFormat) && Arrays.equals(this.mBytes, photoData.mBytes) && this.mIsPrimary == photoData.mIsPrimary;
        }

        public int hashCode() {
            Integer num = this.mHashCode;
            if (num != null) {
                return num.intValue();
            }
            String str = this.mFormat;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            byte[] bArr = this.mBytes;
            if (bArr != null) {
                for (byte b : bArr) {
                    iHashCode += b;
                }
            }
            int i = (iHashCode * 31) + (this.mIsPrimary ? 1231 : 1237);
            this.mHashCode = Integer.valueOf(i);
            return i;
        }

        public String toString() {
            return String.format("format: %s: size: %d, isPrimary: %s", this.mFormat, Integer.valueOf(this.mBytes.length), Boolean.valueOf(this.mIsPrimary));
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public final EntryLabel getEntryLabel() {
            return EntryLabel.PHOTO;
        }

        public String getFormat() {
            return this.mFormat;
        }

        public byte[] getBytes() {
            return this.mBytes;
        }

        public boolean isPrimary() {
            return this.mIsPrimary;
        }
    }

    public static class NicknameData implements EntryElement {
        private final String mNickname;

        public NicknameData(String str) {
            this.mNickname = str;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/nickname");
            builderNewInsert.withValue("data2", 1);
            builderNewInsert.withValue("data1", this.mNickname);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNickname);
        }

        public boolean equals(Object obj) {
            if (obj instanceof NicknameData) {
                return TextUtils.equals(this.mNickname, ((NicknameData) obj).mNickname);
            }
            return false;
        }

        public int hashCode() {
            String str = this.mNickname;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "nickname: " + this.mNickname;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.NICKNAME;
        }

        public String getNickname() {
            return this.mNickname;
        }
    }

    public static class NoteData implements EntryElement {
        public final String mNote;

        public NoteData(String str) {
            this.mNote = str;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/note");
            builderNewInsert.withValue("data1", this.mNote);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNote);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof NoteData) {
                return TextUtils.equals(this.mNote, ((NoteData) obj).mNote);
            }
            return false;
        }

        public int hashCode() {
            String str = this.mNote;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "note: " + this.mNote;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.NOTE;
        }

        public String getNote() {
            return this.mNote;
        }
    }

    public static class WebsiteData implements EntryElement {
        private final String mWebsite;

        public WebsiteData(String str) {
            this.mWebsite = str;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/website");
            builderNewInsert.withValue("data1", this.mWebsite);
            builderNewInsert.withValue("data2", 1);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mWebsite);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof WebsiteData) {
                return TextUtils.equals(this.mWebsite, ((WebsiteData) obj).mWebsite);
            }
            return false;
        }

        public int hashCode() {
            String str = this.mWebsite;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "website: " + this.mWebsite;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.WEBSITE;
        }

        public String getWebsite() {
            return this.mWebsite;
        }
    }

    public static class BirthdayData implements EntryElement {
        private final String mBirthday;

        public BirthdayData(String str) {
            this.mBirthday = str;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/contact_event");
            builderNewInsert.withValue("data1", this.mBirthday);
            builderNewInsert.withValue("data2", 3);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mBirthday);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BirthdayData) {
                return TextUtils.equals(this.mBirthday, ((BirthdayData) obj).mBirthday);
            }
            return false;
        }

        public int hashCode() {
            String str = this.mBirthday;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "birthday: " + this.mBirthday;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.BIRTHDAY;
        }

        public String getBirthday() {
            return this.mBirthday;
        }
    }

    public static class AnniversaryData implements EntryElement {
        private final String mAnniversary;

        public AnniversaryData(String str) {
            this.mAnniversary = str;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/contact_event");
            builderNewInsert.withValue("data1", this.mAnniversary);
            builderNewInsert.withValue("data2", 1);
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAnniversary);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AnniversaryData) {
                return TextUtils.equals(this.mAnniversary, ((AnniversaryData) obj).mAnniversary);
            }
            return false;
        }

        public int hashCode() {
            String str = this.mAnniversary;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "anniversary: " + this.mAnniversary;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.ANNIVERSARY;
        }

        public String getAnniversary() {
            return this.mAnniversary;
        }
    }

    public static class SipData implements EntryElement {
        private final String mAddress;
        private final boolean mIsPrimary;
        private final String mLabel;
        private final int mType;

        public SipData(String str, int i, String str2, boolean z) {
            if (str.startsWith("sip:")) {
                this.mAddress = str.substring(4);
            } else {
                this.mAddress = str;
            }
            this.mType = i;
            this.mLabel = str2;
            this.mIsPrimary = z;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/sip_address");
            builderNewInsert.withValue("data1", this.mAddress);
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            boolean z = this.mIsPrimary;
            if (z) {
                builderNewInsert.withValue("is_primary", Boolean.valueOf(z));
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAddress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SipData)) {
                return false;
            }
            SipData sipData = (SipData) obj;
            return this.mType == sipData.mType && TextUtils.equals(this.mLabel, sipData.mLabel) && TextUtils.equals(this.mAddress, sipData.mAddress) && this.mIsPrimary == sipData.mIsPrimary;
        }

        public int hashCode() {
            int i = this.mType * 31;
            String str = this.mLabel;
            int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.mAddress;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.mIsPrimary ? 1231 : 1237);
        }

        public String toString() {
            return "sip: " + this.mAddress;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.SIP;
        }

        public String getAddress() {
            return this.mAddress;
        }

        public int getType() {
            return this.mType;
        }

        public String getLabel() {
            return this.mLabel;
        }
    }

    public static class AndroidCustomData implements EntryElement {
        private final List<String> mDataList;
        private final String mMimeType;

        public AndroidCustomData(String str, List<String> list) {
            this.mMimeType = str;
            this.mDataList = list;
        }

        public static AndroidCustomData constructAndroidCustomData(List<String> list) {
            List<String> listSubList;
            String str = null;
            if (list == null) {
                listSubList = null;
            } else if (list.size() < 2) {
                str = list.get(0);
                listSubList = null;
            } else {
                int size = list.size() < 16 ? list.size() : 16;
                str = list.get(0);
                listSubList = list.subList(1, size);
            }
            return new AndroidCustomData(str, listSubList);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", this.mMimeType);
            for (int i2 = 0; i2 < this.mDataList.size(); i2++) {
                String str = this.mDataList.get(i2);
                if (!TextUtils.isEmpty(str)) {
                    builderNewInsert.withValue("data" + (i2 + 1), str);
                }
            }
            list.add(builderNewInsert.build());
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public boolean isEmpty() {
            List<String> list;
            return TextUtils.isEmpty(this.mMimeType) || (list = this.mDataList) == null || list.size() == 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AndroidCustomData)) {
                return false;
            }
            AndroidCustomData androidCustomData = (AndroidCustomData) obj;
            if (!TextUtils.equals(this.mMimeType, androidCustomData.mMimeType)) {
                return false;
            }
            List<String> list = this.mDataList;
            if (list == null) {
                return androidCustomData.mDataList == null;
            }
            int size = list.size();
            if (size != androidCustomData.mDataList.size()) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (!TextUtils.equals(this.mDataList.get(i), androidCustomData.mDataList.get(i))) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            String str = this.mMimeType;
            int iHashCode = str != null ? str.hashCode() : 0;
            List<String> list = this.mDataList;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
                }
            }
            return iHashCode;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("android-custom: " + this.mMimeType + ", data: ");
            List<String> list = this.mDataList;
            sb.append(list == null ? "null" : Arrays.toString(list.toArray()));
            return sb.toString();
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElement
        public EntryLabel getEntryLabel() {
            return EntryLabel.ANDROID_CUSTOM;
        }

        public String getMimeType() {
            return this.mMimeType;
        }

        public List<String> getDataList() {
            return this.mDataList;
        }
    }

    public static class IsIgnorableIterator implements EntryElementIterator {
        private boolean mEmpty;

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupEnded() {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupStarted(EntryLabel entryLabel) {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationEnded() {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationStarted() {
        }

        private IsIgnorableIterator() {
            this.mEmpty = true;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public boolean onElement(EntryElement entryElement) {
            if (entryElement.isEmpty()) {
                return true;
            }
            this.mEmpty = false;
            return false;
        }

        public boolean getResult() {
            return this.mEmpty;
        }
    }

    private class ToStringIterator implements EntryElementIterator {
        private StringBuilder mBuilder;
        private boolean mFirstElement;

        private ToStringIterator() {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationStarted() {
            StringBuilder sb = new StringBuilder();
            this.mBuilder = sb;
            sb.append("[[hash: " + VCardEntry.this.hashCode() + Constants.NLINE_CHAR);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupStarted(EntryLabel entryLabel) {
            this.mBuilder.append(entryLabel.toString() + ": ");
            this.mFirstElement = true;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public boolean onElement(EntryElement entryElement) {
            if (!this.mFirstElement) {
                this.mBuilder.append(", ");
                this.mFirstElement = false;
            }
            this.mBuilder.append("[").append(entryElement.toString()).append("]");
            return true;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupEnded() {
            this.mBuilder.append(Constants.NLINE_CHAR);
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationEnded() {
            this.mBuilder.append("]]\n");
        }

        public String toString() {
            return this.mBuilder.toString();
        }
    }

    private static class InsertOperationConstrutor implements EntryElementIterator {
        private final int mBackReferenceIndex;
        private final List<ContentProviderOperation> mOperationList;

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupEnded() {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onElementGroupStarted(EntryLabel entryLabel) {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationEnded() {
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public void onIterationStarted() {
        }

        public InsertOperationConstrutor(List<ContentProviderOperation> list, int i) {
            this.mOperationList = list;
            this.mBackReferenceIndex = i;
        }

        @Override // com.zui.notes.main.common.share.vcard.VCardEntry.EntryElementIterator
        public boolean onElement(EntryElement entryElement) {
            if (entryElement.isEmpty()) {
                return true;
            }
            entryElement.constructInsertOperation(this.mOperationList, this.mBackReferenceIndex);
            return true;
        }
    }
}
