package defpackage;

import java.lang.reflect.Method;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xn1 extends tn1 {
    public final ToIntFunction z;

    /* JADX WARN: Illegal instructions before constructor call */
    public xn1(String str, int i, long j, String str2, String str3, Method method, ToIntFunction toIntFunction) {
        Class cls = Integer.TYPE;
        super(str, i, j, str2, str3, cls, cls, null, method);
        this.z = toIntFunction;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Integer.valueOf(this.z.applyAsInt(obj));
    }

    @Override // defpackage.tn1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            y(ig2Var, this.z.applyAsInt(obj));
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.tn1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.m1(this.z.applyAsInt(obj));
    }
}
