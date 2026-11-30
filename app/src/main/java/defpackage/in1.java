package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class in1 extends gn1 {
    public in1(String str, int i, long j, String str2, String str3, Class cls, Method method) {
        super(str, i, j, str2, str3, cls, cls, null, method);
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

    @Override // defpackage.gn1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Enum r7 = (Enum) a(obj);
        if (r7 != null) {
            C(ig2Var, r7);
            return true;
        }
        if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
            return false;
        }
        u(ig2Var);
        ig2Var.G1();
        return true;
    }
}
