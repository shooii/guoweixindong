package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class el3 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ev1 c;

    public el3(boolean z) {
        this.a = z;
    }

    public final void a(c70 c70Var) {
        c70Var.getClass();
        this.b.add(c70Var);
    }

    public final ev1 b() {
        return this.c;
    }

    public abstract void d();

    public void e(am amVar) {
        amVar.getClass();
    }

    public void f(am amVar) {
        amVar.getClass();
    }

    public final boolean g() {
        return this.a;
    }

    public final void h() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((c70) it.next()).cancel();
        }
    }

    public final void i(c70 c70Var) {
        c70Var.getClass();
        this.b.remove(c70Var);
    }

    public final void j(boolean z) {
        this.a = z;
        ev1 ev1Var = this.c;
        if (ev1Var != null) {
            ev1Var.invoke();
        }
    }

    public final void k(ev1 ev1Var) {
        this.c = ev1Var;
    }

    public void c() {
    }
}
