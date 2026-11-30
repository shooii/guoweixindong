package androidx.lifecycle;

import defpackage.cb4$d;
import defpackage.h33;
import defpackage.ik5;
import defpackage.th1;
import defpackage.tk2;
import defpackage.uk2;
import defpackage.vk2;
import defpackage.wk2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j extends g {
    public static final j$a k = new j$a(null);
    public final boolean b;
    public th1 c;
    public g$b d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public ArrayList i;
    public final h33 j;

    public j(uk2 uk2Var, boolean z) {
        this.b = z;
        this.c = new th1();
        g$b g_b = g$b.INITIALIZED;
        this.d = g_b;
        this.i = new ArrayList();
        this.e = new WeakReference(uk2Var);
        this.j = mm4.a(g_b);
    }

    @Override // androidx.lifecycle.g
    public void a(tk2 tk2Var) {
        uk2 uk2Var;
        tk2Var.getClass();
        f("addObserver");
        g$b g_b = this.d;
        g$b g_b2 = g$b.DESTROYED;
        if (g_b != g_b2) {
            g_b2 = g$b.INITIALIZED;
        }
        j$b j_b = new j$b(tk2Var, g_b2);
        if (((j$b) this.c.h(tk2Var, j_b)) == null && (uk2Var = (uk2) this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            g$b g_bE = e(tk2Var);
            this.f++;
            while (j_b.b().compareTo(g_bE) < 0 && this.c.contains(tk2Var)) {
                l(j_b.b());
                g$a g_aC = g$a.Companion.c(j_b.b());
                if (g_aC == null) {
                    ik5.a("no event up from ", j_b.b());
                    return;
                } else {
                    j_b.a(uk2Var, g_aC);
                    k();
                    g_bE = e(tk2Var);
                }
            }
            if (!z) {
                n();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.g
    public g$b b() {
        return this.d;
    }

    @Override // androidx.lifecycle.g
    public void c(tk2 tk2Var) {
        tk2Var.getClass();
        f("removeObserver");
        this.c.i(tk2Var);
    }

    public final void d(uk2 uk2Var) {
        Iterator itDescendingIterator = this.c.descendingIterator();
        itDescendingIterator.getClass();
        while (itDescendingIterator.hasNext() && !this.h) {
            Map$Entry map$Entry = (Map$Entry) itDescendingIterator.next();
            map$Entry.getClass();
            tk2 tk2Var = (tk2) map$Entry.getKey();
            j$b j_b = (j$b) map$Entry.getValue();
            while (j_b.b().compareTo(this.d) > 0 && !this.h && this.c.contains(tk2Var)) {
                g$a g_aA = g$a.Companion.a(j_b.b());
                if (g_aA == null) {
                    ik5.a("no event down from ", j_b.b());
                    return;
                } else {
                    l(g_aA.getTargetState());
                    j_b.a(uk2Var, g_aA);
                    k();
                }
            }
        }
    }

    public final g$b e(tk2 tk2Var) {
        j$b j_b;
        Map$Entry map$EntryJ = this.c.j(tk2Var);
        g$b g_b = null;
        g$b g_bB = (map$EntryJ == null || (j_b = (j$b) map$EntryJ.getValue()) == null) ? null : j_b.b();
        if (!this.i.isEmpty()) {
            ArrayList arrayList = this.i;
            g_b = (g$b) arrayList.get(arrayList.size() - 1);
        }
        j$a j_a = k;
        return j_a.a(j_a.a(this.d, g_bB), g_b);
    }

    public final void f(String str) {
        if (!this.b || wk2.a()) {
            return;
        }
        vk2.a("Method ", str, " must be called on the main thread");
    }

    public final void g(uk2 uk2Var) {
        cb4$d cb4_dD = this.c.d();
        cb4_dD.getClass();
        while (cb4_dD.hasNext() && !this.h) {
            Map$Entry map$Entry = (Map$Entry) cb4_dD.next();
            tk2 tk2Var = (tk2) map$Entry.getKey();
            j$b j_b = (j$b) map$Entry.getValue();
            while (j_b.b().compareTo(this.d) < 0 && !this.h && this.c.contains(tk2Var)) {
                l(j_b.b());
                g$a g_aC = g$a.Companion.c(j_b.b());
                if (g_aC == null) {
                    ik5.a("no event up from ", j_b.b());
                    return;
                } else {
                    j_b.a(uk2Var, g_aC);
                    k();
                }
            }
        }
    }

    public void h(g$a g_a) {
        g_a.getClass();
        f("handleLifecycleEvent");
        j(g_a.getTargetState());
    }

    public final boolean i() {
        if (this.c.size() == 0) {
            return true;
        }
        Map$Entry map$EntryA = this.c.a();
        map$EntryA.getClass();
        g$b g_bB = ((j$b) map$EntryA.getValue()).b();
        Map$Entry map$EntryF = this.c.f();
        map$EntryF.getClass();
        g$b g_bB2 = ((j$b) map$EntryF.getValue()).b();
        return g_bB == g_bB2 && this.d == g_bB2;
    }

    public final void j(g$b g_b) {
        if (this.d == g_b) {
            return;
        }
        k.a((uk2) this.e.get(), this.d, g_b);
        this.d = g_b;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        n();
        this.g = false;
        if (this.d == g$b.DESTROYED) {
            this.c = new th1();
        }
    }

    public final void k() {
        ArrayList arrayList = this.i;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void l(g$b g_b) {
        this.i.add(g_b);
    }

    public void m(g$b g_b) {
        g_b.getClass();
        f("setCurrentState");
        j(g_b);
    }

    public final void n() {
        uk2 uk2Var = (uk2) this.e.get();
        if (uk2Var == null) {
            uk5.a("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (!i()) {
            this.h = false;
            g$b g_b = this.d;
            Map$Entry map$EntryA = this.c.a();
            map$EntryA.getClass();
            if (g_b.compareTo(((j$b) map$EntryA.getValue()).b()) < 0) {
                d(uk2Var);
            }
            Map$Entry map$EntryF = this.c.f();
            if (!this.h && map$EntryF != null && this.d.compareTo(((j$b) map$EntryF.getValue()).b()) > 0) {
                g(uk2Var);
            }
        }
        this.h = false;
        this.j.setValue(b());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(uk2 uk2Var) {
        this(uk2Var, true);
        uk2Var.getClass();
    }
}
