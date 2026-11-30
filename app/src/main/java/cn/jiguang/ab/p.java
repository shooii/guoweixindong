package cn.jiguang.ab;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p {
    private final int a;
    private final ThreadPoolExecutor b;
    private final Handler c;
    private final a<Object> e;
    private Object g;
    private final AtomicBoolean d = new AtomicBoolean(true);
    private volatile long f = 0;
    private CountDownLatch h = new CountDownLatch(1);

    public p(int i, int i2, a<Object> aVar, String str) {
        this.a = i2;
        this.e = aVar;
        p$1 p_1 = new p$1(this, i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new cn.jiguang.au.c(str));
        this.b = p_1;
        this.c = new p$a(p_1);
    }

    public static /* synthetic */ Looper c() {
        return d();
    }

    private static Looper d() {
        p$2 p_2 = new p$2("jg_step_thread");
        p_2.start();
        Looper looper = p_2.getLooper();
        return looper == null ? Looper.getMainLooper() : looper;
    }

    public synchronized Object a(long j) {
        if (a()) {
            return this.g;
        }
        if (this.d.get()) {
            return null;
        }
        CountDownLatch countDownLatch = this.h;
        try {
            if (j != -1) {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } else {
                countDownLatch.await();
            }
        } catch (InterruptedException unused) {
        }
        if (this.h.getCount() == 0) {
            this.h = new CountDownLatch(1);
        }
        return this.g;
    }

    public void b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.b;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.getQueue().clear();
                this.c.removeMessages(233);
            }
        } catch (Throwable th) {
            Log.w("Step", "clean executor e:" + th);
        }
    }

    public static /* synthetic */ CountDownLatch c(p pVar) {
        return pVar.h;
    }

    public static /* synthetic */ AtomicBoolean b(p pVar) {
        return pVar.d;
    }

    private synchronized long b(long j) {
        long j2 = this.f + j;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j2 < jUptimeMillis) {
            this.f = jUptimeMillis;
            return -1L;
        }
        this.f = j2;
        return j2;
    }

    public static /* synthetic */ Handler a(p pVar) {
        return pVar.c;
    }

    public void a(Object obj) {
        if (a() || obj == null) {
            return;
        }
        this.g = obj;
        this.h.countDown();
        a<Object> aVar = this.e;
        if (aVar != null) {
            aVar.a(obj);
        }
        a(true);
        cn.jiguang.w.f.c("Step", "done!");
    }

    public void a(Callable<?> callable) {
        try {
            long jB = b(this.a);
            if (jB < 0) {
                this.b.submit(callable);
            } else {
                Message messageObtain = Message.obtain();
                messageObtain.what = 233;
                messageObtain.obj = callable;
                this.c.sendMessageAtTime(messageObtain, jB);
            }
            this.d.set(false);
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z) {
        this.c.removeMessages(233);
        if (!this.b.isShutdown()) {
            ThreadPoolExecutor threadPoolExecutor = this.b;
            if (z) {
                threadPoolExecutor.shutdownNow();
            } else {
                threadPoolExecutor.shutdown();
            }
        }
        try {
            this.c.getLooper().quit();
        } catch (Throwable unused) {
        }
        cn.jiguang.w.f.c("Step", "StepParallelScheduler stop !");
    }

    public boolean a() {
        return this.g != null;
    }
}
