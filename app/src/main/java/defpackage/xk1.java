package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xk1 extends ul1 {
    public xk1(String str, Class cls, int i, long j, String str2, Long l, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, l, eg2Var, field);
    }

    @Override // defpackage.ul1
    public void E(Object obj, double d) {
        c(obj, Long.valueOf((long) d));
    }

    @Override // defpackage.ul1
    public void F(Object obj, float f) {
        c(obj, Long.valueOf((long) f));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Long lA0 = c55.a0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.i(lA0);
        }
        try {
            this.h.set(obj, lA0);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.U1();
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Long lU1 = xf2Var.U1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.i(lU1);
        }
        try {
            this.h.set(obj, lU1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
