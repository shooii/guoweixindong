package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lo1 extends io1 {
    public lo1(String str, Type type, int i, long j, String str2, String str3, Method method, Type type2, Class cls) {
        super(str, type, i, j, str2, str3, type2, cls, null, method);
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
            List list = (List) a(obj);
            long jT = this.d | ig2Var.T();
            if (list == null) {
                if ((jT & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                u(ig2Var);
                ig2Var.K0();
                return true;
            }
            if ((jT & ig2$b.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            String strZ0 = ig2Var.z0(this, list);
            if (strZ0 != null) {
                u(ig2Var);
                ig2Var.P1(strZ0);
                ig2Var.w0(list);
                return true;
            }
            if (this.y == String.class) {
                B(ig2Var, true, list);
            } else {
                z(ig2Var, list);
            }
            ig2Var.w0(list);
            return true;
        } catch (ae2 e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        List list = (List) a(obj);
        if (list == null) {
            ig2Var.G1();
        } else {
            C(ig2Var, list);
        }
    }
}
