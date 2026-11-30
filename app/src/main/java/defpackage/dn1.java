package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dn1 extends gm1 {
    public dn1(String str, int i, long j, String str2, String str3, Type type, Class cls, Method method) {
        super(str, i, j, str2, str3, type, cls, null, method);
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
            Double d = (Double) a(obj);
            u(ig2Var);
            if (d == null) {
                ig2Var.H1();
                return true;
            }
            double dDoubleValue = d.doubleValue();
            DecimalFormat decimalFormat = this.g;
            if (decimalFormat != null) {
                ig2Var.b1(dDoubleValue, decimalFormat);
                return true;
            }
            ig2Var.a1(dDoubleValue);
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
        Double d = (Double) a(obj);
        if (d == null) {
            ig2Var.H1();
            return;
        }
        double dDoubleValue = d.doubleValue();
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.b1(dDoubleValue, decimalFormat);
        } else {
            ig2Var.a1(dDoubleValue);
        }
    }
}
