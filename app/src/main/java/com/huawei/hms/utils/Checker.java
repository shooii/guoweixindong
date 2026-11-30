package com.huawei.hms.utils;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.lj5;
import defpackage.uk5;
import defpackage.xm5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Checker {
    private Checker() {
    }

    public static void assertHandlerThread(Handler handler, String str) {
        if (Looper.myLooper() == handler.getLooper()) {
            return;
        }
        uk5.a(str);
    }

    public static void assertNonEmpty(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException(String.valueOf(str2));
        }
    }

    public static <T> T assertNonNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    public static void assertNotUiThread(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        uk5.a(str);
    }

    public static void assertUiThread(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        uk5.a(str);
    }

    public static String checkNonEmpty(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(str2));
        }
        return str;
    }

    public static <T> T checkNonNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    public static int checkNonZero(int i, String str) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException(String.valueOf(str));
    }

    public static long checkNotZero(long j, String str) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException(String.valueOf(str));
    }

    public static <T> T assertNonNull(T t) {
        if (t != null) {
            return t;
        }
        lj5.a("Null reference");
        return null;
    }

    public static <T> T checkNonNull(T t) {
        if (t != null) {
            return t;
        }
        lj5.a("Null reference");
        return null;
    }

    public static int checkNonZero(int i) {
        if (i != 0) {
            return i;
        }
        xm5.a("Given Integer is zero");
        return 0;
    }

    public static void assertHandlerThread(Handler handler) {
        assertHandlerThread(handler, "Must be called on the handler thread");
    }

    public static void assertNonEmpty(String str) {
        if (TextUtils.isEmpty(str)) {
            uk5.a("Given String is empty or null");
        }
    }

    public static String checkNonEmpty(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        xm5.a("Given String is empty or null");
        return null;
    }

    public static long checkNotZero(long j) {
        if (j != 0) {
            return j;
        }
        xm5.a("Given Long is zero");
        return 0L;
    }
}
