package com.zui.notes.sync.account;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public interface IAccount {

    public interface UserIdAndLpsustCallBack {
        void onCallBack(String str, String str2);
    }

    void getUserIdAndLpsust(Context context, UserIdAndLpsustCallBack userIdAndLpsustCallBack);

    String getUserName(Context context);

    void init(Context context);

    boolean isLogin(Context context);

    void onLoginStatusChanged(Context context, String str);

    void showAccountPage(Context context);

    void showDarkLoginDialog(Activity activity);

    void showLoginDialog(Activity activity);

    void showLoginPage(Context context);
}
