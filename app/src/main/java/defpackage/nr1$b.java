package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nr1$b extends u20 {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ nr1 b;

    public nr1$b(nr1 nr1Var, iy$a iy_a) {
        this.b = nr1Var;
        this.a = iy_a;
    }

    @Override // defpackage.u20
    public void a(int i) {
        iy$a iy_a = this.a;
        if (iy_a != null) {
            iy_a.f(new z30$a("Camera is closed"));
        }
    }

    @Override // defpackage.u20
    public void b(int i, f30 f30Var) {
        if (this.a != null) {
            wn2.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
            this.a.c(null);
        }
    }

    @Override // defpackage.u20
    public void c(int i, w20 w20Var) {
        iy$a iy_a = this.a;
        if (iy_a != null) {
            iy_a.f(new a40$c(w20Var));
        }
    }
}
