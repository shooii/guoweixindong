package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ek1 extends ul1 {
    public ek1(String str, Class cls, int i, long j, String str2, Float f, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, f, eg2Var, field);
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        float fW = c55.W(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(fW);
        }
        try {
            this.h.setFloat(obj, fW);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Float.valueOf(xf2Var.O1());
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        float fO1 = xf2Var.O1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(fO1);
        }
        try {
            this.h.setFloat(obj, fO1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
