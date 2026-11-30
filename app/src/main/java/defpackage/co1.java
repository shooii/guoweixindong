package defpackage;

import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class co1 extends yn1 {
    public final ToLongFunction z;

    public co1(String str, int i, long j, String str2, String str3, Method method, ToLongFunction toLongFunction) {
        super(str, i, j, str2, str3, Long.TYPE, null, method);
        this.z = toLongFunction;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Long.valueOf(this.z.applyAsLong(obj));
    }

    @Override // defpackage.yn1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            y(ig2Var, this.z.applyAsLong(obj));
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.yn1, defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        ig2Var.q1(this.z.applyAsLong(obj));
    }
}
