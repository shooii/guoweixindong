package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gk5 {
    public static byte[] b;
    public static byte[] c;
    public String a;

    public gk5(String str) {
        this.a = ar5.a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public static int a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            ak5.l(th, "csp", "giv");
            return i;
        }
    }

    public static long b(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            ak5.l(th, "csp", "glv");
            return j;
        }
    }

    public static SharedPreferences$Editor c(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return context.getSharedPreferences(str, 0).edit();
                }
            } catch (Throwable th) {
                xj5.c(th, "sp", "ge");
            }
        }
        return null;
    }

    public static String d(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return fr5.f(q(context, fr5.x(context.getSharedPreferences(str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void e(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences(str, 0).edit();
            sharedPreferences$EditorEdit.putString(str2, fr5.D(n(context, fr5.n(str3))));
            f(sharedPreferences$EditorEdit);
        } catch (Throwable unused) {
        }
    }

    public static void f(SharedPreferences$Editor sharedPreferences$Editor) {
        if (sharedPreferences$Editor == null) {
            return;
        }
        try {
            sharedPreferences$Editor.apply();
        } catch (Throwable th) {
            xj5.c(th, "sp", "cm");
        }
    }

    public static void g(SharedPreferences$Editor sharedPreferences$Editor, String str) {
        if (sharedPreferences$Editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                sharedPreferences$Editor.remove(str);
            } catch (Throwable th) {
                xj5.c(th, "sp", "rk");
            }
        }
    }

    public static void h(SharedPreferences$Editor sharedPreferences$Editor, String str, int i) {
        try {
            sharedPreferences$Editor.putInt(str, i);
        } catch (Throwable th) {
            ak5.l(th, "csp", "putPrefsInt");
        }
    }

    public static void i(SharedPreferences$Editor sharedPreferences$Editor, String str, long j) {
        if (sharedPreferences$Editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            sharedPreferences$Editor.putLong(str, j);
        } catch (Throwable th) {
            ak5.l(th, "csp", "plv");
        }
    }

    public static void j(SharedPreferences$Editor sharedPreferences$Editor, String str, String str2) {
        if (sharedPreferences$Editor != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    sharedPreferences$Editor.putString(str, str2);
                }
            } catch (Throwable th) {
                xj5.c(th, "sp", "ps");
            }
        }
    }

    public static void k(SharedPreferences$Editor sharedPreferences$Editor, String str, boolean z) {
        try {
            sharedPreferences$Editor.putBoolean(str, z);
        } catch (Throwable th) {
            ak5.l(th, "csp", "setPrefsStr");
        }
    }

    public static boolean l(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            ak5.l(th, "csp", "gbv");
            return z;
        }
    }

    public static byte[] m(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = tq5.j(context).getBytes();
        b = bytes;
        return bytes;
    }

    public static byte[] n(Context context, byte[] bArr) {
        try {
            return xq5.h(m(context), bArr, p(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static String o(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            ak5.l(th, "csp", "gsv");
            return str3;
        }
    }

    public static byte[] p(Context context) {
        byte[] bArr = c;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(m(context), 0, m(context).length / 2);
        c = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    public static byte[] q(Context context, byte[] bArr) {
        try {
            return xq5.e(m(context), bArr, p(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
