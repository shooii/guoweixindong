package defpackage;

import java.lang.reflect.Field;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cj1 extends ul1 {
    public cj1(String str, Class cls, int i, long j, String str2, BigDecimal bigDecimal, eg2 eg2Var, Field field) {
        super(str, cls, cls, i, j, str2, bigDecimal, eg2Var, field);
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(i);
        }
        try {
            this.h.set(obj, BigDecimal.valueOf(i));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        try {
            this.h.set(obj, BigDecimal.valueOf(j));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ul1, defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        BigDecimal bigDecimalL = c55.L(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bigDecimalL);
        }
        try {
            this.h.set(obj, bigDecimalL);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        BigDecimal bigDecimalB1 = xf2Var.B1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bigDecimalB1);
        }
        try {
            this.h.set(obj, bigDecimalB1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
