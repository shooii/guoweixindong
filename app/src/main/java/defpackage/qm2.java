package defpackage;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qm2 {
    public static final pm2 c = new pm2(Object.class, Object.class, Object.class, Collections.singletonList(new qo0(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new c65(), null)), null);
    public final nd a = new nd();
    public final AtomicReference b = new AtomicReference();

    public pm2 a(Class cls, Class cls2, Class cls3) {
        pm2 pm2Var;
        t23 t23VarB = b(cls, cls2, cls3);
        synchronized (this.a) {
            pm2Var = (pm2) this.a.get(t23VarB);
        }
        this.b.set(t23VarB);
        return pm2Var;
    }

    public final t23 b(Class cls, Class cls2, Class cls3) {
        t23 t23Var = (t23) this.b.getAndSet(null);
        if (t23Var == null) {
            t23Var = new t23();
        }
        t23Var.a(cls, cls2, cls3);
        return t23Var;
    }

    public boolean c(pm2 pm2Var) {
        return c.equals(pm2Var);
    }

    public void d(Class cls, Class cls2, Class cls3, pm2 pm2Var) {
        synchronized (this.a) {
            nd ndVar = this.a;
            t23 t23Var = new t23(cls, cls2, cls3);
            if (pm2Var == null) {
                pm2Var = c;
            }
            ndVar.put(t23Var, pm2Var);
        }
    }
}
