package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h45$a implements vd4 {
    public final np3 a = new np3(new byte[4]);
    public final /* synthetic */ h45 b;

    public h45$a(h45 h45Var) {
        this.b = h45Var;
    }

    @Override // defpackage.vd4
    public void a(op3 op3Var) {
        if (op3Var.Q() == 0 && (op3Var.Q() & 128) != 0) {
            op3Var.g0(6);
            int iA = op3Var.a() / 4;
            for (int i = 0; i < iA; i++) {
                op3Var.t(this.a, 4);
                int iH = this.a.h(16);
                this.a.r(3);
                np3 np3Var = this.a;
                if (iH == 0) {
                    np3Var.r(13);
                } else {
                    int iH2 = np3Var.h(13);
                    if (h45.h(this.b).get(iH2) == null) {
                        h45.h(this.b).put(iH2, new wd4(new h45$b(this.b, iH2)));
                        h45.m(this.b);
                    }
                }
            }
            if (h45.n(this.b) != 2) {
                h45.h(this.b).remove(0);
            }
        }
    }

    @Override // defpackage.vd4
    public void b(pz4 pz4Var, pd1 pd1Var, i45$d i45_d) {
    }
}
