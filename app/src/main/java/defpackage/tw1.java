package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class tw1 implements Callable {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ yl2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ tw1(iy$a iy_a, yl2 yl2Var, long j) {
        this.a = iy_a;
        this.b = yl2Var;
        this.c = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return vw1.e(this.a, this.b, this.c);
    }
}
