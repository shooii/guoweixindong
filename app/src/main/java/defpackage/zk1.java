package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zk1 extends tl1 {
    public zk1(String str, int i, long j, String str2, Locale locale, Long l, eg2 eg2Var, Method method) {
        super(str, Long.class, Long.class, i, j, str2, locale, l, eg2Var, method, null, null);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void A(xf2 xf2Var, Object obj) {
        Long lU1 = xf2Var.U1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.i(lU1);
        }
        try {
            this.g.invoke(obj, lU1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Long lA0 = c55.a0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.i(lA0);
        }
        try {
            this.g.invoke(obj, lA0);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Long lU1 = xf2Var.U1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.i(lU1);
        }
        try {
            this.g.invoke(obj, lU1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
