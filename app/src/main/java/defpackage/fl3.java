package defpackage;

import android.os.Build$VERSION;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.g;
import androidx.lifecycle.g$b;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl3 {
    public final Runnable a;
    public final yj0 b;
    public final jd c;
    public el3 d;
    public OnBackInvokedCallback e;
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    public fl3(Runnable runnable, yj0 yj0Var) {
        this.a = runnable;
        this.b = yj0Var;
        this.c = new jd();
        int i = Build$VERSION.SDK_INT;
        if (i >= 33) {
            this.e = i >= 34 ? fl3$g.a.a(new fl3$a(this), new fl3$b(this), new fl3$c(this), new fl3$d(this)) : fl3$f.a.b(new fl3$e(this));
        }
    }

    public static final /* synthetic */ el3 a(fl3 fl3Var) {
        return fl3Var.d;
    }

    public static final /* synthetic */ jd b(fl3 fl3Var) {
        return fl3Var.c;
    }

    public static final /* synthetic */ void c(fl3 fl3Var) {
        fl3Var.j();
    }

    public static final /* synthetic */ void d(fl3 fl3Var, am amVar) {
        fl3Var.l(amVar);
    }

    public static final /* synthetic */ void e(fl3 fl3Var, am amVar) {
        fl3Var.m(amVar);
    }

    public static final /* synthetic */ void f(fl3 fl3Var, el3 el3Var) {
        fl3Var.d = el3Var;
    }

    public static final /* synthetic */ void g(fl3 fl3Var) {
        fl3Var.p();
    }

    public final void h(uk2 uk2Var, el3 el3Var) {
        uk2Var.getClass();
        el3Var.getClass();
        g lifecycle = uk2Var.getLifecycle();
        if (lifecycle.b() == g$b.DESTROYED) {
            return;
        }
        el3Var.a(new fl3$h(this, lifecycle, el3Var));
        p();
        el3Var.k(new fl3$j(this));
    }

    public final c70 i(el3 el3Var) {
        el3Var.getClass();
        this.c.add(el3Var);
        fl3$i fl3_i = new fl3$i(this, el3Var);
        el3Var.a(fl3_i);
        p();
        el3Var.k(new fl3$k(this));
        return fl3_i;
    }

    public final void j() {
        Object objPrevious;
        el3 el3Var = this.d;
        if (el3Var == null) {
            jd jdVar = this.c;
            ListIterator listIterator = jdVar.listIterator(jdVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((el3) objPrevious).g());
            el3Var = (el3) objPrevious;
        }
        this.d = null;
        if (el3Var != null) {
            el3Var.c();
        }
    }

    public final void k() {
        Object objPrevious;
        el3 el3Var = this.d;
        if (el3Var == null) {
            jd jdVar = this.c;
            ListIterator listIterator = jdVar.listIterator(jdVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((el3) objPrevious).g());
            el3Var = (el3) objPrevious;
        }
        this.d = null;
        if (el3Var != null) {
            el3Var.d();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void l(am amVar) {
        Object objPrevious;
        el3 el3Var = this.d;
        if (el3Var == null) {
            jd jdVar = this.c;
            ListIterator listIterator = jdVar.listIterator(jdVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((el3) objPrevious).g());
            el3Var = (el3) objPrevious;
        }
        if (el3Var != null) {
            el3Var.e(amVar);
        }
    }

    public final void m(am amVar) {
        Object objPrevious;
        jd jdVar = this.c;
        ListIterator listIterator = jdVar.listIterator(jdVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((el3) objPrevious).g());
        el3 el3Var = (el3) objPrevious;
        if (this.d != null) {
            j();
        }
        this.d = el3Var;
        if (el3Var != null) {
            el3Var.f(amVar);
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        onBackInvokedDispatcher.getClass();
        this.f = onBackInvokedDispatcher;
        o(this.h);
    }

    public final void o(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.g) {
            fl3$f.a.c(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.g = true;
        } else {
            if (z || !this.g) {
                return;
            }
            fl3$f.a.d(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g = false;
        }
    }

    public final void p() {
        boolean z = this.h;
        jd jdVar = this.c;
        boolean z2 = false;
        if (jdVar == null || !jdVar.isEmpty()) {
            Iterator it = jdVar.iterator();
            while (it.hasNext()) {
                if (((el3) it.next()).g()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            yj0 yj0Var = this.b;
            if (yj0Var != null) {
                yj0Var.accept(Boolean.valueOf(z2));
            }
            if (Build$VERSION.SDK_INT >= 33) {
                o(z2);
            }
        }
    }

    public fl3(Runnable runnable) {
        this(runnable, null);
    }
}
