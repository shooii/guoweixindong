package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vy3$e implements kb4 {
    public final int a;
    public final /* synthetic */ vy3 b;

    public vy3$e(vy3 vy3Var, int i) {
        this.b = vy3Var;
        this.a = i;
    }

    public static /* synthetic */ int d(vy3$e vy3_e) {
        return vy3_e.a;
    }

    @Override // defpackage.kb4
    public void a() throws IOException {
        this.b.X(this.a);
    }

    @Override // defpackage.kb4
    public int b(bs1 bs1Var, ip0 ip0Var, int i) {
        return this.b.e0(this.a, bs1Var, ip0Var, i);
    }

    @Override // defpackage.kb4
    public int c(long j) {
        return this.b.i0(this.a, j);
    }

    @Override // defpackage.kb4
    public boolean isReady() {
        return this.b.S(this.a);
    }
}
