package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jm4$a extends ms1 {
    public final /* synthetic */ xd4 b;
    public final /* synthetic */ jm4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm4$a(jm4 jm4Var, xd4 xd4Var, xd4 xd4Var2) {
        super(xd4Var);
        this.c = jm4Var;
        this.b = xd4Var2;
    }

    @Override // defpackage.ms1, defpackage.xd4
    public xd4$a c(long j) {
        xd4$a xd4_aC = this.b.c(j);
        zd4 zd4Var = xd4_aC.a;
        zd4 zd4Var2 = new zd4(zd4Var.a, zd4Var.b + jm4.a(this.c));
        zd4 zd4Var3 = xd4_aC.b;
        return new xd4$a(zd4Var2, new zd4(zd4Var3.a, zd4Var3.b + jm4.a(this.c)));
    }
}
