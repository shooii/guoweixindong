package defpackage;

import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nk1 extends ri1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public nk1(String str, int i, long j, String str2, Locale locale, Short sh, eg2 eg2Var, Method method, y53 y53Var) {
        Class cls = Short.TYPE;
        super(str, cls, cls, i, j, str2, locale, sh, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        short sD0 = c55.d0(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(sD0);
        }
        throw null;
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Short.valueOf((short) xf2Var.T1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        short sT1 = (short) xf2Var.T1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.e(sT1);
        }
        throw null;
    }
}
