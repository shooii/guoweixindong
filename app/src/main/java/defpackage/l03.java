package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l03 {
    public final AtomicReference a = new AtomicReference();
    public final nd b = new nd();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        t23 t23Var = (t23) this.a.getAndSet(null);
        if (t23Var == null) {
            t23Var = new t23(cls, cls2, cls3);
        } else {
            t23Var.a(cls, cls2, cls3);
        }
        synchronized (this.b) {
            list = (List) this.b.get(t23Var);
        }
        this.a.set(t23Var);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.b) {
            this.b.put(new t23(cls, cls2, cls3), list);
        }
    }
}
