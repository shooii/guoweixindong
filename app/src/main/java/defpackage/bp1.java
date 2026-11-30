package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bp1 extends gm1 {
    public bp1(String str, int i, String str2, String str3, long j, Method method) {
        super(str, i, j, str2, str3, String.class, String.class, null, method);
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
            String strTrim = (String) a(obj);
            if (strTrim == null && ((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            if (this.t && strTrim != null) {
                strTrim = strTrim.trim();
            }
            w(ig2Var, strTrim);
            return true;
        } catch (ae2 e) {
            if ((ig2Var.U(this.d) | ig2$b.IgnoreNonFieldGetter.mask) != 0) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        String strTrim = (String) a(obj);
        if (this.t && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.s && ig2Var.d) {
            ig2Var.Y1(strTrim);
        } else if (this.u) {
            ig2Var.L1(strTrim);
        } else {
            ig2Var.S1(strTrim);
        }
    }
}
