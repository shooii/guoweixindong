package defpackage;

import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cn1 extends gm1 {
    public final Function y;

    public cn1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, Double.class, Double.class, null, method);
        this.y = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Double d = (Double) this.y.apply(obj);
            if (d == null) {
                long jU = ig2Var.U(this.d);
                if ((ig2$b.WriteNulls.mask & jU) == 0 || (jU & ig2$b.NotWriteDefaultValue.mask) != 0) {
                    return false;
                }
                u(ig2Var);
                ig2Var.H1();
                return true;
            }
            u(ig2Var);
            double dDoubleValue = d.doubleValue();
            DecimalFormat decimalFormat = this.g;
            if (decimalFormat != null) {
                ig2Var.b1(dDoubleValue, decimalFormat);
            } else {
                ig2Var.a1(dDoubleValue);
            }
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
        Double d = (Double) this.y.apply(obj);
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
