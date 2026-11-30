package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ad2 extends zc4 {
    public static final da4 e;
    public static final da4 f;
    public static final ad2$b i;
    public static boolean j;
    public static final ad2$a k;
    public final ThreadFactory c;
    public final AtomicReference d;
    public static final TimeUnit h = TimeUnit.SECONDS;
    public static final long g = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        ad2$b ad2_b = new ad2$b(new da4("RxCachedThreadSchedulerShutdown"));
        i = ad2_b;
        ad2_b.a();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        da4 da4Var = new da4("RxCachedThreadScheduler", iMax);
        e = da4Var;
        f = new da4("RxCachedWorkerPoolEvictor", iMax);
        j = Boolean.getBoolean("rx3.io-scheduled-release");
        ad2$a ad2_a = new ad2$a(0L, null, da4Var);
        k = ad2_a;
        ad2_a.c();
    }

    public ad2(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference(k);
        c();
    }

    @Override // defpackage.zc4
    public void b() {
        AtomicReference atomicReference = this.d;
        ad2$a ad2_a = k;
        ad2$a ad2_a2 = (ad2$a) atomicReference.getAndSet(ad2_a);
        if (ad2_a2 != ad2_a) {
            ad2_a2.c();
        }
    }

    public void c() {
        ad2$a ad2_a = new ad2$a(g, h, this.c);
        if (gx3.a(this.d, k, ad2_a)) {
            return;
        }
        ad2_a.c();
    }

    public ad2() {
        this(e);
    }
}
