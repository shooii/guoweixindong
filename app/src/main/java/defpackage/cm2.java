package defpackage;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cm2 {
    public final jc0 a;
    public final Thread b;
    public final mz1 c;
    public final cm2$b d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public boolean j;

    public cm2(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, jc0 jc0Var, cm2$b cm2_b, boolean z) {
        this.a = jc0Var;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = cm2_b;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper == null || jc0Var == null || cm2_b == null) {
            this.c = null;
        } else {
            this.c = jc0Var.c(looper, new am2(this));
        }
        this.j = z;
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i, cm2$a cm2_a) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((cm2$c) it.next()).b(i, cm2_a);
        }
    }

    public static /* synthetic */ boolean b(cm2 cm2Var, Message message) {
        return cm2Var.f(message);
    }

    public void c(Object obj) {
        fw3.n(obj);
        synchronized (this.h) {
            try {
                if (this.i) {
                    return;
                }
                this.e.add(new cm2$c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public cm2 d(Looper looper, jc0 jc0Var, cm2$b cm2_b) {
        fw3.s(jc0Var != null || cm2_b == null);
        return new cm2(this.e, looper, looper.getThread(), jc0Var, cm2_b, this.j);
    }

    public void e() {
        m();
        if (this.g.isEmpty()) {
            return;
        }
        if (this.d != null && !((mz1) fw3.n(this.c)).c(1)) {
            mz1 mz1Var = this.c;
            mz1Var.i(mz1Var.b(1));
        }
        boolean zIsEmpty = this.f.isEmpty();
        this.f.addAll(this.g);
        this.g.clear();
        if (zIsEmpty) {
            while (!this.f.isEmpty()) {
                ((Runnable) this.f.peekFirst()).run();
                this.f.removeFirst();
            }
        }
    }

    public final boolean f(Message message) {
        cm2$b cm2_b = (cm2$b) fw3.n(this.d);
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((cm2$c) it.next()).c(cm2_b);
            if (((mz1) fw3.n(this.c)).c(1)) {
                break;
            }
        }
        return true;
    }

    public void g(int i, cm2$a cm2_a) {
        m();
        this.g.add(new bm2(new CopyOnWriteArraySet(this.e), i, cm2_a));
    }

    public void h() {
        m();
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            cm2$c.a((cm2$c) it.next(), this.d);
        }
        this.e.clear();
    }

    public void i(Object obj) {
        m();
        for (cm2$c cm2_c : this.e) {
            if (cm2_c.a.equals(obj)) {
                cm2$c.a(cm2_c, this.d);
                this.e.remove(cm2_c);
            }
        }
    }

    public void j(int i, cm2$a cm2_a) {
        g(i, cm2_a);
        e();
    }

    public void k(cm2$a cm2_a) {
        j(-1, cm2_a);
    }

    public void l(boolean z) {
        this.j = z;
    }

    public final void m() {
        if (this.j) {
            fw3.s(Thread.currentThread() == this.b);
        }
    }

    public cm2(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public cm2(Looper looper, jc0 jc0Var, cm2$b cm2_b) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), jc0Var, cm2_b, true);
    }

    public cm2(Looper looper) {
        this(looper.getThread());
    }
}
