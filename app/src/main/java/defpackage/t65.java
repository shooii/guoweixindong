package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class t65 implements ku4$a {
    public final u65 a;
    public final q35 b;
    public final int c;

    public t65(u65 u65Var, q35 q35Var, int i) {
        this.a = u65Var;
        this.b = q35Var;
        this.c = i;
    }

    public static ku4$a a(u65 u65Var, q35 q35Var, int i) {
        return new t65(u65Var, q35Var, i);
    }

    @Override // defpackage.ku4$a
    public Object execute() {
        return u65.d(this.a, this.b, this.c);
    }
}
