package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class lh0 implements gz3 {
    public final ph0 a;
    public final qg0 b;

    public lh0(ph0 ph0Var, qg0 qg0Var) {
        this.a = ph0Var;
        this.b = qg0Var;
    }

    public static gz3 a(ph0 ph0Var, qg0 qg0Var) {
        return new lh0(ph0Var, qg0Var);
    }

    @Override // defpackage.gz3
    public Object get() {
        return ph0.i(this.a, this.b);
    }
}
