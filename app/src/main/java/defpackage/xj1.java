package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xj1 extends tl1 {
    public xj1(String str, int i, long j, String str2, Double d, eg2 eg2Var, Method method) {
        super(str, Double.class, Double.class, i, j, str2, null, d, eg2Var, method, null, null);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Double dT = c55.T(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.f(dT);
        }
        try {
            this.g.invoke(obj, dT);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Double dH1 = xf2Var.H1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.f(dH1);
        }
        if (dH1 != null || this.j == null) {
            try {
                this.g.invoke(obj, dH1);
            } catch (Exception e) {
                od2.a(xf2Var.s0("set " + this.b + " error"), e);
            }
        }
    }
}
