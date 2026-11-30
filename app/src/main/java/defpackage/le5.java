package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class le5 implements Runnable {
    public final /* synthetic */ ne5 a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ le5(ne5 ne5Var, AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        this.a = ne5Var;
        this.b = atomicBoolean;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ne5.a(this.a, this.b, this.c, this.d);
    }
}
