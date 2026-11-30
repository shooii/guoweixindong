package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ m0$a b;
    public final /* synthetic */ List c;

    public /* synthetic */ l0(Throwable th, m0$a m0_a, List list) {
        this.a = th;
        this.b = m0_a;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.d(this.a, this.b, this.c);
    }
}
