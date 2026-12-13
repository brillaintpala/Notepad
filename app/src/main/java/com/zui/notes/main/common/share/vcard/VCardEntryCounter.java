package com.zui.notes.main.common.share.vcard;

/* JADX INFO: loaded from: classes2.dex */
public class VCardEntryCounter implements VCardInterpreter {
    private int mCount;

    @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
    public void onEntryStarted() {
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
    public void onPropertyCreated(VCardProperty vCardProperty) {
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
    public void onVCardEnded() {
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
    public void onVCardStarted() {
    }

    public int getCount() {
        return this.mCount;
    }

    @Override // com.zui.notes.main.common.share.vcard.VCardInterpreter
    public void onEntryEnded() {
        this.mCount++;
    }
}
