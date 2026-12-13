package com.zui.notes.main.common.share.vcard;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class VCardProperty {
    private static final String LOG_TAG = "vCard";
    private byte[] mByteValue;
    private List<String> mGroupList;
    private String mName;
    private Map<String, Collection<String>> mParameterMap = new HashMap();
    private String mRawValue;
    private List<String> mValueList;

    public void addGroup(String str) {
        if (this.mGroupList == null) {
            this.mGroupList = new ArrayList();
        }
        this.mGroupList.add(str);
    }

    public void setParameter(String str, String str2) {
        this.mParameterMap.clear();
        addParameter(str, str2);
    }

    public void addParameter(String str, String str2) {
        Collection<String> arrayList;
        if (!this.mParameterMap.containsKey(str)) {
            if (str.equals("TYPE")) {
                arrayList = new HashSet<>();
            } else {
                arrayList = new ArrayList<>();
            }
            this.mParameterMap.put(str, arrayList);
        } else {
            arrayList = this.mParameterMap.get(str);
        }
        arrayList.add(str2);
    }

    public void setValues(String... strArr) {
        this.mValueList = Arrays.asList(strArr);
    }

    public void setValues(List<String> list) {
        this.mValueList = list;
    }

    public void addValues(String... strArr) {
        List<String> list = this.mValueList;
        if (list == null) {
            this.mValueList = Arrays.asList(strArr);
        } else {
            list.addAll(Arrays.asList(strArr));
        }
    }

    public void addValues(List<String> list) {
        List<String> list2 = this.mValueList;
        if (list2 == null) {
            this.mValueList = new ArrayList(list);
        } else {
            list2.addAll(list);
        }
    }

    public String getName() {
        return this.mName;
    }

    public void setName(String str) {
        String str2 = this.mName;
        if (str2 != null) {
            Log.w(LOG_TAG, String.format("Property name is re-defined (existing: %s, requested: %s", str2, str));
        }
        this.mName = str;
    }

    public List<String> getGroupList() {
        return this.mGroupList;
    }

    public Map<String, Collection<String>> getParameterMap() {
        return this.mParameterMap;
    }

    public Collection<String> getParameters(String str) {
        return this.mParameterMap.get(str);
    }

    public String getRawValue() {
        return this.mRawValue;
    }

    public void setRawValue(String str) {
        this.mRawValue = str;
    }

    public List<String> getValueList() {
        return this.mValueList;
    }

    public byte[] getByteValue() {
        return this.mByteValue;
    }

    public void setByteValue(byte[] bArr) {
        this.mByteValue = bArr;
    }
}
