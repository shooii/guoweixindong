package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zk0$n implements yr2$c {
    @Override // defpackage.yr2$c
    public /* bridge */ /* synthetic */ void a(yr2 yr2Var, b53 b53Var) {
        b(yr2Var, (a62) b53Var);
    }

    public void b(yr2 yr2Var, a62 a62Var) {
        ek4 ek4Var = yr2Var.configuration().c().get(a62.class);
        if (ek4Var == null) {
            yr2Var.s(a62Var);
            return;
        }
        int length = yr2Var.length();
        yr2Var.s(a62Var);
        if (length == yr2Var.length()) {
            yr2Var.builder().a((char) 65532);
        }
        sr2 sr2VarConfiguration = yr2Var.configuration();
        boolean z = a62Var.f() instanceof cl2;
        String strB = sr2VarConfiguration.a().b(a62Var.m());
        i54 i54VarR = yr2Var.r();
        l72.a.d(i54VarR, strB);
        l72.b.d(i54VarR, Boolean.valueOf(z));
        l72.c.d(i54VarR, null);
        yr2Var.b(length, ek4Var.a(sr2VarConfiguration, i54VarR));
    }
}
