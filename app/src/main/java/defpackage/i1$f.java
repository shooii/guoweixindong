package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i1$f extends i1$b {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public i1$f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.i1$b
    public boolean a(i1 i1Var, i1$e i1_e, i1$e i1_e2) {
        return j1.a(this.d, i1Var, i1_e, i1_e2);
    }

    @Override // defpackage.i1$b
    public boolean b(i1 i1Var, Object obj, Object obj2) {
        return j1.a(this.e, i1Var, obj, obj2);
    }

    @Override // defpackage.i1$b
    public boolean c(i1 i1Var, i1$h i1_h, i1$h i1_h2) {
        return j1.a(this.c, i1Var, i1_h, i1_h2);
    }

    @Override // defpackage.i1$b
    public void d(i1$h i1_h, i1$h i1_h2) {
        this.b.lazySet(i1_h, i1_h2);
    }

    @Override // defpackage.i1$b
    public void e(i1$h i1_h, Thread thread) {
        this.a.lazySet(i1_h, thread);
    }
}
