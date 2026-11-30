package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lw1$a implements iy$c {
    public final /* synthetic */ lw1 a;

    public lw1$a(lw1 lw1Var) {
        this.a = lw1Var;
    }

    @Override // defpackage.iy$c
    public Object a(iy$a iy_a) {
        hw3.j(this.a.b == null, "The result can only set once!");
        this.a.b = iy_a;
        return "FutureChain[" + this.a + "]";
    }
}
