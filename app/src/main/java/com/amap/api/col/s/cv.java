package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cv {
    static byte[] a;
    static byte[] b;
    private String c;

    public cv(String str) {
        this.c = bz.a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences(str, 0).edit();
            sharedPreferences$EditorEdit.putString(str2, cd.g(a(context, cd.a(str3))));
            a(sharedPreferences$EditorEdit);
        } catch (Throwable unused) {
        }
    }

    private static byte[] b(Context context) {
        byte[] bArr = b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(a(context), 0, a(context).length / 2);
        b = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    public static byte[] b(Context context, byte[] bArr) {
        try {
            return bw.a(a(context), bArr, b(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static long b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, 0L);
        } catch (Throwable th) {
            cs.c(th, "csp", "glv");
            return 0L;
        }
    }

    public static String b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            cs.c(th, "csp", "gsv");
            return str3;
        }
    }

    public static byte[] a(Context context, byte[] bArr) {
        try {
            return bw.b(a(context), bArr, b(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    private static byte[] a(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = a;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = br.f(context).getBytes();
        a = bytes;
        return bytes;
    }

    public static String a(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return cd.a(b(context, cd.d(context.getSharedPreferences(str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static SharedPreferences$Editor a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return context.getSharedPreferences(str, 0).edit();
                }
            } catch (Throwable th) {
                cp.a(th, "sp", "ge");
            }
        }
        return null;
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor) {
        if (sharedPreferences$Editor == null) {
            return;
        }
        try {
            sharedPreferences$Editor.apply();
        } catch (Throwable th) {
            cp.a(th, "sp", "cm");
        }
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor, String str, boolean z) {
        try {
            sharedPreferences$Editor.putBoolean(str, z);
        } catch (Throwable th) {
            cs.c(th, "csp", "setPrefsStr");
        }
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor, String str, int i) {
        try {
            sharedPreferences$Editor.putInt(str, i);
        } catch (Throwable th) {
            cs.c(th, "csp", "putPrefsInt");
        }
    }

    public static boolean a(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            cs.c(th, "csp", "gbv");
            return z;
        }
    }

    public static int a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            cs.c(th, "csp", "giv");
            return i;
        }
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor, String str, long j) {
        if (sharedPreferences$Editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            sharedPreferences$Editor.putLong(str, j);
        } catch (Throwable th) {
            cs.c(th, "csp", "plv");
        }
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor, String str, String str2) {
        if (sharedPreferences$Editor != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    sharedPreferences$Editor.putString(str, str2);
                }
            } catch (Throwable th) {
                cp.a(th, "sp", "ps");
            }
        }
    }

    public static void a(SharedPreferences$Editor sharedPreferences$Editor, String str) {
        if (sharedPreferences$Editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                sharedPreferences$Editor.remove(str);
            } catch (Throwable th) {
                cp.a(th, "sp", "rk");
            }
        }
    }
}
