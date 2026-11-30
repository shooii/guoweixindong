package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ae6 implements lh6 {
    public static final re6 b = new ud6();
    public final re6 a;

    public ae6() {
        gb6 gb6VarC = gb6.c();
        uf6 uf6Var = uf6.c;
        xd6 xd6Var = new xd6(gb6VarC, b);
        Charset charset = jc6.a;
        this.a = xd6Var;
    }

    @Override // defpackage.lh6
    public final ih6 a(Class cls) {
        xi6 xi6Var = oh6.a;
        if (!tb6.class.isAssignableFrom(cls)) {
            uf6 uf6Var = uf6.c;
        }
        oe6 oe6VarA = this.a.a(cls);
        if (oe6VarA.zzb()) {
            uf6 uf6Var2 = uf6.c;
            return jf6.i(oh6.r(), ma6.a(), oe6VarA.zza());
        }
        uf6 uf6Var3 = uf6.c;
        return gf6.A(cls, oe6VarA, rf6.a(), od6.a(), oh6.r(), oe6VarA.e() + (-1) != 1 ? ma6.a() : null, le6.a());
    }
}
