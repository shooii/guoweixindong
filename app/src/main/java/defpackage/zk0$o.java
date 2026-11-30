package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zk0$o implements yr2$c {
    @Override // defpackage.yr2$c
    public /* bridge */ /* synthetic */ void a(yr2 yr2Var, b53 b53Var) {
        b(yr2Var, (sl2) b53Var);
    }

    public void b(yr2 yr2Var, sl2 sl2Var) {
        int length = yr2Var.length();
        yr2Var.s(sl2Var);
        cs csVarM = sl2Var.m();
        if (csVarM instanceof ao3) {
            ao3 ao3Var = (ao3) csVarM;
            int iQ = ao3Var.q();
            al0.a.d(yr2Var.r(), al0$a.ORDERED);
            al0.c.d(yr2Var.r(), Integer.valueOf(iQ));
            ao3Var.s(ao3Var.q() + 1);
        } else {
            al0.a.d(yr2Var.r(), al0$a.BULLET);
            al0.b.d(yr2Var.r(), Integer.valueOf(zk0.m(sl2Var)));
        }
        yr2Var.c(sl2Var, length);
        if (yr2Var.v(sl2Var)) {
            yr2Var.B();
        }
    }
}
