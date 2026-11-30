package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class km1 extends gm1 {
    public km1(String str, int i, long j, String str2, String str3, Method method) {
        super(str, i, j, str2, str3, BigDecimal.class, BigDecimal.class, null, method);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        try {
            return this.j.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            fm1.a("invoke getter method error, ", this.a, e);
            return null;
        }
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            BigDecimal bigDecimal = (BigDecimal) a(obj);
            if (bigDecimal == null && ((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.Z0(bigDecimal, this.d, this.g);
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.Z0((BigDecimal) a(obj), this.d, this.g);
    }
}
