package com.zui.notes.main.common.share;

import android.app.Activity;
import com.zui.notes.main.common.share.scene.AllType;
import com.zui.notes.main.common.share.scene.QQType;
import com.zui.notes.main.common.share.scene.Scene;
import com.zui.notes.main.common.share.scene.WeChatType;
import com.zui.notes.main.common.share.scene.WeiboType;

/* JADX INFO: loaded from: classes2.dex */
public class ShareMethodFactory {

    /* JADX INFO: renamed from: com.zui.notes.main.common.share.ShareMethodFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type;

        static {
            int[] iArr = new int[Scene.Type.values().length];
            $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type = iArr;
            try {
                iArr[Scene.Type.MOMENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type[Scene.Type.WECHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type[Scene.Type.WEIBO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type[Scene.Type.QQ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type[Scene.Type.ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static Scene getShareMethodWithType(Activity activity, Scene.Type type) {
        int i = AnonymousClass1.$SwitchMap$com$zui$notes$main$common$share$scene$Scene$Type[type.ordinal()];
        if (i == 1 || i == 2) {
            return new WeChatType(activity, type);
        }
        if (i == 3) {
            return new WeiboType(activity);
        }
        if (i == 4) {
            return new QQType(activity);
        }
        if (i == 5) {
            return new AllType(activity);
        }
        throw new IllegalArgumentException("unkown scene type");
    }
}
