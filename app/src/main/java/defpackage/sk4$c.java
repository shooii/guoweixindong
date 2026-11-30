package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sk4$c {
    public sk4$c$b a;
    public sk4$c$a b;
    public final ws1 c;
    public final List d;
    public final Set e;
    public boolean f;
    public boolean g;

    public sk4$c(sk4$c$b sk4_c_b, sk4$c$a sk4_c_a, ws1 ws1Var, d70 d70Var) {
        sk4_c_b.getClass();
        sk4_c_a.getClass();
        ws1Var.getClass();
        d70Var.getClass();
        this.a = sk4_c_b;
        this.b = sk4_c_a;
        this.c = ws1Var;
        this.d = new ArrayList();
        this.e = new LinkedHashSet();
        d70Var.b(new tk4(this));
    }

    public static void a(sk4$c sk4_c) {
        sk4_c.getClass();
        sk4_c.c();
    }

    public final void b(Runnable runnable) {
        runnable.getClass();
        this.d.add(runnable);
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.e.isEmpty()) {
            d();
            return;
        }
        Iterator it = pf0.m0(this.e).iterator();
        while (it.hasNext()) {
            ((d70) it.next()).a();
        }
    }

    public void d() {
        if (this.g) {
            return;
        }
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
        }
        this.g = true;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e(d70 d70Var) {
        d70Var.getClass();
        if (this.e.remove(d70Var) && this.e.isEmpty()) {
            d();
        }
    }

    public final sk4$c$b f() {
        return this.a;
    }

    public final ws1 g() {
        return this.c;
    }

    public final sk4$c$a h() {
        return this.b;
    }

    public final boolean i() {
        return this.f;
    }

    public final boolean j() {
        return this.g;
    }

    public final void k(d70 d70Var) {
        d70Var.getClass();
        m();
        this.e.add(d70Var);
    }

    public final void l(sk4$c$b sk4_c_b, sk4$c$a sk4_c_a) {
        sk4_c_b.getClass();
        sk4_c_a.getClass();
        int i = sk4$c$c.a[sk4_c_a.ordinal()];
        if (i == 1) {
            if (this.a == sk4$c$b.REMOVED) {
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                }
                this.a = sk4$c$b.VISIBLE;
                this.b = sk4$c$a.ADDING;
                return;
            }
            return;
        }
        if (i == 2) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
            }
            this.a = sk4$c$b.REMOVED;
            this.b = sk4$c$a.REMOVING;
            return;
        }
        if (i == 3 && this.a != sk4$c$b.REMOVED) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> " + sk4_c_b + '.');
            }
            this.a = sk4_c_b;
        }
    }

    public abstract void m();

    public String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.a + " lifecycleImpact = " + this.b + " fragment = " + this.c + '}';
    }
}
