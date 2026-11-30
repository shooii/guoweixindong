package defpackage;

import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.function.ToDoubleFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fn1 extends gm1 {
    public final ToDoubleFunction y;

    /* JADX WARN: Illegal instructions before constructor call */
    public fn1(String str, int i, long j, String str2, String str3, Method method, ToDoubleFunction toDoubleFunction) {
        Class cls = Double.TYPE;
        super(str, i, j, str2, str3, cls, cls, null, method);
        this.y = toDoubleFunction;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Double.valueOf(this.y.applyAsDouble(obj));
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            double dApplyAsDouble = this.y.applyAsDouble(obj);
            u(ig2Var);
            DecimalFormat decimalFormat = this.g;
            if (decimalFormat != null) {
                ig2Var.b1(dApplyAsDouble, decimalFormat);
                return true;
            }
            ig2Var.a1(dApplyAsDouble);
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
        double dApplyAsDouble = this.y.applyAsDouble(obj);
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.b1(dApplyAsDouble, decimalFormat);
        } else {
            ig2Var.a1(dApplyAsDouble);
        }
    }
}
