package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rl2$a implements iy$c {
    public final /* synthetic */ rl2 a;

    public rl2$a(rl2 rl2Var) {
        this.a = rl2Var;
    }

    @Override // defpackage.iy$c
    public Object a(iy$a iy_a) {
        hw3.j(this.a.f == null, "The result can only set once!");
        this.a.f = iy_a;
        return "ListFuture[" + this + "]";
    }
}
