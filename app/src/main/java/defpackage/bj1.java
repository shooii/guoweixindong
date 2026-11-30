package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bj1 extends zi1 {
    public bj1(String str, Type type, Class cls, int i, eg2 eg2Var, Method method) {
        super(str, type, cls, i, 0L, null, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            return;
        }
        try {
            ((AtomicReference) this.g.invoke(obj, null)).set(obj2);
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }
}
