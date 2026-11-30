package com.amap.api.mapcore2d;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.amap.api.mapcore2d.do, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Cdo extends dl implements Thread$UncaughtExceptionHandler {
    private static ExecutorService e;
    private static WeakReference<Context> g;
    private Context d;
    private List<do$a> i;
    private static Set<Integer> f = Collections.synchronizedSet(new HashSet());
    private static final ThreadFactory h = new do$2();

    private Cdo(Context context, da daVar) {
        this.d = context;
        f();
    }

    public static synchronized Cdo a(Context context, da daVar) throws cp {
        if (daVar == null) {
            throw new cp("sdk info is null");
        }
        if (daVar.a() == null || "".equals(daVar.a())) {
            throw new cp("sdk name is invalid");
        }
        try {
            new dq().a(context);
            if (!f.add(Integer.valueOf(daVar.hashCode()))) {
                return (Cdo) dl.a;
            }
            dl cdo = dl.a;
            if (cdo == null) {
                cdo = new Cdo(context, daVar);
                dl.a = cdo;
            } else {
                cdo.c = false;
            }
            cdo.a(context, daVar, cdo.c);
            return (Cdo) dl.a;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void b() {
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler;
        try {
            ExecutorService executorService = e;
            if (executorService != null) {
                executorService.shutdown();
            }
            em.a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (dl.a != null) {
                Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                dl dlVar = dl.a;
                if (defaultUncaughtExceptionHandler == dlVar && (thread$UncaughtExceptionHandler = dlVar.b) != null) {
                    Thread.setDefaultUncaughtExceptionHandler(thread$UncaughtExceptionHandler);
                }
            }
            dl.a = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void c() {
        WeakReference<Context> weakReference = g;
        if (weakReference != null && weakReference.get() != null) {
            dm.b(g.get());
            return;
        }
        dl dlVar = dl.a;
        if (dlVar != null) {
            dlVar.a();
        }
    }

    public static synchronized ExecutorService d() {
        try {
            ExecutorService executorService = e;
            if (executorService == null || executorService.isShutdown()) {
                e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), h);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return e;
    }

    public static synchronized Cdo e() {
        return (Cdo) dl.a;
    }

    private void f() {
        try {
            Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        a(thread, th);
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.b;
        if (thread$UncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(thread$UncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            dl dlVar = dl.a;
            if (dlVar != null) {
                dlVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void b(da daVar, String str, String str2) {
        try {
            dl dlVar = dl.a;
            if (dlVar != null) {
                dlVar.a(daVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ Context a(Cdo cdo) {
        return cdo.d;
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(da daVar, String str, String str2) {
        dp.b(daVar, this.d, str2, str);
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(Throwable th, int i, String str, String str2) {
        dp.a(this.d, th, i, str, str2);
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a() {
        dm.b(this.d);
    }

    @Override // com.amap.api.mapcore2d.dl
    public void a(Context context, da daVar, boolean z) {
        try {
            ExecutorService executorServiceD = d();
            if (executorServiceD != null && !executorServiceD.isShutdown()) {
                executorServiceD.submit(new do$1(this, context, daVar, z));
            }
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(da daVar, String str, String str2, String str3, String str4) {
        try {
            if (dl.a != null) {
                dl.a.a(daVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",code:" + str4, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(da daVar, String str, cp cpVar) {
        if (cpVar != null) {
            a(daVar, str, cpVar.c(), cpVar.d(), cpVar.b());
        }
    }

    private void a(Thread thread, Throwable th) {
        for (int i = 0; i < this.i.size() && i < 10; i++) {
            try {
                do$a do_a = this.i.get(i);
                if (do_a != null) {
                    do_a.a(thread, th);
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }
}
