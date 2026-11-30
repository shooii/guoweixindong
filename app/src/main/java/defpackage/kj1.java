package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kj1 extends tl1 {
    public kj1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Boolean bool, eg2 eg2Var, Method method) {
        super(str, type, cls, i, j, str2, locale, bool, eg2Var, method, null, null);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        try {
            this.g.invoke(obj, c55.O(obj2));
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Boolean boolE1 = xf2Var.E1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(boolE1);
        }
        try {
            this.g.invoke(obj, boolE1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
