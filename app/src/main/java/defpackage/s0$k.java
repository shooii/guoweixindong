package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s0$k {
    public static final s0$k c = new s0$k(false);
    public volatile Thread a;
    public volatile s0$k b;

    public s0$k() {
        s0.c().g(this, Thread.currentThread());
    }

    public void a(s0$k s0_k) {
        s0.c().f(this, s0_k);
    }

    public void b() {
        Thread thread = this.a;
        if (thread != null) {
            this.a = null;
            LockSupport.unpark(thread);
        }
    }

    public s0$k(boolean z) {
    }
}
