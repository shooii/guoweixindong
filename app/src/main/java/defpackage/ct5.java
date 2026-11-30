package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ct5 extends lw4 {
    public final /* synthetic */ lw4$a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct5(lw4$a lw4_a, uh1[] uh1VarArr, boolean z, int i) {
        super(uh1VarArr, z, i);
        this.d = lw4_a;
    }

    @Override // defpackage.lw4
    public final void b(pa$b pa_b, mw4 mw4Var) {
        lw4$a.f(this.d).accept(pa_b, mw4Var);
    }
}
