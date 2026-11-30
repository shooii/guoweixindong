package defpackage;

import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xi1 extends ri1 {
    public xi1(String str, Class cls, int i, eg2 eg2Var, Method method) {
        super(str, cls, cls, i, 0L, null, null, null, eg2Var, method, null);
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            return;
        }
        try {
            AtomicLongArray atomicLongArray = (AtomicLongArray) this.g.invoke(obj, null);
            int i = 0;
            if (obj2 instanceof AtomicLongArray) {
                AtomicLongArray atomicLongArray2 = (AtomicLongArray) obj2;
                while (i < atomicLongArray2.length()) {
                    atomicLongArray.set(i, atomicLongArray2.get(i));
                    i++;
                }
                return;
            }
            List list = (List) obj2;
            while (i < list.size()) {
                atomicLongArray.set(i, c55.Y(list.get(i)));
                i++;
            }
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
        if (xf2Var.Z0()) {
            return null;
        }
        return xf2Var.y1(Long.class);
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (xf2Var.Q1()) {
            return;
        }
        try {
            AtomicLongArray atomicLongArray = (AtomicLongArray) this.g.invoke(obj, null);
            if (xf2Var.P0()) {
                int i = 0;
                while (!xf2Var.O0()) {
                    long jV1 = xf2Var.V1();
                    if (atomicLongArray != null && i < atomicLongArray.length()) {
                        atomicLongArray.set(i, jV1);
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            od2.a(xf2Var.s0("set " + this.b + " error"), e);
        }
    }
}
