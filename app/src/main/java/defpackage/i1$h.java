package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i1$h {
    public static final i1$h c = new i1$h(false);
    public volatile Thread a;
    public volatile i1$h b;

    public i1$h() {
        i1.f.e(this, Thread.currentThread());
    }

    public void a(i1$h i1_h) {
        i1.f.d(this, i1_h);
    }

    public void b() {
        Thread thread = this.a;
        if (thread != null) {
            this.a = null;
            LockSupport.unpark(thread);
        }
    }

    public i1$h(boolean z) {
    }
}
