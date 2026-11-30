package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r2$c extends WeakReference {
    public final fi2 a;
    public final boolean b;
    public u64 c;

    public r2$c(fi2 fi2Var, q81 q81Var, ReferenceQueue referenceQueue, boolean z) {
        super(q81Var, referenceQueue);
        this.a = (fi2) cw3.d(fi2Var);
        this.c = (q81Var.c() && z) ? (u64) cw3.d(q81Var.b()) : null;
        this.b = q81Var.c();
    }

    public void a() {
        this.c = null;
        clear();
    }
}
