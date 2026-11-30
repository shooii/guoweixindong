package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ej1 extends tl1 {
    public ej1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, BigDecimal bigDecimal, eg2 eg2Var, Method method) {
        super(str, type, cls, i, j, str2, locale, bigDecimal, eg2Var, method, null, null);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void a(Object obj, int i) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(i);
        }
        try {
            this.g.invoke(obj, BigDecimal.valueOf(i));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void b(Object obj, long j) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(j);
        }
        try {
            this.g.invoke(obj, BigDecimal.valueOf(j));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        BigDecimal bigDecimalL = c55.L(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(bigDecimalL);
        }
        try {
            this.g.invoke(obj, bigDecimalL);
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
            this.g.invoke(obj, bigDecimalB1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
