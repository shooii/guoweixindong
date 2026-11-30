package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kv3$a extends qs1 {
    public final iz4$c f;
    public final /* synthetic */ kv3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv3$a(kv3 kv3Var, iz4 iz4Var) {
        super(iz4Var);
        this.g = kv3Var;
        this.f = new iz4$c();
    }

    @Override // defpackage.qs1, defpackage.iz4
    public iz4$b g(int i, iz4$b iz4_b, boolean z) {
        iz4$b iz4_bG = super.g(i, iz4_b, z);
        if (super.n(iz4_bG.c, this.f).e()) {
            iz4_bG.u(iz4_b.a, iz4_b.b, iz4_b.c, iz4_b.d, iz4_b.e, i3.g, true);
            return iz4_bG;
        }
        iz4_bG.f = true;
        return iz4_bG;
    }
}
