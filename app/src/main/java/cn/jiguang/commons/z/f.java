package cn.jiguang.commons.z;

import cn.jiguang.commons.p004f.i;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.internal.JNAction;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f {
    private static final AtomicBoolean a = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);

    private static boolean a(String str, Class[] clsArr, Object[] objArr, String str2) {
        StringBuilder sb;
        String str3;
        try {
            Object objInvoke = JNAction.class.getMethod(str, clsArr).invoke(null, objArr);
            return (objInvoke == null || !(objInvoke instanceof Boolean)) ? e() : ((Boolean) objInvoke).booleanValue();
        } catch (NoSuchMethodException e) {
            e = e;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " method not found: ";
            sb.append(str3);
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("JSM", sb.toString());
            return false;
        } catch (UnsatisfiedLinkError e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " so err: ";
            sb.append(str3);
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("JSM", sb.toString());
            return false;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " err: ";
            sb.append(str3);
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("JSM", sb.toString());
            return false;
        }
    }

    public static boolean c(String str) {
        int i;
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            cn.jiguang.commons.w.a.a("JSM", "s loaded");
            return true;
        }
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        try {
            boolean zA = a(str);
            atomicBoolean.set(zA);
            f();
            if (zA) {
                cn.jiguang.commons.w.a.a("JSM", "d y load complete");
                i = 3053;
            } else {
                cn.jiguang.commons.w.a.a("JSM", "d y load fail");
                i = 3054;
            }
            aVarF.l(i);
        } catch (Exception unused) {
            aVarF.l(3059);
        }
        return c.get();
    }

    public static String d() {
        try {
            return !c.get() ? "" : JNAction.v();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean e() {
        try {
            return JNAction.class.getField("isNativeLibraryLoaded").getBoolean(null);
        } catch (NoSuchFieldException unused) {
            cn.jiguang.commons.w.a.a("JSM", "load field not found");
            return false;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.c("JSM", "get load status err: " + th.getMessage());
            return false;
        }
    }

    public static boolean f() {
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        try {
            String strD = p.e().d();
            long jL = p.e().l();
            int iC = c();
            if (c.get()) {
                JNAction.i(strD, jL, iC);
                aVarF.l(3060);
                return true;
            }
            cn.jiguang.commons.w.a.a("JSM", "no load");
            aVarF.l(3061);
            return false;
        } catch (Throwable th) {
            aVarF.l(3062);
            cn.jiguang.commons.w.a.c("JSM", "init  err: " + th.getMessage());
            return false;
        }
    }

    public static void g() {
        try {
            cn.jiguang.commons.A.a.f().l(3052);
            if (!a.compareAndSet(false, true)) {
                cn.jiguang.commons.w.a.a("JSM", "loaded, skip");
                return;
            }
            boolean zI = e.i();
            cn.jiguang.commons.w.a.a("JSM", "usage: " + zI);
            if (zI) {
                cn.jiguang.commons.w.a.a("JSM", "dy load on");
                d.c().c(a.h);
            } else {
                cn.jiguang.commons.w.a.a("JSM", "load static");
                h();
            }
        } catch (Throwable th) {
            cn.jiguang.commons.A.a.f().l(3063);
            cn.jiguang.commons.w.a.c("JSM", "load so err: " + th.getMessage());
        }
    }

    public static boolean h() {
        int i;
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            cn.jiguang.commons.w.a.a("JSM", "s loaded");
            return true;
        }
        cn.jiguang.commons.A.a aVarF = cn.jiguang.commons.A.a.f();
        try {
            boolean zA = a();
            atomicBoolean.set(zA);
            f();
            if (zA) {
                cn.jiguang.commons.w.a.a("JSM", "st load complete");
                i = 3057;
            } else {
                cn.jiguang.commons.w.a.a("JSM", "st load fail");
                i = 3058;
            }
            aVarF.l(i);
        } catch (Exception unused) {
            aVarF.l(3059);
        }
        return c.get();
    }

    private static int c() {
        return i.d().l() ? 2 : 1;
    }

    private static boolean a() {
        return a("load", new Class[0], new Object[0], "load");
    }

    private static boolean a(String str) {
        return a("loadPath", new Class[]{String.class}, new Object[]{str}, "loadPath");
    }

    public static void a(String str, long j, int i, String str2) {
        try {
            if (c.get()) {
                JNAction.s(str, j, i, str2);
            }
        } catch (Throwable unused) {
        }
    }
}
