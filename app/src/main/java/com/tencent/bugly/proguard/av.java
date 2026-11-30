package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class av implements Thread$UncaughtExceptionHandler {
    private static String h;
    private static final Object i = new Object();
    protected final Context a;
    protected final as b;
    protected final ac c;
    protected final aa d;
    protected Thread$UncaughtExceptionHandler e;
    protected Thread$UncaughtExceptionHandler f;
    protected boolean g = false;
    private int j;

    public av(Context context, as asVar, ac acVar, aa aaVar) {
        this.a = context;
        this.b = asVar;
        this.c = acVar;
        this.d = aaVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0106  */
    /* JADX WARN: Code duplicated, block: B:35:0x010f A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:24:0x00fc, B:31:0x0109, B:35:0x010f, B:37:0x011d, B:38:0x011f), top: B:42:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011d A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:24:0x00fc, B:31:0x0109, B:35:0x010f, B:37:0x011d, B:38:0x011f), top: B:42:0x00fc }] */
    private CrashDetailBean b(Thread thread, Throwable th, boolean z, String str, byte[] bArr, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (th == null) {
            al.d("We can do nothing with a null throwable.", new Object[0]);
            return null;
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.r = System.currentTimeMillis();
        crashDetailBean.C = ab.j();
        crashDetailBean.D = ab.f();
        crashDetailBean.E = ab.l();
        crashDetailBean.F = this.d.n();
        crashDetailBean.G = this.d.m();
        crashDetailBean.H = this.d.o();
        if (z || aa.E() < 31) {
            crashDetailBean.I = ab.b(this.a);
        } else {
            crashDetailBean.I = 0L;
        }
        crashDetailBean.J = ab.g();
        crashDetailBean.K = ab.h();
        byte[] bArrA = ao.a();
        crashDetailBean.y = bArrA;
        al.a("user log size:%d", Integer.valueOf(bArrA == null ? 0 : bArrA.length));
        crashDetailBean.b = z ? 0 : 2;
        crashDetailBean.e = this.d.j();
        aa aaVar = this.d;
        crashDetailBean.f = aaVar.p;
        crashDetailBean.g = aaVar.t();
        crashDetailBean.m = this.d.g();
        crashDetailBean.z = ap.a(z2, at.h);
        crashDetailBean.A = this.d.e;
        crashDetailBean.B = thread.getName() + "(" + thread.getId() + ")";
        crashDetailBean.L = this.d.v();
        crashDetailBean.h = this.d.s();
        crashDetailBean.i = this.d.D();
        aa aaVar2 = this.d;
        crashDetailBean.Q = aaVar2.b;
        crashDetailBean.R = aaVar2.a();
        a(crashDetailBean, th, z);
        if (!z) {
            if (str != null) {
                try {
                    if (str.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (bArr != null && bArr.length > 0) {
                        z4 = true;
                    }
                    if (z3) {
                        HashMap map = new HashMap(1);
                        crashDetailBean.S = map;
                        map.put("UserData", str);
                    }
                    if (z4) {
                        crashDetailBean.Y = bArr;
                    }
                } catch (Throwable th2) {
                    al.e("handle crash error %s", th2.toString());
                    return crashDetailBean;
                }
            } else {
                z3 = false;
                if (bArr != null) {
                    z4 = true;
                }
                if (z3) {
                    HashMap map2 = new HashMap(1);
                    crashDetailBean.S = map2;
                    map2.put("UserData", str);
                }
                if (z4) {
                    crashDetailBean.Y = bArr;
                }
            }
        }
        crashDetailBean.U = this.d.C();
        aa aaVar3 = this.d;
        crashDetailBean.V = aaVar3.y;
        crashDetailBean.W = aaVar3.w();
        crashDetailBean.X = this.d.B();
        return crashDetailBean;
    }

    private static void c() {
        al.e("current process die", new Object[0]);
        Process.killProcess(Process.myPid());
        System.exit(1);
    }

    public final void a(Thread thread, Throwable th, boolean z, String str, byte[] bArr, boolean z2) {
        if (z) {
            al.e("Java Crash Happen cause by %s(%d)", thread.getName(), Long.valueOf(thread.getId()));
            if (a(thread)) {
                al.a("this class has handled this exception", new Object[0]);
                if (this.f != null) {
                    al.a("call system handler", new Object[0]);
                    this.f.uncaughtException(thread, th);
                } else {
                    c();
                }
            }
        } else {
            al.e("Java Catch Happen", new Object[0]);
        }
        try {
            if (!this.g) {
                al.c("Java crash handler is disable. Just return.", new Object[0]);
                if (z) {
                    Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.e;
                    if (thread$UncaughtExceptionHandler != null && a(thread$UncaughtExceptionHandler)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            if (!this.c.b()) {
                al.d("no remote but still store!", new Object[0]);
            }
            if (!this.c.c().f && this.c.b()) {
                al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                as.a(z ? "JAVA_CRASH" : "JAVA_CATCH", ap.a(), this.d.e, thread.getName(), ap.a(th), null);
                if (z) {
                    Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler2 = this.e;
                    if (thread$UncaughtExceptionHandler2 != null && a(thread$UncaughtExceptionHandler2)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            CrashDetailBean crashDetailBeanB = b(thread, th, z, str, bArr, z2);
            if (crashDetailBeanB == null) {
                al.e("pkg crash datas fail!", new Object[0]);
                if (z) {
                    Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler3 = this.e;
                    if (thread$UncaughtExceptionHandler3 != null && a(thread$UncaughtExceptionHandler3)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                        return;
                    } else if (this.f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                        return;
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                        return;
                    }
                }
                return;
            }
            as.a(z ? "JAVA_CRASH" : "JAVA_CATCH", ap.a(), this.d.e, thread.getName(), ap.a(th), crashDetailBeanB);
            if (!this.b.a(crashDetailBeanB, z)) {
                this.b.b(crashDetailBeanB, z);
            }
            if (z) {
                this.b.a(crashDetailBeanB);
            }
            if (z) {
                Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler4 = this.e;
                if (thread$UncaughtExceptionHandler4 != null && a(thread$UncaughtExceptionHandler4)) {
                    al.e("sys default last handle start!", new Object[0]);
                    this.e.uncaughtException(thread, th);
                    al.e("sys default last handle end!", new Object[0]);
                } else if (this.f != null) {
                    al.e("system handle start!", new Object[0]);
                    this.f.uncaughtException(thread, th);
                    al.e("system handle end!", new Object[0]);
                } else {
                    al.e("crashreport last handle start!", new Object[0]);
                    c();
                    al.e("crashreport last handle end!", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                if (!al.a(th2)) {
                    th2.printStackTrace();
                }
                if (z) {
                    Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler5 = this.e;
                    if (thread$UncaughtExceptionHandler5 != null && a(thread$UncaughtExceptionHandler5)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                    } else if (this.f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                if (z) {
                    Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler6 = this.e;
                    if (thread$UncaughtExceptionHandler6 != null && a(thread$UncaughtExceptionHandler6)) {
                        al.e("sys default last handle start!", new Object[0]);
                        this.e.uncaughtException(thread, th);
                        al.e("sys default last handle end!", new Object[0]);
                    } else if (this.f != null) {
                        al.e("system handle start!", new Object[0]);
                        this.f.uncaughtException(thread, th);
                        al.e("system handle end!", new Object[0]);
                    } else {
                        al.e("crashreport last handle start!", new Object[0]);
                        c();
                        al.e("crashreport last handle end!", new Object[0]);
                    }
                }
                throw th3;
            }
        }
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        synchronized (i) {
            a(thread, th, true, null, null, this.d.R);
        }
    }

    public final synchronized void b() {
        this.g = false;
        al.a("close java monitor!", new Object[0]);
        if ("bugly".equals(Thread.getDefaultUncaughtExceptionHandler().getClass().getName())) {
            al.a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.e);
            this.j--;
        }
    }

    private static void a(CrashDetailBean crashDetailBean, Throwable th, boolean z) {
        String strA;
        String string;
        String name = th.getClass().getName();
        String strA2 = a(th);
        al.e("stack frame :%d, has cause %b", Integer.valueOf(th.getStackTrace().length), Boolean.valueOf(th.getCause() != null));
        String str = "";
        String string2 = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
        Throwable cause = th;
        while (cause != null && cause.getCause() != null) {
            cause = cause.getCause();
        }
        if (cause != null && cause != th) {
            crashDetailBean.n = cause.getClass().getName();
            crashDetailBean.o = a(cause);
            if (cause.getStackTrace().length > 0) {
                crashDetailBean.p = cause.getStackTrace()[0].toString();
            }
            StringBuilder sb = new StringBuilder(name);
            sb.append(":");
            sb.append(strA2);
            sb.append("\n");
            sb.append(string2);
            sb.append("\n......\nCaused by:\n");
            sb.append(crashDetailBean.n);
            sb.append(":");
            sb.append(crashDetailBean.o);
            sb.append("\n");
            strA = a(cause, at.h);
            sb.append(strA);
            string = sb.toString();
            crashDetailBean.q = string;
        } else {
            crashDetailBean.n = name;
            if (at.a().i() && z) {
                al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
                str = " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
            }
            crashDetailBean.o = strA2 + str;
            crashDetailBean.p = string2;
            strA = a(th, at.h);
            crashDetailBean.q = strA;
            string = strA;
        }
        crashDetailBean.u = ap.c(string.getBytes());
        crashDetailBean.z.put(crashDetailBean.B, strA);
    }

    private static boolean a(Thread thread) {
        synchronized (i) {
            try {
                if (h != null && thread.getName().equals(h)) {
                    return true;
                }
                h = thread.getName();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void a() {
        if (this.j >= 10) {
            al.a("java crash handler over %d, no need set.", 10);
            return;
        }
        this.g = true;
        Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            if (av.class.getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                return;
            }
            if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                al.a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
                this.f = defaultUncaughtExceptionHandler;
                this.e = defaultUncaughtExceptionHandler;
            } else {
                al.a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
                this.e = defaultUncaughtExceptionHandler;
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.j++;
        al.a("registered java monitor: %s", toString());
    }

    private static boolean a(Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler) {
        if (thread$UncaughtExceptionHandler == null) {
            return true;
        }
        String name = thread$UncaughtExceptionHandler.getClass().getName();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            if (name.equals(className) && "uncaughtException".equals(methodName)) {
                return false;
            }
        }
        return true;
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            boolean z = strategyBean.f;
            if (z != this.g) {
                al.a("java changed to %b", Boolean.valueOf(z));
                if (strategyBean.f) {
                    a();
                    return;
                }
                b();
            }
        }
    }

    private static String a(Throwable th, int i2) {
        if (th == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (th.getStackTrace() != null) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (i2 > 0 && sb.length() >= i2) {
                        sb.append("\n[Stack over limit size :" + i2 + " , has been cutted !]");
                        return sb.toString();
                    }
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
        } catch (Throwable th2) {
            al.e("gen stack error %s", th2.toString());
        }
        return sb.toString();
    }

    private static String a(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            return "";
        }
        return message.length() <= 1000 ? message : message.substring(0, 1000).concat("\n[Message over limit size:1000, has been cutted!]");
    }
}
