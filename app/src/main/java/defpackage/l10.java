package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class l10 implements Runnable {
    public final /* synthetic */ y00$g a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ iy$a c;

    public /* synthetic */ l10(y00$g y00_g, AtomicReference atomicReference, iy$a iy_a) {
        this.a = y00_g;
        this.b = atomicReference;
        this.c = iy_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y00$g.d(this.a, this.b, this.c);
    }
}
