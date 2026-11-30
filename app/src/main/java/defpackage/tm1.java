package defpackage;

import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tm1 extends xm1 {
    public final Function G;

    public tm1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, Calendar.class, Calendar.class, null, method);
        this.G = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.G.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Calendar calendar = (Calendar) this.G.apply(obj);
        if (calendar != null) {
            z(ig2Var, calendar.getTimeInMillis());
            return true;
        }
        if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
            return false;
        }
        u(ig2Var);
        ig2Var.G1();
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Calendar calendar = (Calendar) this.G.apply(obj);
        if (calendar == null) {
            ig2Var.G1();
        } else {
            n(ig2Var, false, calendar.getTimeInMillis());
        }
    }
}
