package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m0 implements gi3 {
    public List c;
    public final Object a = new Object();
    public final List b = new CopyOnWriteArrayList();
    public Throwable d = null;
    public boolean e = false;

    public m0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(u40.a((String) it.next()));
        }
        this.c = arrayList;
    }

    public static /* synthetic */ void d(Throwable th, m0$a m0_a, List list) {
        if (th != null) {
            m0_a.b.onError(th);
        } else {
            m0_a.b.a(list);
        }
    }

    @Override // defpackage.gi3
    public void b(gi3$a gi3_a) {
        m0$a m0_a;
        hw3.g(gi3_a);
        Iterator it = this.b.iterator();
        do {
            if (!it.hasNext()) {
                m0_a = null;
                break;
            }
            m0_a = (m0$a) it.next();
        } while (!m0_a.b.equals(gi3_a));
        if (m0_a != null) {
            this.b.remove(m0_a);
        }
        synchronized (this.a) {
            try {
                if (this.e && this.b.isEmpty()) {
                    this.e = false;
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gi3
    public void c(Executor executor, gi3$a gi3_a) {
        List listUnmodifiableList;
        Throwable th;
        hw3.g(executor);
        hw3.g(gi3_a);
        this.b.add(new m0$a(executor, gi3_a));
        synchronized (this.a) {
            try {
                if (!this.e && !this.b.isEmpty()) {
                    this.e = true;
                    f();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.c);
                th = this.d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        e(new m0$a(executor, gi3_a), listUnmodifiableList, th);
    }

    public final void e(m0$a m0_a, List list, Throwable th) {
        m0_a.a.execute(new l0(th, m0_a, list));
    }

    public abstract void f();

    public abstract void g();

    public void h(List list) {
        j(list, null);
    }

    public void i(Throwable th) {
        j(null, th);
    }

    public final void j(List list, Throwable th) {
        boolean z;
        List listUnmodifiableList;
        Throwable th2;
        synchronized (this.a) {
            z = true;
            try {
                if (th != null) {
                    if (this.d != null && this.c.isEmpty()) {
                        z = false;
                    }
                    this.d = th;
                    list = Collections.EMPTY_LIST;
                    this.c = list;
                } else {
                    hw3.g(list);
                    if (this.d == null && this.c.equals(list)) {
                        z = false;
                    }
                    this.d = null;
                    this.c = list;
                }
                listUnmodifiableList = Collections.unmodifiableList(list);
                th2 = this.d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z) {
            this.b.size();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                e((m0$a) it.next(), listUnmodifiableList, th2);
            }
        }
    }
}
