package com.zui.notes.main.utils;

import android.content.Context;
import android.text.InputFilter;
import android.text.Spanned;
import com.zui.notes.main.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: EditTextLengthFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J:\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zui/notes/main/utils/EditTextLengthFilter;", "Landroid/text/InputFilter;", "context", "Landroid/content/Context;", "maxLength", "", "(Landroid/content/Context;I)V", "filter", "", "p0", "p1", "p2", "p3", "Landroid/text/Spanned;", "p4", "p5", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditTextLengthFilter implements InputFilter {
    private final Context context;
    private final int maxLength;

    public EditTextLengthFilter(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.maxLength = i;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence p0, int p1, int p2, Spanned p3, int p4, int p5) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        String strReplace = new Regex("￼").replace(p3.toString(), "");
        int length = strReplace.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strReplace.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (Utils.replaceBlank(strReplace.subSequence(i, length + 1).toString()).length() < this.maxLength) {
            return null;
        }
        Utils.showToast(this.context, R.string.note_too_long);
        return "";
    }
}
