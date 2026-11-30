package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class xh0 extends zc4 {
    public static final xh0$a e;
    public static final da4 f;
    public static final int g = c(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());
    public static final xh0$b h;
    public final ThreadFactory c;
    public final AtomicReference d;

    static {
        xh0$b xh0_b = new xh0$b(new da4("RxComputationShutdown"));
        h = xh0_b;
        xh0_b.a();
        da4 da4Var = new da4("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f = da4Var;
        xh0$a xh0_a = new xh0$a(0, da4Var);
        e = xh0_a;
        xh0_a.a();
    }

    public xh0(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference(e);
        d();
    }

    public static int c(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // defpackage.zc4
    public void b() {
        AtomicReference atomicReference = this.d;
        xh0$a xh0_a = e;
        xh0$a xh0_a2 = (xh0$a) atomicReference.getAndSet(xh0_a);
        if (xh0_a2 != xh0_a) {
            xh0_a2.a();
        }
    }

    public void d() {
        xh0$a xh0_a = new xh0$a(g, this.c);
        if (gx3.a(this.d, e, xh0_a)) {
            return;
        }
        xh0_a.a();
    }

    public xh0() {
        this(f);
    }
}
