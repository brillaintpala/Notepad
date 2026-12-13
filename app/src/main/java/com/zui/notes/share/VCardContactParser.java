package com.zui.notes.share;

import android.content.Context;
import android.util.Log;
import com.zui.notes.main.common.global.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VCardContactParser {
    private static final String TAG = "VCardContactParser";
    private Context mContext;
    public String name = "";
    public List<String> numbers = new ArrayList();
    public List<String> emails = new ArrayList();
    public List<String> organizations = new ArrayList();
    public List<String> websites = new ArrayList();
    public List<String> addresses = new ArrayList();
    public List<String> notes = new ArrayList();

    public VCardContactParser(Context context) {
        this.mContext = context;
    }

    protected void reset() {
        this.name = "";
        this.numbers.clear();
        this.emails.clear();
        this.organizations.clear();
        this.websites.clear();
        this.addresses.clear();
        this.notes.clear();
    }

    public boolean isEmptyContact() {
        if (!this.numbers.isEmpty() || !this.emails.isEmpty() || !this.organizations.isEmpty() || !this.name.isEmpty() || !this.websites.isEmpty() || !this.addresses.isEmpty() || !this.notes.isEmpty()) {
            return false;
        }
        Log.d(TAG, "isEMpty");
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.name;
        if (str != null && !str.equals("")) {
            sb.append(this.mContext.getString(R.string.contact_name) + ": " + this.name);
            sb.append(Constants.NLINE_CHAR);
        }
        if (!this.numbers.isEmpty()) {
            if (this.numbers.size() > 1) {
                Iterator<String> it = this.numbers.iterator();
                int i = 1;
                while (it.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_phone) + i + ": " + it.next());
                    sb.append(Constants.NLINE_CHAR);
                    i++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_phone) + ": " + this.numbers.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        if (!this.emails.isEmpty()) {
            if (this.emails.size() > 1) {
                Iterator<String> it2 = this.emails.iterator();
                int i2 = 1;
                while (it2.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_email) + i2 + ": " + it2.next());
                    sb.append(Constants.NLINE_CHAR);
                    i2++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_email) + ": " + this.emails.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        if (!this.organizations.isEmpty()) {
            if (this.organizations.size() > 1) {
                Iterator<String> it3 = this.organizations.iterator();
                int i3 = 1;
                while (it3.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_organization) + i3 + ": " + it3.next());
                    sb.append(Constants.NLINE_CHAR);
                    i3++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_organization) + ": " + this.organizations.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        if (!this.websites.isEmpty()) {
            if (this.websites.size() > 1) {
                Iterator<String> it4 = this.websites.iterator();
                int i4 = 1;
                while (it4.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_website) + i4 + ": " + it4.next());
                    sb.append(Constants.NLINE_CHAR);
                    i4++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_website) + ": " + this.websites.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        if (!this.addresses.isEmpty()) {
            if (this.addresses.size() > 1) {
                Iterator<String> it5 = this.addresses.iterator();
                int i5 = 1;
                while (it5.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_address) + i5 + ": " + it5.next());
                    sb.append(Constants.NLINE_CHAR);
                    i5++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_address) + ": " + this.addresses.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        if (!this.notes.isEmpty()) {
            if (this.notes.size() > 1) {
                Iterator<String> it6 = this.notes.iterator();
                int i6 = 1;
                while (it6.hasNext()) {
                    sb.append(this.mContext.getString(R.string.contact_note) + i6 + ": " + it6.next());
                    sb.append(Constants.NLINE_CHAR);
                    i6++;
                }
            } else {
                sb.append(this.mContext.getString(R.string.contact_note) + ": " + this.notes.get(0));
                sb.append(Constants.NLINE_CHAR);
            }
        }
        return sb.toString();
    }
}
