package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ij1 extends ul1 {
    public ij1(String str, Class cls, int i, long j, String str2, Boolean bool, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, bool, eg2Var, field);
    }

    @Override // defpackage.ul1
    public void H(Object obj, boolean z) {
        c(obj, Boolean.valueOf(z));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        c(obj, c55.O(Integer.valueOf(i)));
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        Boolean boolO = c55.O(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(boolO);
        }
        try {
            this.h.set(obj, boolO);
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
            this.h.set(obj, xf2Var.E1());
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
