package com.zui.notes.main.ui.edit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import com.ted.android.core.SmsEntityLoader;
import com.ted.android.data.BubbleEntity;
import com.ted.android.data.SmsEntity;
import com.ted.android.data.bubbleAction.ActionBase;
import com.ted.android.data.bubbleAction.DateReminderAction;
import com.ted.sdk.bubble.BubbleUtils;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.spans.DateSpan;
import com.zui.notes.main.ui.edit.spans.EmailSpan;
import com.zui.notes.main.ui.edit.spans.PhoneSpan;
import com.zui.notes.main.ui.edit.spans.UrlSpan;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LinkManager {
    private static final String TAG = "LinkManager";
    private Context context;
    private final SmsEntityLoader mSmsEntityLoader;
    private onSpanTextListener mSpanTextListener;
    private boolean stop = false;

    public interface onSpanTextListener {
        void onSpanTextListener(SpannableStringBuilder spannableStringBuilder);
    }

    public LinkManager(Context context) {
        this.context = context;
        this.mSmsEntityLoader = SmsEntityLoader.getInstance(context.getApplicationContext());
    }

    public void setOnSpanTextListener(onSpanTextListener onspantextlistener) {
        this.mSpanTextListener = onspantextlistener;
    }

    public void analyze(String str, long j, final Message message) {
        SmsEntity smsEntityLoadSmsEntity = this.mSmsEntityLoader.loadSmsEntity(j, str, "", System.currentTimeMillis(), new SmsEntityLoader.SmsEntityLoaderCallback() { // from class: com.zui.notes.main.ui.edit.LinkManager$$ExternalSyntheticLambda0
            @Override // com.ted.android.core.SmsEntityLoader.SmsEntityLoaderCallback
            public final void onSmsEntityLoaded(Long l, SmsEntity smsEntity) {
                this.f$0.m260lambda$analyze$0$comzuinotesmainuieditLinkManager(message, l, smsEntity);
            }
        });
        if (smsEntityLoadSmsEntity != null) {
            sendMessage(smsEntityLoadSmsEntity, message);
        }
    }

    /* JADX INFO: renamed from: lambda$analyze$0$com-zui-notes-main-ui-edit-LinkManager, reason: not valid java name */
    /* synthetic */ void m260lambda$analyze$0$comzuinotesmainuieditLinkManager(Message message, Long l, SmsEntity smsEntity) {
        sendMessage(smsEntity, message);
    }

    private void sendMessage(SmsEntity smsEntity, Message message) {
        if (smsEntity != null) {
            List<BubbleEntity> allEntities = smsEntity.getAllEntities(2);
            if (this.stop || allEntities == null) {
                return;
            }
            message.what = 1;
            message.obj = allEntities;
            message.sendToTarget();
        }
    }

    public void stopLoad() {
        this.stop = true;
        this.mSmsEntityLoader.stop();
    }

    public void spanText(Activity activity, Spannable spannable, List<BubbleEntity> list) {
        BubbleEntity next;
        List<ActionBase> actions;
        String string = spannable.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
        if (!DeviceUtils.isRegionRow()) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator<BubbleEntity> it = list.iterator();
                while (it.hasNext() && (actions = (next = it.next()).getActions()) != null) {
                    if (actions.size() == 1) {
                        int index = next.getIndex();
                        String matchedWords = next.getMatchedWords();
                        int length = matchedWords.length() + index;
                        if (index < 0 || length < 0 || length < index) {
                            Logger.d("link index error matched words is:" + matchedWords);
                        } else if (string.contains(matchedWords)) {
                            ActionBase actionBase = actions.get(0);
                            if (actionBase.action == 9) {
                                removePhoneSpansInEmailSpan(index, matchedWords, spannableStringBuilder);
                                spannableStringBuilder.setSpan(new EmailSpan(activity, matchedWords), index, length, 33);
                            } else if (actionBase.action == 21) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(Constants.GOOGLE_CALENDAR);
                                arrayList2.add(Constants.ZUI_CALENDAR);
                                if (Utils.isIntentAvailable(this.context, getDateIntent(), arrayList2) && (actionBase instanceof DateReminderAction)) {
                                    long j = ((DateReminderAction) actionBase).startTime;
                                    long j2 = ((DateReminderAction) actionBase).endTime;
                                    if (!arrayList.contains(matchedWords)) {
                                        arrayList.add(matchedWords);
                                        setDataSpan(spannableStringBuilder, activity, matchedWords, string, j, j2);
                                    }
                                }
                            } else if (actionBase.action == 22 && Utils.isPhoneNumber(matchedWords)) {
                                Logger.d("matched phone number is: " + matchedWords);
                                int[] iArrResetSpanRange = resetSpanRange(string, matchedWords, index);
                                spannableStringBuilder.setSpan(new PhoneSpan(activity, matchedWords), iArrResetSpanRange[0], iArrResetSpanRange[1], 33);
                            } else if (actionBase.action == 3) {
                                int[] iArrResetSpanRange2 = resetSpanRange(string, matchedWords, index);
                                spannableStringBuilder.setSpan(new UrlSpan(activity, matchedWords), iArrResetSpanRange2[0], iArrResetSpanRange2[1], 33);
                            }
                        }
                    } else {
                        Logger.e("LinkManagerspanText error :: size > 1");
                    }
                }
            } catch (Exception e) {
                Logger.e("spanText error :: " + e);
            }
        }
        onSpanTextListener onspantextlistener = this.mSpanTextListener;
        if (onspantextlistener != null) {
            onspantextlistener.onSpanTextListener(spannableStringBuilder);
        }
    }

    private void setDataSpan(SpannableStringBuilder spannableStringBuilder, Activity activity, String str, String str2, long j, long j2) {
        int iIndexOf = str2.indexOf(str);
        int length = str.length();
        int i = iIndexOf + length;
        spannableStringBuilder.setSpan(new DateSpan(activity, str, str2, j, j2), iIndexOf, i, 33);
        while (str2.indexOf(str, i) != -1) {
            int iIndexOf2 = str2.indexOf(str, i);
            i = iIndexOf2 + length;
            spannableStringBuilder.setSpan(new DateSpan(activity, str, str2, j, j2), iIndexOf2, i, 33);
        }
    }

    private Intent getDateIntent() {
        String calenderEventUrl = BubbleUtils.getCalenderEventUrl();
        if (Utils.isPackageInstalled(this.context, Constants.PACKAGE_CALENDAR)) {
            return new Intent(Constants.ACTION_DATE_INSERT).setData(Uri.parse(calenderEventUrl));
        }
        return new Intent(Constants.ACTION_DATE_INTO_EDIT).setType(Constants.ACTION_DATE_INTO_EDIT_TYPE);
    }

    private void removePhoneSpansInEmailSpan(int i, String str, SpannableStringBuilder spannableStringBuilder) {
        PhoneSpan[] phoneSpanArr;
        String str2 = str.split("@")[0];
        if (TextUtils.isEmpty(str2) || (phoneSpanArr = (PhoneSpan[]) spannableStringBuilder.getSpans(i, str2.length() + i, PhoneSpan.class)) == null || phoneSpanArr.length <= 0) {
            return;
        }
        Logger.d("remove PhoneSpan in EmailSpan");
        spannableStringBuilder.removeSpan(phoneSpanArr[0]);
    }

    public void removeLink(Spannable spannable) {
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(0, spannable.length(), ClickableSpan.class);
        if (clickableSpanArr == null || clickableSpanArr.length < 1) {
            return;
        }
        for (ClickableSpan clickableSpan : clickableSpanArr) {
            spannable.removeSpan(clickableSpan);
        }
    }

    private int[] resetSpanRange(String str, String str2, int i) {
        int[] iArr = new int[2];
        iArr[0] = str.indexOf(str2, i);
        iArr[1] = iArr[0] + str2.length();
        return iArr;
    }
}
