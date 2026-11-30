package cn.jiguang.av;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static boolean a = true;
    private static Boolean b = null;
    private static volatile boolean c = false;

    public static void a(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "enableAutoWakeup status: " + z);
        d(context, z);
        cn.jiguang.ad.a.a(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_auto_wakeup", z);
        cn.jiguang.a.a.a(context, "a8", bundle);
    }

    public static void b(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "enableipv6 priority status: " + z);
        f(context, z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_ci_priority", z);
        cn.jiguang.a.a.a(context, "a11", bundle);
    }

    public static boolean c(Context context) {
        try {
            return ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.h())).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void d(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "enableAutoWakeup config status: " + z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.f().a(Boolean.valueOf(z))});
    }

    public static void e(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "setDynamicLoad config enable: " + z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.h().a(Boolean.valueOf(z))});
    }

    public static void f(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "IPV6First config enable: " + z);
        b = Boolean.valueOf(z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.g().a(Boolean.valueOf(z))});
    }

    public static void g(Context context, boolean z) {
        cn.jiguang.w.f.c("AuthUtils", "setAppTerminate config enable: " + z);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.i().a(Boolean.valueOf(z))});
    }

    public static /* synthetic */ boolean c() {
        return c;
    }

    public static void c(Context context, boolean z) {
    }

    public static boolean b() {
        return c;
    }

    public static boolean b(Context context) {
        try {
            return ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.f())).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean d(Context context) {
        try {
            return ((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.i())).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean e(Context context) {
        try {
            Boolean bool = b;
            if (bool == null) {
                bool = (Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.g());
                b = bool;
            }
            return bool.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(Context context) {
        cn.jiguang.w.f.c("AuthUtils", " sync status");
        cn.jiguang.au.d.a("DELAY_TASK", new b$1(context), 8000L);
    }

    public static void a(boolean z, boolean z2) {
        c = z2;
        a = z;
    }

    public static boolean a() {
        return a;
    }
}
