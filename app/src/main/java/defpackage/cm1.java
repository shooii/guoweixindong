package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cm1 extends tl1 {
    public final boolean y;

    public cm1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, String str3, eg2 eg2Var, Method method) {
        super(str, type, cls, i, j, str2, locale, str3, eg2Var, method, null, null);
        this.y = "trim".equals(str2) || (j & xf2$d.TrimString.mask) != 0;
    }

    @Override // defpackage.ri1
    public boolean B(Class cls) {
        return true;
    }

    public String C(xf2 xf2Var) {
        String strE2 = xf2Var.E2();
        return (!this.y || strE2 == null) ? strE2 : strE2.trim();
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        String string = ((obj2 instanceof String) || obj2 == null) ? (String) obj2 : obj2.toString();
        if (this.y && string != null) {
            string = string.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(string);
        }
        try {
            this.g.invoke(obj, string);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public /* bridge */ /* synthetic */ Object y(xf2 xf2Var) {
        return C(xf2Var);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        String strE2 = xf2Var.E2();
        if (this.y && strE2 != null) {
            strE2 = strE2.trim();
        }
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(strE2);
        }
        try {
            this.g.invoke(obj, strE2);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
