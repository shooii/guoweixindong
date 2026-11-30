package cn.jiguang.commons.C;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private volatile ThreadPoolExecutor a;
    private volatile ThreadPoolExecutor c;
    private volatile ThreadPoolExecutor d;
    private volatile ThreadPoolExecutor e;
    private volatile ScheduledThreadPoolExecutor f;
    private final Object g;
    private final Object h;
    private final Object i;
    private final Object j;
    private final Object k;

    private a() {
        this.g = new Object();
        this.h = new Object();
        this.i = new Object();
        this.j = new Object();
        this.k = new Object();
    }

    private void a() {
        if (this.f == null || this.f.isShutdown()) {
            synchronized (this.k) {
                try {
                    if (this.f == null || this.f.isShutdown()) {
                        if (this.f != null) {
                            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "scheduled pool shutdown, recreating");
                            this.f = null;
                        }
                        this.f = new ScheduledThreadPoolExecutor(2, new a$d("jg_c_scheduled"), new a$c(null));
                        this.f.setKeepAliveTime(30L, TimeUnit.SECONDS);
                        this.f.allowCoreThreadTimeOut(true);
                        cn.jiguang.commons.w.a.a("SdkThreadPoolManager", "scheduledthreadpoolexecutor initialized on demand:corePoolSize=2, keepAliveTime=30s");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static a c() {
        return a$e.a();
    }

    private ThreadPoolExecutor d() {
        if (this.c == null || this.c.isShutdown()) {
            synchronized (this.h) {
                try {
                    if (this.c == null || this.c.isShutdown()) {
                        if (this.c != null) {
                            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "app collection pool shutdown, recreating");
                            this.c = null;
                        }
                        this.c = a(new a$b(1, 2, 20, 60L, "jg_c_ac", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    private ThreadPoolExecutor e() {
        if (this.e == null || this.e.isShutdown()) {
            synchronized (this.j) {
                try {
                    if (this.e == null || this.e.isShutdown()) {
                        if (this.e != null) {
                            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "device info pool shutdown, recreating");
                            this.e = null;
                        }
                        this.e = a(new a$b(2, 3, 80, 45L, "jg_c_dev", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.e;
    }

    private ThreadPoolExecutor f() {
        if (this.a == null || this.a.isShutdown()) {
            synchronized (this.g) {
                try {
                    if (this.a == null || this.a.isShutdown()) {
                        if (this.a != null) {
                            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "light task pool shutdown, recreating");
                            this.a = null;
                        }
                        this.a = a(new a$b(1, 2, 10, 30L, "jg_c_lt", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    private ThreadPoolExecutor g() {
        if (this.d == null || this.d.isShutdown()) {
            synchronized (this.i) {
                try {
                    if (this.d == null || this.d.isShutdown()) {
                        if (this.d != null) {
                            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "network pool shutdown, recreating");
                            this.d = null;
                        }
                        this.d = a(new a$b(1, 2, 10, 120L, "jg_c_net", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    public ScheduledFuture a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "task is null, cannot schedule");
            return null;
        }
        try {
            a();
            if (this.f != null) {
                return this.f.schedule(runnable, j, timeUnit);
            }
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "scheduled threadpool is null");
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("SdkThreadPoolManager", "failed to schedule task:".concat(runnable.getClass().getSimpleName()), e);
            return null;
        }
    }

    private ThreadPoolExecutor a(a$b a_b) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(a_b.a, a_b.b, a_b.d, TimeUnit.SECONDS, new LinkedBlockingQueue(a_b.c), new a$d(a_b.e), new a$c(null));
        if (a_b.f) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        cn.jiguang.commons.w.a.a("SdkThreadPoolManager", a_b.e + " initialized: core=" + a_b.a + ", max=" + a_b.b + ", queue=" + a_b.c);
        return threadPoolExecutor;
    }

    public ThreadPoolExecutor a(a$g a_g) {
        int i = a$a.a[a_g.ordinal()];
        if (i == 1) {
            return f();
        }
        if (i == 2) {
            return d();
        }
        if (i != 3) {
            return i != 4 ? f() : e();
        }
        return g();
    }

    public ScheduledFuture a(Runnable runnable, long j) {
        return a(runnable, j, TimeUnit.MILLISECONDS);
    }

    public boolean a(Runnable runnable) {
        return a(runnable, a$g.LIGHT_TASK);
    }

    public boolean a(Runnable runnable, a$g a_g) {
        if (runnable == null) {
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "task is null, cannot execute");
            return false;
        }
        try {
            ThreadPoolExecutor threadPoolExecutorA = a(a_g);
            if (threadPoolExecutorA != null) {
                threadPoolExecutorA.execute(runnable);
                return true;
            }
            cn.jiguang.commons.w.a.f("SdkThreadPoolManager", "threadpool for type " + a_g + " is null");
            return false;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("SdkThreadPoolManager", "failed to submit task:".concat(runnable.getClass().getSimpleName()), e);
            return false;
        }
    }
}
