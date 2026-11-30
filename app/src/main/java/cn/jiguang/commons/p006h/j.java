package cn.jiguang.commons.p006h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.commons.C.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j {
    private final Handler g;
    private final HandlerThread h;
    private final a i;
    private volatile long l;
    private volatile j$k m;
    private volatile boolean n;
    private final AtomicLong a = new AtomicLong(0);
    private final AtomicLong c = new AtomicLong(0);
    private final AtomicLong d = new AtomicLong(0);
    private final AtomicLong e = new AtomicLong(0);
    private final Runnable o = new j$a(this);
    private final Runnable p = new j$b(this);
    private final Runnable q = new j$c(this);
    private final Runnable r = new j$d(this);
    private final Runnable s = new j$e(this);
    private final j$i t = new j$i(this, null);
    private final j$h u = new j$h(this, null);
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final AtomicBoolean k = new AtomicBoolean(false);
    private final Handler f = c();

    public j(long j, boolean z) {
        this.l = c(j);
        this.n = z;
        HandlerThread handlerThreadA = a();
        this.h = handlerThreadA;
        this.g = new Handler(handlerThreadA.getLooper());
        this.i = a.c();
        cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "PeriodicTaskScheduler initialized with interval: " + this.l + "ms");
    }

    private void a(Message message) {
        j$g j_g;
        if (this.m == null || (j_g = (j$g) message.obj) == null) {
            return;
        }
        try {
            String str = j_g.a;
            int iHashCode = str.hashCode();
            if (iHashCode == -1897185151) {
                if (str.equals("started")) {
                    this.m.c();
                }
            } else if (iHashCode == -1884319283) {
                if (str.equals("stopped")) {
                    this.m.a();
                }
            } else if (iHashCode == 3552645) {
                if (str.equals("task")) {
                    this.m.a(j_g.b);
                }
            } else if (iHashCode == 96784904 && str.equals("error")) {
                this.m.a(j_g.c);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Error in main thread callback: " + e.getMessage(), e);
            this.e.incrementAndGet();
        }
    }

    private void c(Message message) {
        try {
            int i = message.what;
            if (i == 2) {
                g();
            } else if (i == 3) {
                i();
            } else {
                if (i != 4) {
                    return;
                }
                a(message);
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Error handling main thread message: " + e.getMessage(), e);
        }
    }

    private void d() {
        if (!this.j.get()) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task scheduler not running, skipping task");
            return;
        }
        if (!this.h.isAlive()) {
            cn.jiguang.commons.w.a.c("PeriodicTaskScheduler", "Background thread is not alive: " + this.h.getState());
            this.e.incrementAndGet();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.a.incrementAndGet();
            this.c.set(jCurrentTimeMillis2);
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task triggered at: " + jCurrentTimeMillis2 + ", task count: " + this.a.get());
            if (this.m != null) {
                a(jCurrentTimeMillis2);
            } else {
                cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "No task callback set");
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Error in task handling", e);
            this.e.incrementAndGet();
            if (this.m != null) {
                a("Task error: " + e.getMessage());
            }
        } finally {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            this.d.addAndGet(jCurrentTimeMillis3);
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task execution completed in " + jCurrentTimeMillis3 + "ms");
            e();
        }
    }

    private void e() {
        if (!this.j.get() || !this.h.isAlive()) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task scheduler not running or background thread dead, skipping next task");
            return;
        }
        cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Scheduling next task in " + this.l + "ms");
        this.g.postDelayed(this.o, this.l);
    }

    private void g() {
        if (this.j.compareAndSet(false, true)) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task scheduler started with interval: " + this.l + "ms");
            this.g.post(this.p);
        }
    }

    private void i() {
        if (this.j.compareAndSet(true, false)) {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "Task scheduler stopped");
            this.g.post(this.q);
        }
    }

    public static /* synthetic */ Handler j(j jVar) {
        return jVar.g;
    }

    public static /* synthetic */ AtomicLong k(j jVar) {
        return jVar.e;
    }

    public void f() {
        if (this.k.compareAndSet(false, true)) {
            this.f.sendEmptyMessage(2);
        }
    }

    public void h() {
        if (this.k.compareAndSet(true, false)) {
            this.f.sendEmptyMessage(3);
        }
    }

    public static /* synthetic */ a f(j jVar) {
        return jVar.i;
    }

    public static /* synthetic */ AtomicBoolean h(j jVar) {
        return jVar.j;
    }

    public static /* synthetic */ Runnable i(j jVar) {
        return jVar.s;
    }

    public static /* synthetic */ Handler g(j jVar) {
        return jVar.f;
    }

    private Handler c() {
        return new j$f(this, Looper.getMainLooper());
    }

    public static /* synthetic */ j$k c(j jVar) {
        return jVar.m;
    }

    private long c(long j) {
        String str;
        long j2 = 30000;
        if (j < 30000) {
            str = "Task interval too small, using minimum: 30000";
        } else {
            j2 = 300000;
            if (j <= 300000) {
                return j;
            }
            str = "Task interval too large, using maximum: 300000";
        }
        cn.jiguang.commons.w.a.f("PeriodicTaskScheduler", str);
        return j2;
    }

    public static /* synthetic */ Runnable e(j jVar) {
        return jVar.r;
    }

    private void a(long j) {
        if (this.n) {
            this.t.a(j);
            this.i.a(this.t);
        } else {
            cn.jiguang.commons.w.a.a("PeriodicTaskScheduler", "sending task callback to main thread");
            this.f.obtainMessage(4, new j$g("task", j)).sendToTarget();
        }
    }

    private HandlerThread a() {
        HandlerThread handlerThread = new HandlerThread("jg_c_hrt");
        handlerThread.setPriority(5);
        handlerThread.start();
        return handlerThread;
    }

    public void a(j$k j_k) {
        this.m = j_k;
    }

    public static /* synthetic */ void a(j jVar) {
        jVar.d();
    }

    public static /* synthetic */ void a(j jVar, Message message) {
        jVar.c(message);
    }

    private void a(String str) {
        if (!this.n) {
            this.f.obtainMessage(4, new j$g("error", str)).sendToTarget();
        } else {
            this.u.a(str);
            this.i.a(this.u);
        }
    }

    public static /* synthetic */ boolean d(j jVar) {
        return jVar.n;
    }
}
