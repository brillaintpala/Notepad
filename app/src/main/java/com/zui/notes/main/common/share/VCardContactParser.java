package com.zui.notes.main.common.share;

import android.util.Log;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VCardContactParser {
    private static final String TAG = "VCardContactParser";
    public List<String> addresses = new ArrayList();
    public List<String> emails = new ArrayList();
    public String name = "";
    public List<String> notes = new ArrayList();
    public List<String> numbers = new ArrayList();
    public List<String> organizations = new ArrayList();
    public List<String> websites = new ArrayList();

    public void reset() {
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
        if (str != null && !"".equals(str)) {
            sb.append(MainApplication.getInstance().getString(R.string.contact_name)).append(": ").append(this.name).append(Constants.NLINE_CHAR);
        }
        toStringAppend(sb, this.numbers, R.string.contact_phone);
        toStringAppend(sb, this.emails, R.string.contact_email);
        toStringAppend(sb, this.organizations, R.string.contact_organization);
        toStringAppend(sb, this.websites, R.string.contact_website);
        toStringAppend(sb, this.addresses, R.string.contact_address);
        toStringAppend(sb, this.notes, R.string.contact_note);
        return sb.toString();
    }

    private void toStringAppend(StringBuilder sb, List<String> list, int i) {
        if (list.isEmpty()) {
            return;
        }
        if (list.size() > 1) {
            Iterator<String> it = list.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                sb.append(MainApplication.getInstance().getString(i)).append(i2).append(": ").append(it.next());
                sb.append(Constants.NLINE_CHAR);
                i2++;
            }
            return;
        }
        sb.append(MainApplication.getInstance().getString(i)).append(": ").append(list.get(0)).append(Constants.NLINE_CHAR);
    }
}
