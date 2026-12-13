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
import com.lenovo.lasf.Constant;
import com.ted.android.smscard.CardPlaneTicket;
import com.ted.sdk.bubble.BubbleUtils;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import zui.app.ActionDialog;

/* JADX INFO: loaded from: classes2.dex */
public class DateSpan extends ClickableSpan {
    private static final String TAG = "DateSpan";
    private Activity activity;
    private long begin;
    private String body;
    private String date;
    private long end;

    public DateSpan(Activity activity, String str, String str2, long j, long j2) {
        this.activity = activity;
        this.date = str;
        this.body = str2;
        this.begin = j;
        this.end = j2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent dateIntent = getDateIntent(this.activity);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Constants.GOOGLE_CALENDAR);
        arrayList.add(Constants.ZUI_CALENDAR);
        if (Utils.isIntentAvailable(this.activity, dateIntent, arrayList)) {
            showDateDialog(this.activity);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.activity.getColor(R.color.span_color));
    }

    private void showDateDialog(final Activity activity) {
        HashMap map = new HashMap();
        map.put("type", "1");
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO115, map);
        Logger.d("notesBigData zno115 data: " + map);
        final HashMap map2 = new HashMap();
        map2.put("type", "1");
        ActionDialog.Builder builder = new ActionDialog.Builder(activity);
        builder.setOptionItems(R.array.data_span_items, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.DateSpan$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m261lambda$showDateDialog$0$comzuinotesmainuieditspansDateSpan(map2, activity, dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.edit.spans.DateSpan.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                map2.put("function", NoteBigDataEvent.EIGHT);
                DateSpan.this.sendEvent(map2);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$showDateDialog$0$com-zui-notes-main-ui-edit-spans-DateSpan, reason: not valid java name */
    /* synthetic */ void m261lambda$showDateDialog$0$comzuinotesmainuieditspansDateSpan(HashMap map, Activity activity, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            map.put("function", "1");
            remindEvent(activity, this.body, this.begin, this.end);
            sendEvent(map);
        } else {
            if (i != 1) {
                return;
            }
            map.put("function", NoteBigDataEvent.SEVEN);
            Utils.copyString2Clipboard(activity, this.date);
            sendEvent(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO116, map);
        Logger.d("notesBigData zno116 dateClick: " + map);
    }

    private Intent getDateIntent(Context context) {
        String calenderEventUrl = BubbleUtils.getCalenderEventUrl();
        if (Utils.isPackageInstalled(context, Constants.PACKAGE_CALENDAR)) {
            return new Intent(Constants.ACTION_DATE_INSERT).setData(Uri.parse(calenderEventUrl));
        }
        return new Intent(Constants.ACTION_DATE_INTO_EDIT).setType(Constants.ACTION_DATE_INTO_EDIT_TYPE);
    }

    private void remindEvent(Context context, String str, long j, long j2) {
        long j3;
        boolean z;
        List<String> addressFromSmsBodyRegex = BubbleUtils.getAddressFromSmsBodyRegex(str);
        String str2 = (addressFromSmsBodyRegex == null || addressFromSmsBodyRegex.size() <= 0) ? null : addressFromSmsBodyRegex.get(0);
        try {
            if (j > 0) {
                try {
                    if (j2 > j) {
                        if (j % Constant.ONE_DAY == 57600000 && j2 % Constant.ONE_DAY == 57600000) {
                            j3 = j2;
                            z = true;
                        } else {
                            j3 = j2;
                            z = false;
                        }
                    } else if (j % Constant.ONE_DAY == 57600000) {
                        j3 = j;
                        z = true;
                    } else {
                        j3 = 7200000 + j;
                        z = false;
                    }
                    String string = this.activity.getString(R.string.date_remind_title);
                    Intent dateIntent = getDateIntent(context);
                    dateIntent.putExtra("beginTime", j).putExtra(CardPlaneTicket.PlaneInfo.KEY_END_TIME, j3).putExtra("title", string).putExtra("description", str).putExtra("hasAlarm", 1).putExtra("minutes", 30).putExtra("allDay", z).putExtra("eventLocation", str2);
                    dateIntent.addFlags(268435456);
                    context.startActivity(dateIntent);
                } catch (ActivityNotFoundException e) {
                    e = e;
                    Logger.e(e.getMessage());
                    Toast.makeText(context, R.string.not_found_calendar_app, 0).show();
                } catch (Exception e2) {
                    e = e2;
                    Logger.e("remindEvent error :: " + e.toString());
                    Toast.makeText(context, R.string.date_remind_setting_failed, 0).show();
                }
            } else {
                Toast.makeText(context, R.string.date_remind_invalid, 0).show();
            }
        } catch (ActivityNotFoundException e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
        }
    }
}
