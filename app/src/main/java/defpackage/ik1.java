package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ik1 extends ul1 {
    public ik1(String str, Class cls, int i, long j, String str2, Short sh, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, sh, eg2Var, field);
    }

    @Override // defpackage.ul1
    public void E(Object obj, double d) {
        c(obj, Short.valueOf((short) d));
    }

    @Override // defpackage.ul1
    public void F(Object obj, float f) {
        c(obj, Short.valueOf((short) f));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        c(obj, Short.valueOf((short) i));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        c(obj, Short.valueOf((short) j));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Short shC0 = c55.c0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(shC0);
        }
        try {
            this.h.set(obj, shC0);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Short.valueOf((short) xf2Var.T1());
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Short shValueOf = xf2Var.wasNull() ? null : Short.valueOf((short) xf2Var.T1());
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(shValueOf);
        }
        try {
            this.h.set(obj, shValueOf);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
