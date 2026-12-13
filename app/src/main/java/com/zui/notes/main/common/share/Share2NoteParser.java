package com.zui.notes.main.common.share;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.widget.Toast;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.share.vcard.VCardEntry;
import com.zui.notes.main.common.share.vcard.VCardInterpreter;
import com.zui.notes.main.common.share.vcard.VCardParser_V21;
import com.zui.notes.main.common.share.vcard.VCardProperty;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.Logger;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Share2NoteParser {
    private static final int MAX_CONTACTS_COUNT_CAN_SHARE = 20;
    private static final String SHARE_CONTACT_ID = "contactId";
    private static final String TAG = "Share2NoteParser";
    private static final String isMeKey = "userProfile";
    private final Activity activity;
    private String imageUri = null;
    private final Intent intent;
    private boolean isImage;
    private String plainText;

    public Share2NoteParser(Activity activity, Intent intent) {
        this.activity = activity;
        this.intent = intent;
    }

    public boolean parse() {
        String type = this.intent.getType();
        if (type.equals("text/x-vcard")) {
            this.plainText = parseVcfText();
        } else if (type.equals("text/plain") || type.startsWith("text/") || type.equals("*/*")) {
            this.plainText = parsePlainText();
        } else if (type.startsWith("image/")) {
            this.isImage = true;
            Uri uri = (Uri) this.intent.getParcelableExtra("android.intent.extra.STREAM");
            Logger.d("parse :: uri = " + uri);
            if (uri != null) {
                this.imageUri = uri.toString();
            }
        }
        return true;
    }

    private String parseVcfText() {
        int iAvailable;
        Uri uri = (Uri) this.intent.getParcelableExtra("android.intent.extra.STREAM");
        final StringBuffer stringBuffer = new StringBuffer();
        if (uri != null) {
            Logger.d("parseVcfText :: textUri = " + uri);
            try {
                try {
                    InputStream inputStreamOpenInputStream = this.activity.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null && (iAvailable = inputStreamOpenInputStream.available()) > 20000) {
                        Logger.d("parseVcfText uriText is too long to share!!! " + iAvailable);
                        Toast.makeText(this.activity.getBaseContext(), R.string.can_not_share_more_text, 0).show();
                        addFailType(new HashMap<>(), "type", "4");
                        IOUtils.closeQuietly(inputStreamOpenInputStream);
                        return "";
                    }
                    VCardParser_V21 vCardParser_V21 = new VCardParser_V21();
                    vCardParser_V21.addInterpreter(new VCardInterpreter() { // from class: com.zui.notes.main.common.share.Share2NoteParser.1
                        @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
                        public void onEntryEnded() {
                        }

                        @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
                        public void onEntryStarted() {
                        }

                        @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
                        public void onVCardStarted() {
                            Logger.d("onVCardStarted :: ");
                        }

                        @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
                        public void onVCardEnded() {
                            Logger.d("onVCardEnded ::  ");
                        }

                        @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
                        public void onPropertyCreated(VCardProperty vCardProperty) {
                            VCardEntry vCardEntry = new VCardEntry();
                            vCardEntry.addProperty(vCardProperty);
                            vCardEntry.isIgnorable();
                            VCardContactParser vCardContactParser = new VCardContactParser();
                            Logger.d("onPropertyCreated :: nameData  formatted :: " + vCardEntry.getBirthday());
                            List<VCardEntry.EmailData> emailList = vCardEntry.getEmailList();
                            if (emailList != null) {
                                for (int i = 0; i < emailList.size(); i++) {
                                    vCardContactParser.emails.add(emailList.get(i).getAddress());
                                }
                            }
                            VCardEntry.NameData nameData = vCardEntry.getNameData();
                            if (nameData != null) {
                                String formatted = nameData.getFormatted();
                                if (!TextUtils.isEmpty(formatted)) {
                                    vCardContactParser.name = formatted;
                                    Logger.d("onPropertyCreated :: nameData  formatted :: " + formatted);
                                }
                            }
                            List<VCardEntry.NoteData> notes = vCardEntry.getNotes();
                            if (notes != null) {
                                for (int i2 = 0; i2 < notes.size(); i2++) {
                                    vCardContactParser.notes.add(notes.get(i2).getNote());
                                    Logger.d("onPropertyCreated :: notes  :: " + notes.get(i2).getNote());
                                }
                            }
                            List<VCardEntry.OrganizationData> organizationList = vCardEntry.getOrganizationList();
                            if (organizationList != null) {
                                for (int i3 = 0; i3 < organizationList.size(); i3++) {
                                    vCardContactParser.organizations.add(organizationList.get(i3).getFormattedString());
                                }
                            }
                            List<VCardEntry.PhoneData> phoneList = vCardEntry.getPhoneList();
                            if (phoneList != null && phoneList.size() > 0) {
                                for (int i4 = 0; i4 < phoneList.size(); i4++) {
                                    vCardContactParser.numbers.add(phoneList.get(i4).getNumber());
                                }
                            }
                            List<VCardEntry.PostalData> postalList = vCardEntry.getPostalList();
                            if (postalList != null && postalList.size() > 0) {
                                for (int i5 = 0; i5 < postalList.size(); i5++) {
                                    vCardContactParser.addresses.add(postalList.get(i5).getFormattedAddress(0));
                                }
                            }
                            List<VCardEntry.WebsiteData> websiteList = vCardEntry.getWebsiteList();
                            if (websiteList != null && websiteList.size() > 0) {
                                for (int i6 = 0; i6 < websiteList.size(); i6++) {
                                    vCardContactParser.websites.add(websiteList.get(i6).getWebsite());
                                }
                            }
                            stringBuffer.append(vCardContactParser.toString());
                        }
                    });
                    vCardParser_V21.parse(inputStreamOpenInputStream);
                    Logger.d("parseVcfText :: cardContactParser.toString(); :: " + stringBuffer.toString());
                    IOUtils.closeQuietly(inputStreamOpenInputStream);
                } catch (Exception e) {
                    Logger.e("parseVcfText :: error :: " + e.toString());
                    IOUtils.closeQuietly(null);
                }
            } catch (Throwable th) {
                IOUtils.closeQuietly(null);
                throw th;
            }
        }
        return stringBuffer.toString();
    }

    private void addFailType(HashMap<String, String> map, String str, String str2) {
        map.put(str, str2);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO132, map);
        Logger.d("notesBigData zno132 addMap: " + map);
    }

    public boolean isImage() {
        return this.isImage;
    }

    public String getData() {
        return this.isImage ? this.imageUri : this.plainText;
    }

    private String parsePlainText() {
        String stringExtra = this.intent.getStringExtra("android.intent.extra.TEXT");
        if (TextUtils.isEmpty(stringExtra)) {
            CharSequence charSequenceExtra = this.intent.getCharSequenceExtra("android.intent.extra.TEXT");
            Logger.d(" parse charSequence = " + ((Object) charSequenceExtra));
            if (charSequenceExtra != null) {
                stringExtra = charSequenceExtra.toString();
                Logger.d(" sharedText = " + stringExtra);
            }
        }
        String str = "";
        if (TextUtils.isEmpty(stringExtra) || Utils.replaceBlank(stringExtra.replaceAll("￼", "").trim()).length() <= 20000) {
            if (!TextUtils.isEmpty(stringExtra)) {
                Logger.d("Share2NoteParser parsePlainText sharedText length:" + stringExtra.length());
            } else {
                Logger.d("Share2NoteParser parsePlainText sharedText is empty");
            }
            Uri uri = (Uri) this.intent.getParcelableExtra("android.intent.extra.STREAM");
            if (uri != null) {
                Logger.d("parsePlainText :: textUri = " + uri);
                InputStream inputStreamOpenInputStream = null;
                try {
                    try {
                        inputStreamOpenInputStream = this.activity.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            int iAvailable = inputStreamOpenInputStream.available();
                            if (iAvailable > 20000) {
                                Logger.d("parsePlainText uriText is too long to share!!! " + iAvailable);
                                Toast.makeText(this.activity.getBaseContext(), R.string.can_not_share_more_text, 0).show();
                                addFailType(new HashMap<>(), "type", "4");
                                IOUtils.closeQuietly(inputStreamOpenInputStream);
                                return "";
                            }
                            String strInputStream2Byte = Utils.inputStream2Byte(inputStreamOpenInputStream);
                            try {
                                Logger.d("parsePlainText :: uriText size = " + strInputStream2Byte.length());
                                str = strInputStream2Byte;
                            } catch (Exception e) {
                                str = strInputStream2Byte;
                                e = e;
                                Logger.e("parsePlainText :: error :: " + e.toString());
                                IOUtils.closeQuietly(inputStreamOpenInputStream);
                            }
                        }
                        IOUtils.closeQuietly(inputStreamOpenInputStream);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    IOUtils.closeQuietly(null);
                    throw th;
                }
            }
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(stringExtra)) {
                sb.append(stringExtra);
            }
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
            }
            return sb.toString();
        }
        Logger.d("parsePlainText sharedText is too long to share!!! " + stringExtra.length());
        Toast.makeText(this.activity.getBaseContext(), R.string.can_not_share_more_text, 0).show();
        addFailType(new HashMap<>(), "type", "4");
        return "";
    }

    private String getVCardText(String str, boolean z) {
        Uri uriWithAppendedPath;
        StringBuilder sb = new StringBuilder("");
        if (z) {
            uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.Profile.CONTENT_URI, "data");
        } else {
            uriWithAppendedPath = Uri.parse("content://com.android.contacts/data");
        }
        String[] strArrSplit = str.split(",");
        Logger.d("contactsIds length " + strArrSplit.length);
        if (strArrSplit.length > 20) {
            Toast.makeText(this.activity.getBaseContext(), R.string.can_not_share_more_contacts, 0).show();
            return "";
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            Cursor cursorQuery = this.activity.getContentResolver().query(uriWithAppendedPath, new String[]{"contact_id", "mimetype", "data1", "name_raw_contact_id", "raw_contact_id"}, "contact_id = " + strArrSplit[i], null, "sort_key");
            if (cursorQuery != null) {
                sb.append(getVCardString(cursorQuery));
                if (i != strArrSplit.length - 1) {
                    sb.append('\n');
                }
                cursorQuery.close();
            }
        }
        return sb.toString();
    }

    private String getVCardString(Cursor cursor) {
        VCardContactParser vCardContactParser = new VCardContactParser();
        String string = null;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(3);
            String string2 = cursor.getString(1);
            if ("vnd.android.cursor.item/name".equals(string2)) {
                vCardContactParser.name = cursor.getString(2);
                if (j == cursor.getLong(4)) {
                    string = cursor.getString(2);
                }
            }
            if ("vnd.android.cursor.item/phone_v2".equals(string2)) {
                String string3 = cursor.getString(2);
                if (!TextUtils.isEmpty(string3)) {
                    vCardContactParser.numbers.add(string3.replace(" ", ""));
                }
            }
            if ("vnd.android.cursor.item/email_v2".equals(string2)) {
                String string4 = cursor.getString(2);
                if (!TextUtils.isEmpty(string4)) {
                    vCardContactParser.emails.add(string4);
                }
            }
            if ("vnd.android.cursor.item/organization".equals(string2)) {
                String string5 = cursor.getString(2);
                if (!TextUtils.isEmpty(string5)) {
                    vCardContactParser.organizations.add(string5);
                }
            }
            if ("vnd.android.cursor.item/website".equals(string2)) {
                String string6 = cursor.getString(2);
                if (!TextUtils.isEmpty(string6)) {
                    vCardContactParser.websites.add(string6);
                }
            }
            if ("vnd.android.cursor.item/postal-address_v2".equals(string2)) {
                String string7 = cursor.getString(2);
                if (!TextUtils.isEmpty(string7)) {
                    vCardContactParser.addresses.add(string7);
                }
            }
            if ("vnd.android.cursor.item/note".equals(string2)) {
                String string8 = cursor.getString(2);
                if (!TextUtils.isEmpty(string8)) {
                    vCardContactParser.notes.add(string8);
                }
            }
            if (cursor.isLast() && string != null) {
                vCardContactParser.name = string;
            }
        }
        return vCardContactParser.toString();
    }
}
