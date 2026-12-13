package com.zui.notes.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PatternUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0012\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zui/notes/utils/PatternUtils;", "", "()V", "EMAIL_REGEX", "", "LANDLINE_PHONE_REGEX", "MOBILE_PHONE_REGEX", "PHONE_REGEX", "URI_REGEX", "isEmail", "", "email", "isPhoneNumber", TypedValues.Custom.S_STRING, "isUri", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PatternUtils {
    private static final String EMAIL_REGEX = "^(\\w)+(\\.\\w+)*@(\\w)+((\\.\\w+)+)$";
    public static final PatternUtils INSTANCE = new PatternUtils();
    private static final String LANDLINE_PHONE_REGEX = "(?:(\\(\\+?86\\))(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?)|(?:(86-?)?(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?)";
    private static final String MOBILE_PHONE_REGEX = "(?:(\\(\\+?86\\))((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})|(?:86-?((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})|(?:((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})";
    private static final String PHONE_REGEX = "(?:(?:(\\(\\+?86\\))((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})|(?:86-?((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})|(?:((13[0-9]{1})|(14[5,7]{1})|(15[0-9]{1})|(17[0,6-8]{1})|(18[0-9]{1}))+\\d{8})|(?:(\\(\\+?86\\))(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?)|(?:(86-?)?(0[0-9]{2,3}\\-?)?([2-9][0-9]{6,7})+(\\-[0-9]{1,4})?))";
    private static final String URI_REGEX = "((http|ftp|https):\\/\\/)?[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&amp;:/~\\+#]*[\\w\\-\\@?^=%&amp;/~\\+#])?";

    private PatternUtils() {
    }

    @JvmStatic
    public static final boolean isPhoneNumber(String string) {
        return Pattern.compile(PHONE_REGEX).matcher(string).matches();
    }

    @JvmStatic
    public static final boolean isUri(String string) {
        return Pattern.compile(URI_REGEX).matcher(string).matches();
    }

    @JvmStatic
    public static final boolean isEmail(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return Pattern.compile(EMAIL_REGEX).matcher(email).matches();
    }
}
