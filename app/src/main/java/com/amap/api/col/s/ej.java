package com.amap.api.col.s;

import android.text.TextUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ej implements ThreadFactory {
    private static final int k;
    private static final int l;
    private static final int m;
    private final AtomicLong a;
    private final ThreadFactory b;
    private final Thread$UncaughtExceptionHandler c;
    private final String d;
    private final Integer e;
    private final Boolean f;
    private final int g;
    private final int h;
    private final BlockingQueue<Runnable> i;
    private final int j;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        k = iAvailableProcessors;
        l = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        m = (iAvailableProcessors * 2) + 1;
    }

    private ej(ej$a ej_a) {
        if (ej$a.a(ej_a) == null) {
            this.b = Executors.defaultThreadFactory();
        } else {
            this.b = ej$a.a(ej_a);
        }
        int iB = ej$a.b(ej_a);
        this.g = iB;
        int i = m;
        this.h = i;
        if (i < iB) {
            lj5.a("maxPoolSize must > corePoolSize!");
            throw null;
        }
        this.j = ej$a.c(ej_a);
        if (ej$a.d(ej_a) == null) {
            this.i = new LinkedBlockingQueue(256);
        } else {
            this.i = ej$a.d(ej_a);
        }
        if (TextUtils.isEmpty(ej$a.e(ej_a))) {
            this.d = "amap-threadpool";
        } else {
            this.d = ej$a.e(ej_a);
        }
        this.e = ej$a.f(ej_a);
        this.f = ej$a.g(ej_a);
        this.c = ej$a.h(ej_a);
        this.a = new AtomicLong();
    }

    public static /* synthetic */ int e() {
        return l;
    }

    public static /* synthetic */ int f() {
        return m;
    }

    private ThreadFactory g() {
        return this.b;
    }

    private String h() {
        return this.d;
    }

    private Boolean i() {
        return this.f;
    }

    private Integer j() {
        return this.e;
    }

    private Thread$UncaughtExceptionHandler k() {
        return this.c;
    }

    public final int a() {
        return this.g;
    }

    public final int b() {
        return this.h;
    }

    public final BlockingQueue<Runnable> c() {
        return this.i;
    }

    public final int d() {
        return this.j;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        new ej$1(this, runnable);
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

    public /* synthetic */ ej(ej$a ej_a, byte b) {
        this(ej_a);
    }
}
