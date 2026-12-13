package com.zui.notes.main.ui.edit.spans;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;
import androidx.core.net.MailTo;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.HashMap;
import zui.app.ActionDialog;

/* JADX INFO: loaded from: classes2.dex */
public class EmailSpan extends ClickableSpan {
    private static final String TAG = "EmailSpan";
    private Activity activity;
    private String email;

    public EmailSpan(Activity activity, String str) {
        this.activity = activity;
        this.email = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        showEmailDialog(this.activity, this.email);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.activity.getColor(R.color.span_color));
    }

    private void showEmailDialog(final Activity activity, final String str) {
        HashMap map = new HashMap();
        map.put("type", "4");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO115, map);
        Logger.d("notesBigData zno115 email: " + map);
        final HashMap map2 = new HashMap();
        map2.put("type", "4");
        ActionDialog.Builder builder = new ActionDialog.Builder(activity);
        builder.setOptionItems(R.array.email_span_items, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.EmailSpan$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m262lambda$showEmailDialog$0$comzuinotesmainuieditspansEmailSpan(map2, str, activity, dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.EmailSpan.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                map2.put("function", NoteBigDataEvent.EIGHT);
                EmailSpan.this.sendEvent(map2);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$showEmailDialog$0$com-zui-notes-main-ui-edit-spans-EmailSpan, reason: not valid java name */
    /* synthetic */ void m262lambda$showEmailDialog$0$comzuinotesmainuieditspansEmailSpan(HashMap map, String str, Activity activity, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            try {
                map.put("function", "5");
                sendEvent(map);
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.setData(Uri.parse(MailTo.MAILTO_SCHEME + str));
                activity.startActivity(intent);
                return;
            } catch (ActivityNotFoundException e) {
                Toast.makeText(activity, R.string.not_found_mail_app, 0).show();
                Logger.e(e.toString());
                return;
            }
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            map.put("function", NoteBigDataEvent.SEVEN);
            sendEvent(map);
            Utils.copyString2Clipboard(activity, str);
            return;
        }
        try {
            map.put("function", NoteBigDataEvent.SIX);
            sendEvent(map);
            Intent intent2 = new Intent("android.intent.action.INSERT_OR_EDIT");
            intent2.setType("vnd.android.cursor.item/contact");
            intent2.putExtra("email", str);
            activity.startActivity(intent2);
        } catch (ActivityNotFoundException e2) {
            Logger.e(e2.getMessage());
            Toast.makeText(activity, R.string.not_found_contacts_app, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO116, map);
        Logger.d("notesBigData zno116 emailClick: " + map);
    }
}
