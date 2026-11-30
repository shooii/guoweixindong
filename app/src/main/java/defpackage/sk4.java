package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class sk4 {
    public static final sk4$a f = new sk4$a(null);
    public final ViewGroup a;
    public final List b;
    public final List c;
    public boolean d;
    public boolean e;

    public sk4(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static void a(sk4 sk4Var, sk4$b sk4_b) {
        sk4Var.getClass();
        sk4_b.getClass();
        if (sk4Var.b.contains(sk4_b)) {
            sk4$c$b sk4_c_bF = sk4_b.f();
            View view = sk4_b.g().I;
            view.getClass();
            sk4_c_bF.applyState(view);
        }
    }

    public static void b(sk4 sk4Var, sk4$b sk4_b) {
        sk4Var.getClass();
        sk4_b.getClass();
        sk4Var.b.remove(sk4_b);
        sk4Var.c.remove(sk4_b);
    }

    public static final sk4 p(ViewGroup viewGroup, qt1 qt1Var) {
        return f.a(viewGroup, qt1Var);
    }

    public static final sk4 q(ViewGroup viewGroup, uk4 uk4Var) {
        return f.b(viewGroup, uk4Var);
    }

    public final void c(sk4$c$b sk4_c_b, sk4$c$a sk4_c_a, yt1 yt1Var) {
        synchronized (this.b) {
            d70 d70Var = new d70();
            ws1 ws1VarK = yt1Var.k();
            ws1VarK.getClass();
            sk4$c sk4_cJ = j(ws1VarK);
            if (sk4_cJ != null) {
                sk4_cJ.l(sk4_c_b, sk4_c_a);
                return;
            }
            sk4$b sk4_b = new sk4$b(sk4_c_b, sk4_c_a, yt1Var, d70Var);
            this.b.add(sk4_b);
            sk4_b.b(new qk4(this, sk4_b));
            sk4_b.b(new rk4(this, sk4_b));
            y55 y55Var = y55.a;
        }
    }

    public final void d(sk4$c$b sk4_c_b, yt1 yt1Var) {
        sk4_c_b.getClass();
        yt1Var.getClass();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + yt1Var.k());
        }
        c(sk4_c_b, sk4$c$a.ADDING, yt1Var);
    }

    public final void e(yt1 yt1Var) {
        yt1Var.getClass();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + yt1Var.k());
        }
        c(sk4$c$b.GONE, sk4$c$a.NONE, yt1Var);
    }

    public final void f(yt1 yt1Var) {
        yt1Var.getClass();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + yt1Var.k());
        }
        c(sk4$c$b.REMOVED, sk4$c$a.REMOVING, yt1Var);
    }

    public final void g(yt1 yt1Var) {
        yt1Var.getClass();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + yt1Var.k());
        }
        c(sk4$c$b.VISIBLE, sk4$c$a.NONE, yt1Var);
    }

    public abstract void h(List list, boolean z);

    public final void i() {
        if (this.e) {
            return;
        }
        if (!va5.N(this.a)) {
            l();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    List<sk4$c> listL0 = pf0.l0(this.c);
                    this.c.clear();
                    for (sk4$c sk4_c : listL0) {
                        if (qt1.G0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + sk4_c);
                        }
                        sk4_c.c();
                        if (!sk4_c.j()) {
                            this.c.add(sk4_c);
                        }
                    }
                    s();
                    List listL1 = pf0.l0(this.b);
                    this.b.clear();
                    this.c.addAll(listL1);
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = listL1.iterator();
                    while (it.hasNext()) {
                        ((sk4$c) it.next()).m();
                    }
                    h(listL1, this.d);
                    this.d = false;
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final sk4$c j(ws1 ws1Var) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            sk4$c sk4_c = (sk4$c) next;
            if (nc2.a(sk4_c.g(), ws1Var) && !sk4_c.i()) {
                return (sk4$c) next;
            }
        }
        next = null;
        return (sk4$c) next;
    }

    public final sk4$c k(ws1 ws1Var) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            sk4$c sk4_c = (sk4$c) next;
            if (nc2.a(sk4_c.g(), ws1Var) && !sk4_c.i()) {
                return (sk4$c) next;
            }
        }
        next = null;
        return (sk4$c) next;
    }

    public final void l() {
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zN = va5.N(this.a);
        synchronized (this.b) {
            try {
                s();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((sk4$c) it.next()).m();
                }
                for (sk4$c sk4_c : pf0.l0(this.c)) {
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zN ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + sk4_c);
                    }
                    sk4_c.c();
                }
                for (sk4$c sk4_c2 : pf0.l0(this.b)) {
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zN ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + sk4_c2);
                    }
                    sk4_c2.c();
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        if (this.e) {
            if (qt1.G0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.e = false;
            i();
        }
    }

    public final sk4$c$a n(yt1 yt1Var) {
        yt1Var.getClass();
        ws1 ws1VarK = yt1Var.k();
        ws1VarK.getClass();
        sk4$c sk4_cJ = j(ws1VarK);
        sk4$c$a sk4_c_aH = sk4_cJ != null ? sk4_cJ.h() : null;
        sk4$c sk4_cK = k(ws1VarK);
        sk4$c$a sk4_c_aH2 = sk4_cK != null ? sk4_cK.h() : null;
        int i = sk4_c_aH == null ? -1 : sk4$d.a[sk4_c_aH.ordinal()];
        return (i == -1 || i == 1) ? sk4_c_aH2 : sk4_c_aH;
    }

    public final ViewGroup o() {
        return this.a;
    }

    public final void r() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                s();
                List list = this.b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    sk4$c sk4_c = (sk4$c) objPrevious;
                    sk4$c$b$a sk4_c_b_a = sk4$c$b.Companion;
                    View view = sk4_c.g().I;
                    view.getClass();
                    sk4$c$b sk4_c_bA = sk4_c_b_a.a(view);
                    sk4$c$b sk4_c_bF = sk4_c.f();
                    sk4$c$b sk4_c_b = sk4$c$b.VISIBLE;
                    if (sk4_c_bF == sk4_c_b && sk4_c_bA != sk4_c_b) {
                        break;
                    }
                }
                sk4$c sk4_c2 = (sk4$c) objPrevious;
                ws1 ws1VarG = sk4_c2 != null ? sk4_c2.g() : null;
                this.e = ws1VarG != null ? ws1VarG.i0() : false;
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        for (sk4$c sk4_c : this.b) {
            if (sk4_c.h() == sk4$c$a.ADDING) {
                View viewX1 = sk4_c.g().x1();
                viewX1.getClass();
                sk4_c.l(sk4$c$b.Companion.b(viewX1.getVisibility()), sk4$c$a.NONE);
            }
        }
    }

    public final void t(boolean z) {
        this.d = z;
    }
}
