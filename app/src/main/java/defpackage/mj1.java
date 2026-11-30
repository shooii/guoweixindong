package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mj1 extends ul1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public mj1(String str, int i, long j, String str2, Boolean bool, eg2 eg2Var, Field field) {
        Class cls = Boolean.TYPE;
        super(str, cls, cls, i, j, str2, bool, eg2Var, field);
    }

    @Override // defpackage.ul1
    public void H(Object obj, boolean z) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(Boolean.valueOf(z));
        }
        long j = this.i;
        if (j != -1) {
            md2.a.putBoolean(obj, j, z);
            return;
        }
        try {
            this.h.setBoolean(obj, z);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        H(obj, c55.P(Integer.valueOf(i)));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            if ((this.e & xf2$d.IgnoreSetNullValue.mask) != 0) {
                return;
            }
            H(obj, false);
        } else if (obj2 instanceof Boolean) {
            H(obj, ((Boolean) obj2).booleanValue());
        } else {
            uf2.a("set ", this.b, " error, type not support ", obj2.getClass());
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.E1();
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        boolean zF1 = xf2Var.F1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(Boolean.valueOf(zF1));
        }
        try {
            this.h.setBoolean(obj, zF1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
