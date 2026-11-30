package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ui1 extends ri1 {
    public ui1(String str, Class cls, int i, eg2 eg2Var, Method method) {
        super(str, cls, cls, i, 0L, null, null, null, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = (AtomicBoolean) this.g.invoke(obj, null);
            if (obj2 instanceof AtomicBoolean) {
                obj2 = Boolean.valueOf(((AtomicBoolean) obj2).get());
            }
            atomicBoolean.set(((Boolean) obj2).booleanValue());
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return xf2Var.E1();
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        c(obj, xf2Var.E1());
    }
}
