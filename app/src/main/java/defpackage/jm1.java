package defpackage;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jm1 extends gm1 {
    public final Function y;

    public jm1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, BigDecimal.class, BigDecimal.class, null, method);
        this.y = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            BigDecimal bigDecimal = (BigDecimal) this.y.apply(obj);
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
        ig2Var.Z0((BigDecimal) this.y.apply(obj), this.d, this.g);
    }
}
