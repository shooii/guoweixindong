package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s0$f extends s0$b {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public s0$f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.s0$b
    public boolean a(s0 s0Var, s0$e s0_e, s0$e s0_e2) {
        return j1.a(this.d, s0Var, s0_e, s0_e2);
    }

    @Override // defpackage.s0$b
    public boolean b(s0 s0Var, Object obj, Object obj2) {
        return j1.a(this.e, s0Var, obj, obj2);
    }

    @Override // defpackage.s0$b
    public boolean c(s0 s0Var, s0$k s0_k, s0$k s0_k2) {
        return j1.a(this.c, s0Var, s0_k, s0_k2);
    }

    @Override // defpackage.s0$b
    public s0$e d(s0 s0Var, s0$e s0_e) {
        return (s0$e) this.d.getAndSet(s0Var, s0_e);
    }

    @Override // defpackage.s0$b
    public s0$k e(s0 s0Var, s0$k s0_k) {
        return (s0$k) this.c.getAndSet(s0Var, s0_k);
    }

    @Override // defpackage.s0$b
    public void f(s0$k s0_k, s0$k s0_k2) {
        this.b.lazySet(s0_k, s0_k2);
    }

    @Override // defpackage.s0$b
    public void g(s0$k s0_k, Thread thread) {
        this.a.lazySet(s0_k, thread);
    }
}
