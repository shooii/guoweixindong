package defpackage;

import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ap1 extends gm1 {
    public final boolean A;
    public final boolean B;
    public final Function y;
    public final boolean z;

    public ap1(String str, int i, long j, String str2, String str3, Method method, Function function) {
        super(str, i, j, str2, str3, String.class, String.class, null, method);
        this.y = function;
        this.z = "symbol".equals(str2);
        this.A = "trim".equals(str2);
        this.B = (1125899906842624L & j) != 0;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.y.apply(obj);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            String strTrim = (String) this.y.apply(obj);
            if (strTrim == null && ((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            u(ig2Var);
            if (strTrim == null && (this.d & (ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) != 0) {
                ig2Var.S1("");
                return true;
            }
            if (this.A && strTrim != null) {
                strTrim = strTrim.trim();
            }
            if (this.z && ig2Var.d) {
                ig2Var.Y1(strTrim);
            } else if (this.B) {
                ig2Var.L1(strTrim);
            } else {
                ig2Var.S1(strTrim);
            }
            return true;
        } catch (RuntimeException e) {
            if ((ig2Var.U(this.d) | ig2$b.IgnoreNonFieldGetter.mask) != 0) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        String strTrim = (String) this.y.apply(obj);
        if (this.A && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.z && ig2Var.d) {
            ig2Var.Y1(strTrim);
        } else if (this.B) {
            ig2Var.L1(strTrim);
        } else {
            ig2Var.S1(strTrim);
        }
    }
}
