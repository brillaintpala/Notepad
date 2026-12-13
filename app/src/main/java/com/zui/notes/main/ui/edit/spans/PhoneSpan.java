package com.zui.notes.main.ui.edit.spans;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;
import com.ted.android.contacts.netparser.NetEnv;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.PermissionUtils;
import java.util.HashMap;
import zui.app.ActionDialog;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneSpan extends ClickableSpan {
    private static final String TAG = "PhoneSpan";
    private Activity activity;
    private String phone;

    public PhoneSpan(Activity activity, String str) {
        this.activity = activity;
        this.phone = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        showPhoneNumberDialog(this.activity, this.phone);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.activity.getColor(R.color.span_color));
    }

    private void showPhoneNumberDialog(final Activity activity, final String str) {
        HashMap map = new HashMap();
        map.put("type", "2");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO115, map);
        Logger.d("notesBigData zno115 phone: " + map);
        final HashMap map2 = new HashMap();
        map2.put("type", "2");
        ActionDialog.Builder builder = new ActionDialog.Builder(activity);
        if (DeviceUtils.isWifiPad()) {
            builder.setOptionItems(R.array.phone_span_items_no_phone, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.PhoneSpan$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m263lambda$showPhoneNumberDialog$0$comzuinotesmainuieditspansPhoneSpan(map2, activity, str, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.PhoneSpan.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    map2.put("function", NoteBigDataEvent.EIGHT);
                    PhoneSpan.this.sendEvent(map2);
                }
            });
        } else {
            builder.setOptionItems(R.array.phone_span_items, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.PhoneSpan$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m264lambda$showPhoneNumberDialog$1$comzuinotesmainuieditspansPhoneSpan(str, map2, activity, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.PhoneSpan.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    map2.put("function", NoteBigDataEvent.EIGHT);
                    PhoneSpan.this.sendEvent(map2);
                }
            });
        }
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$showPhoneNumberDialog$0$com-zui-notes-main-ui-edit-spans-PhoneSpan, reason: not valid java name */
    /* synthetic */ void m263lambda$showPhoneNumberDialog$0$comzuinotesmainuieditspansPhoneSpan(HashMap map, Activity activity, String str, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            map.put("function", NoteBigDataEvent.SIX);
            sendEvent(map);
            launchAddContactActivity(activity, str);
        } else {
            if (i != 1) {
                return;
            }
            map.put("function", NoteBigDataEvent.SEVEN);
            sendEvent(map);
            Utils.copyString2Clipboard(activity, str);
        }
    }

    /* JADX INFO: renamed from: lambda$showPhoneNumberDialog$1$com-zui-notes-main-ui-edit-spans-PhoneSpan, reason: not valid java name */
    /* synthetic */ void m264lambda$showPhoneNumberDialog$1$comzuinotesmainuieditspansPhoneSpan(String str, HashMap map, Activity activity, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            try {
                Utils.setPhoneNumber(str);
                if (PermissionUtils.requestCallPhonePermission(this.activity) || DeviceUtils.isWifiPad()) {
                    return;
                }
                map.put("function", "2");
                sendEvent(map);
                Intent intent = new Intent();
                intent.setAction("android.intent.action.CALL");
                intent.setData(Uri.parse("tel:" + str));
                activity.startActivity(intent);
                Logger.d("begin call phone");
                return;
            } catch (ActivityNotFoundException e) {
                Toast.makeText(activity, R.string.no_application_response, 0).show();
                Logger.e("showPhoneNumberDialog :: " + e.getMessage());
                return;
            }
        }
        if (i == 1) {
            map.put("function", NoteBigDataEvent.SIX);
            sendEvent(map);
            launchAddContactActivity(activity, str);
            return;
        }
        if (i == 2) {
            try {
                map.put("function", "3");
                sendEvent(map);
                activity.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str)));
                return;
            } catch (ActivityNotFoundException e2) {
                e = e2;
                Toast.makeText(activity, R.string.not_found_sms_app, 0).show();
                Logger.e(e.toString());
                return;
            } catch (SecurityException e3) {
                e = e3;
                Toast.makeText(activity, R.string.not_found_sms_app, 0).show();
                Logger.e(e.toString());
                return;
            } catch (Exception e4) {
                Logger.e("start message activity: " + e4.getMessage());
            }
        } else if (i != 3) {
            return;
        }
        map.put("function", NoteBigDataEvent.SEVEN);
        sendEvent(map);
        Utils.copyString2Clipboard(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO116, map);
        Logger.d("notesBigData zno116 phoneClick: " + map);
    }

    public void launchAddContactActivity(Context context, String str) {
        Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT");
        intent.setType("vnd.android.cursor.item/contact");
        intent.putExtra(NetEnv.URL_NUM_ACTION, str);
        startExternalActivity(context, intent);
    }

    private void startExternalActivity(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Logger.e(e.getMessage());
            Toast.makeText(context, R.string.not_found_contacts_app, 0).show();
        }
    }
}
