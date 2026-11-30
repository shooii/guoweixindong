package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class r65 implements ku4$a {
    public final u65 a;
    public final im b;
    public final Iterable c;
    public final q35 d;
    public final int e;

    public r65(u65 u65Var, im imVar, Iterable iterable, q35 q35Var, int i) {
        this.a = u65Var;
        this.b = imVar;
        this.c = iterable;
        this.d = q35Var;
        this.e = i;
    }

    public static ku4$a a(u65 u65Var, im imVar, Iterable iterable, q35 q35Var, int i) {
        return new r65(u65Var, imVar, iterable, q35Var, i);
    }

    @Override // defpackage.ku4$a
    public Object execute() {
        return u65.c(this.a, this.b, this.c, this.d, this.e);
    }
}
