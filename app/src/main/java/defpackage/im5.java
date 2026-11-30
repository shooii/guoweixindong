package defpackage;

import android.text.TextUtils;
import com.umeng.analytics.pro.bc;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class im5 implements ThreadFactory {
    public static final int k;
    public static final int l;
    public static final int m;
    public final AtomicLong a;
    public final ThreadFactory b;
    public final Thread$UncaughtExceptionHandler c;
    public final String d;
    public final Integer e;
    public final Boolean f;
    public final int g;
    public final int h;
    public final BlockingQueue i;
    public final int j;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        k = iAvailableProcessors;
        l = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        m = (iAvailableProcessors * 2) + 1;
    }

    public im5(im5$b im5_b) {
        this.b = im5$b.d(im5_b) == null ? Executors.defaultThreadFactory() : im5$b.d(im5_b);
        int iE = im5$b.e(im5_b);
        this.g = iE;
        int i = m;
        this.h = i;
        if (i < iE) {
            lj5.a("maxPoolSize must > corePoolSize!");
            throw null;
        }
        this.j = im5$b.g(im5_b);
        this.i = im5$b.h(im5_b) == null ? new LinkedBlockingQueue(bc.e) : im5$b.h(im5_b);
        this.d = TextUtils.isEmpty(im5$b.i(im5_b)) ? "amap-threadpool" : im5$b.i(im5_b);
        this.e = im5$b.j(im5_b);
        this.f = im5$b.k(im5_b);
        this.c = im5$b.l(im5_b);
        this.a = new AtomicLong();
    }

    public static /* synthetic */ int e() {
        return l;
    }

    public static /* synthetic */ int f() {
        return m;
    }

    public final int a() {
        return this.g;
    }

    public final int b() {
        return this.h;
    }

    public final BlockingQueue c() {
        return this.i;
    }

    public final int d() {
        return this.j;
    }

    public final ThreadFactory g() {
        return this.b;
    }

    public final String h() {
        return this.d;
    }

    public final Boolean i() {
        return this.f;
    }

    public final Integer j() {
        return this.e;
    }

    public final Thread$UncaughtExceptionHandler k() {
        return this.c;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        new im5$a(this, runnable);
        Thread threadNewThread = g().newThread(runnable);
        if (h() != null) {
            threadNewThread.setName(String.format(h() + "-%d", Long.valueOf(this.a.incrementAndGet())));
        }
        if (k() != null) {
            threadNewThread.setUncaughtExceptionHandler(k());
        }
        if (j() != null) {
            threadNewThread.setPriority(j().intValue());
        }
        if (i() != null) {
            threadNewThread.setDaemon(i().booleanValue());
        }
        return threadNewThread;
    }

    public /* synthetic */ im5(im5$b im5_b, byte b) {
        this(im5_b);
    }
}
