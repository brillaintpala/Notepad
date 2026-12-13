package com.zui.notes.main.utils;

import android.content.Context;
import com.ted.android.core.SmsParserEngine;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class TedSdkHelper {
    private TedSdkHelper() {
    }

    public static void initTedSdk(final Context context) {
        new Thread(new Runnable() { // from class: com.zui.notes.main.utils.TedSdkHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TedSdkHelper.lambda$initTedSdk$0(context);
            }
        }).start();
    }

    static /* synthetic */ void lambda$initTedSdk$0(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            SmsParserEngine.getInstance(applicationContext).setCardParsersType(0);
            SmsParserEngine.getInstance(applicationContext).initSync();
            SmsParserEngine.getInstance(applicationContext).setParseTypes(464);
        } catch (Exception e) {
            Logger.e("initTedSdk error :: " + e);
            e.printStackTrace();
        }
    }
}
