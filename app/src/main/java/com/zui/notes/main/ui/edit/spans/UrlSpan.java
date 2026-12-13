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
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.HashMap;
import zui.app.ActionDialog;

/* JADX INFO: loaded from: classes2.dex */
public class UrlSpan extends ClickableSpan {
    private static final String TAG = "UrlSpan";
    private Activity activity;
    private String url;

    public UrlSpan(Activity activity, String str) {
        this.activity = activity;
        this.url = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        showUrlDialog(this.activity, this.url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.activity.getColor(R.color.span_color));
    }

    private void showUrlDialog(final Activity activity, final String str) {
        HashMap map = new HashMap();
        map.put("type", "3");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO115, map);
        Logger.d("notesBigData zno115 link: " + map);
        final HashMap map2 = new HashMap();
        map2.put("type", "3");
        ActionDialog.Builder builder = new ActionDialog.Builder(activity);
        builder.setOptionItems(R.array.url_span_items, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.UrlSpan$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m265lambda$showUrlDialog$0$comzuinotesmainuieditspansUrlSpan(map2, str, activity, dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.UrlSpan.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                map2.put("function", NoteBigDataEvent.EIGHT);
                UrlSpan.this.sendEvent(map2);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$showUrlDialog$0$com-zui-notes-main-ui-edit-spans-UrlSpan, reason: not valid java name */
    /* synthetic */ void m265lambda$showUrlDialog$0$comzuinotesmainuieditspansUrlSpan(HashMap map, String str, Activity activity, DialogInterface dialogInterface, int i) {
        if (i != 0) {
            if (i != 1) {
                return;
            }
            map.put("function", NoteBigDataEvent.SEVEN);
            sendEvent(map);
            Utils.copyString2Clipboard(activity, str);
            return;
        }
        try {
            map.put("function", "4");
            sendEvent(map);
            Intent intent = new Intent("android.intent.action.VIEW");
            if (str.startsWith("http")) {
                intent.setData(Uri.parse(str));
            } else {
                intent.setData(Uri.parse("http://" + str));
            }
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Logger.e(e.getMessage());
            Toast.makeText(activity, R.string.not_found_browser_app, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO116, map);
        Logger.d("notesBigData zno116 linkClick: " + map);
    }
}
