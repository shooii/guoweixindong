package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl1 extends ul1 {
    public fl1(String str, Class cls, int i, long j, String str2, Byte b, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, b, eg2Var, field);
    }

    @Override // defpackage.ul1
    public void E(Object obj, double d) {
        c(obj, Byte.valueOf((byte) d));
    }

    @Override // defpackage.ul1
    public void F(Object obj, float f) {
        c(obj, Byte.valueOf((byte) f));
    }

    @Override // defpackage.ul1
    public void G(Object obj, short s) {
        c(obj, Byte.valueOf((byte) s));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        c(obj, Byte.valueOf((byte) i));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        c(obj, Byte.valueOf((byte) j));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Byte bQ = c55.Q(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bQ);
        }
        try {
            this.h.set(obj, bQ);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Byte.valueOf((byte) xf2Var.T1());
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Integer numS1 = xf2Var.S1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.h(numS1);
        }
        try {
            this.h.set(obj, numS1 == null ? null : Byte.valueOf(numS1.byteValue()));
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
