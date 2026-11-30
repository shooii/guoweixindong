package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.bugly.BuglyStrategy$a;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class at {
    private static at D = null;
    public static int a = 0;
    public static boolean b = false;
    public static int d = 2;
    public static boolean e = false;
    public static int f = 20480;
    public static int g = 3000;
    public static int h = 20480;
    public static long i = 209715200;
    public static long j = 604800000;
    public static String k = null;
    public static boolean l = false;
    public static String m = null;
    public static int n = 5000;
    public static boolean o = true;
    public static boolean p = false;
    public static String q;
    public static String r;
    public Boolean A;
    public int B = 31;
    public boolean C = false;
    public final Context c;
    public final as s;
    public final av t;
    public final NativeCrashHandler u;
    public final ac v;
    public final ak w;
    public final ay x;
    public BuglyStrategy$a y;
    public aw z;

    private at(Context context, ak akVar, boolean z, BuglyStrategy$a buglyStrategy$a) {
        a = 1004;
        Context contextA = ap.a(context);
        this.c = contextA;
        ac acVarA = ac.a();
        this.v = acVarA;
        this.w = akVar;
        this.y = buglyStrategy$a;
        this.z = null;
        as asVar = new as(contextA, ai.a(), w.a(), acVarA, buglyStrategy$a);
        this.s = asVar;
        aa aaVarA = aa.a(contextA);
        this.t = new av(contextA, asVar, acVarA, aaVarA);
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance(contextA, aaVarA, asVar, acVarA, akVar, z, null);
        this.u = nativeCrashHandler;
        aaVarA.O = nativeCrashHandler;
        ay ayVar = ay.f;
        if (ayVar == null) {
            ay ayVar2 = new ay(contextA, acVarA, aaVarA, akVar, asVar);
            ay.f = ayVar2;
            ayVar = ayVar2;
        }
        this.x = ayVar;
    }

    public static synchronized at a(Context context, boolean z, BuglyStrategy$a buglyStrategy$a) {
        at atVar;
        atVar = D;
        if (atVar == null) {
            atVar = new at(context, ak.a(), z, buglyStrategy$a);
            D = atVar;
        }
        return atVar;
    }

    public final synchronized void b() {
        this.t.a();
        e();
        f();
    }

    public final synchronized void c() {
        this.t.b();
        d();
        g();
    }

    public final void d() {
        this.u.setUserOpened(false);
    }

    public final void e() {
        this.u.setUserOpened(true);
    }

    public final void f() {
        new Handler(Looper.getMainLooper()).post(new at$1(this));
        this.x.b(true);
    }

    public final void g() {
        new Handler(Looper.getMainLooper()).post(new at$2(this));
        this.x.b(false);
    }

    public final synchronized void h() {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 < 30) {
                try {
                    al.a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", Integer.valueOf(i3));
                    ap.b(5000L);
                    i2 = i3;
                } catch (Throwable th) {
                    if (al.a(th)) {
                        return;
                    }
                    th.printStackTrace();
                    return;
                }
            }
        }
    }

    public final boolean i() {
        return this.x.a.get();
    }

    public final boolean j() {
        return (this.B & 16) > 0;
    }

    public final boolean k() {
        return (this.B & 8) > 0;
    }

    public static /* synthetic */ Context b(at atVar) {
        return atVar.c;
    }

    public static /* synthetic */ av a(at atVar) {
        return atVar.t;
    }

    public static synchronized at a() {
        return D;
    }

    public final synchronized void a(boolean z, boolean z2, boolean z3) {
        this.u.testNativeCrash(z, z2, z3);
    }

    public final void a(CrashDetailBean crashDetailBean) {
        this.s.b(crashDetailBean);
    }

    public final void a(long j2) {
        ak.a().a(new at$4(this), j2);
    }
}
