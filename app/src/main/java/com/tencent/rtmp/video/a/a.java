package com.tencent.rtmp.video.a;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a {
    final ThreadPoolExecutor a;
    final Handler b;
    final List<a$a> c;

    private a(String str) {
        this.a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), b.a(str));
        this.b = new Handler(Looper.getMainLooper());
        this.c = new ArrayList();
    }

    public final void a(Runnable runnable, long j) {
        a$a a_a = new a$a(this, runnable, j);
        synchronized (this) {
            this.c.add(a_a);
        }
        a_a.e.b.postDelayed(a_a.c, a_a.d);
    }

    public final void b(Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.execute(c.a(runnable, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.a.remove(runnable);
        synchronized (this) {
            try {
                Iterator<a$a> it = this.c.iterator();
                while (it.hasNext()) {
                    a$a next = it.next();
                    if (next != null && runnable == next.a) {
                        next.e.b.removeCallbacks(next.c);
                        next.e.a.remove(next.b);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Runnable runnable) {
        this.a.execute(runnable);
    }

    private a(byte b) {
        this("SequenceTaskRunner_");
    }

    public a() {
        this((byte) 0);
    }
}
