package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ak5 extends xj5 implements Thread$UncaughtExceptionHandler {
    public static ExecutorService e;
    public static WeakReference g;
    public Context d;
    public static Set f = Collections.synchronizedSet(new HashSet());
    public static final ThreadFactory h = new ak5$b();

    public ak5(Context context) {
        this.d = context;
        try {
            Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.a = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler != null) {
                String string = defaultUncaughtExceptionHandler.toString();
                if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                    this.b = false;
                    return;
                }
            }
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.b = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ Context f(ak5 ak5Var) {
        return ak5Var.d;
    }

    public static synchronized ak5 g(Context context, er5 er5Var) {
        if (er5Var == null) {
            throw new sq5("sdk info is null");
        }
        if (er5Var.a() == null || "".equals(er5Var.a())) {
            throw new sq5("sdk name is invalid");
        }
        try {
            if (!f.add(Integer.valueOf(er5Var.hashCode()))) {
                return (ak5) xj5.c;
            }
            xj5 ak5Var = xj5.c;
            if (ak5Var == null) {
                ak5Var = new ak5(context);
                xj5.c = ak5Var;
            } else {
                ak5Var.b = false;
            }
            ak5Var.e(er5Var, ak5Var.b);
            return (ak5) xj5.c;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void h(er5 er5Var, String str, String str2, String str3, String str4) {
        i(er5Var, str, str2, str3, "", str4);
    }

    public static void i(er5 er5Var, String str, String str2, String str3, String str4, String str5) {
        try {
            if (xj5.c != null) {
                xj5.c.d(er5Var, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(er5 er5Var, String str, sq5 sq5Var) {
        if (sq5Var != null) {
            i(er5Var, str, sq5Var.c(), sq5Var.d(), sq5Var.e(), sq5Var.b());
        }
    }

    public static synchronized void k() {
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler;
        try {
            ExecutorService executorService = e;
            if (executorService != null) {
                executorService.shutdown();
            }
            vk5.i();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (xj5.c != null) {
                Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                xj5 xj5Var = xj5.c;
                if (defaultUncaughtExceptionHandler == xj5Var && (thread$UncaughtExceptionHandler = xj5Var.a) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(thread$UncaughtExceptionHandler);
                }
            }
            xj5.c = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void l(Throwable th, String str, String str2) {
        try {
            xj5 xj5Var = xj5.c;
            if (xj5Var != null) {
                xj5Var.b(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void m(er5 er5Var, String str, String str2) {
        try {
            xj5 xj5Var = xj5.c;
            if (xj5Var != null) {
                xj5Var.d(er5Var, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void n() {
        WeakReference weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            yj5.c((Context) g.get());
            return;
        }
        xj5 xj5Var = xj5.c;
        if (xj5Var != null) {
            xj5Var.a();
        }
    }

    @Override // defpackage.xj5
    public final void a() {
        yj5.c(this.d);
    }

    @Override // defpackage.xj5
    public final void b(Throwable th, int i, String str, String str2) {
        bk5.f(this.d, th, i, str, str2);
    }

    @Override // defpackage.xj5
    public final void d(er5 er5Var, String str, String str2) {
        bk5.h(er5Var, this.d, str2, str);
    }

    @Override // defpackage.xj5
    public final void e(er5 er5Var, boolean z) {
        try {
            jm5.f().d(new ak5$a(this, er5Var, z));
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        b(th, 0, null, null);
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.a;
        if (thread$UncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(thread$UncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.a.uncaughtException(thread, th);
        }
    }
}
