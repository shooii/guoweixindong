package defpackage;

import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class po1 extends xm1 {
    public final ToLongFunction G;

    /* JADX WARN: Illegal instructions before constructor call */
    public po1(String str, int i, long j, String str2, String str3, Method method, ToLongFunction toLongFunction) {
        Class cls = Long.TYPE;
        super(str, i, j, str2, str3, cls, cls, null, method);
        this.G = toLongFunction;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Long.valueOf(this.G.applyAsLong(obj));
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        z(ig2Var, this.G.applyAsLong(obj));
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        n(ig2Var, false, this.G.applyAsLong(obj));
    }
}
