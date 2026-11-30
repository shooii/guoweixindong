package defpackage;

import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mm1 extends gm1 {
    public final Function y;

    public mm1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, BigInteger.class, BigInteger.class, null, method);
        this.y = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        BigInteger bigInteger = (BigInteger) this.y.apply(obj);
        if (bigInteger == null && ((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
            return false;
        }
        u(ig2Var);
        ig2Var.M0(bigInteger, this.d);
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.M0((BigInteger) a(obj), this.d);
    }
}
