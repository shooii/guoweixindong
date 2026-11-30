package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class om4 implements gi3 {
    public final AtomicReference b;
    public final Object a = new Object();
    public int c = 0;
    public boolean d = false;
    public final Map e = new HashMap();
    public final CopyOnWriteArraySet f = new CopyOnWriteArraySet();

    public om4(Object obj, boolean z) {
        if (!z) {
            this.b = new AtomicReference(obj);
        } else {
            hw3.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.b = new AtomicReference(om4$a.b((Throwable) obj));
        }
    }

    @Override // defpackage.gi3
    public yl2 a() {
        Object obj = this.b.get();
        return obj instanceof om4$a ? vw1.n(((om4$a) obj).a()) : vw1.p(obj);
    }

    @Override // defpackage.gi3
    public void b(gi3$a gi3_a) {
        synchronized (this.a) {
            d(gi3_a);
        }
    }

    @Override // defpackage.gi3
    public void c(Executor executor, gi3$a gi3_a) {
        om4$b om4_b;
        synchronized (this.a) {
            d(gi3_a);
            om4_b = new om4$b(this.b, executor, gi3_a);
            this.e.put(gi3_a, om4_b);
            this.f.add(om4_b);
        }
        om4_b.b(0);
    }

    public final void d(gi3$a gi3_a) {
        om4$b om4_b = (om4$b) this.e.remove(gi3_a);
        if (om4_b != null) {
            om4_b.a();
            this.f.remove(om4_b);
        }
    }

    public void e(Object obj) {
        f(obj);
    }

    public final void f(Object obj) {
        Iterator it;
        int i;
        synchronized (this.a) {
            try {
                if (Objects.equals(this.b.getAndSet(obj), obj)) {
                    return;
                }
                int i2 = this.c + 1;
                this.c = i2;
                if (this.d) {
                    return;
                }
                this.d = true;
                Iterator it2 = this.f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((om4$b) it2.next()).b(i2);
                    } else {
                        synchronized (this.a) {
                            try {
                                if (this.c == i2) {
                                    this.d = false;
                                    return;
                                } else {
                                    it = this.f.iterator();
                                    i = this.c;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        it2 = it;
                        i2 = i;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
