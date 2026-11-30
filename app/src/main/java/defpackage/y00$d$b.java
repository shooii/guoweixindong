package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$d$b extends u20 {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ y00$d b;

    public y00$d$b(y00$d y00_d, iy$a iy_a) {
        this.b = y00_d;
        this.a = iy_a;
    }

    @Override // defpackage.u20
    public void a(int i) {
        this.a.f(new m62(3, "Capture request is cancelled because camera is closed", null));
    }

    @Override // defpackage.u20
    public void b(int i, f30 f30Var) {
        this.a.c(null);
    }

    @Override // defpackage.u20
    public void c(int i, w20 w20Var) {
        this.a.f(new m62(2, "Capture request failed with reason " + w20Var.a(), null));
    }
}
