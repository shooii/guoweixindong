package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nj1 extends tl1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public nj1(String str, int i, long j, String str2, Boolean bool, eg2 eg2Var, Method method) {
        Class cls = Boolean.TYPE;
        super(str, cls, cls, i, j, str2, null, bool, eg2Var, method, null, null);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        try {
            this.g.invoke(obj, Boolean.valueOf(xf2Var.F1()));
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        try {
            this.g.invoke(obj, Boolean.valueOf(c55.P(obj2)));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.E1();
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        try {
            this.g.invoke(obj, Boolean.valueOf(xf2Var.F1()));
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
