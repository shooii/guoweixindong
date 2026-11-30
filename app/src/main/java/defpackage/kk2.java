package defpackage;

import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kk2 implements tk2, r20 {
    public final uk2 b;
    public final q60 c;
    public final Object a = new Object();
    public volatile boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public lf4 g = null;

    public kk2(uk2 uk2Var, q60 q60Var) {
        this.b = uk2Var;
        this.c = q60Var;
        if (uk2Var.getLifecycle().b().isAtLeast(g$b.STARTED)) {
            q60Var.v();
        } else {
            q60Var.G();
        }
        uk2Var.getLifecycle().a(this);
    }

    public static /* synthetic */ void n(t64 t64Var, lf4 lf4Var) {
        HashSet hashSet = new HashSet();
        if (t64Var != null) {
            hashSet.addAll(t64Var.a());
        }
        lf4Var.c().accept(hashSet);
    }

    public z30 a() {
        return this.c.a();
    }

    public v40 b() {
        return this.c.b();
    }

    @m(g$a.ON_DESTROY)
    public void onDestroy(uk2 uk2Var) {
        synchronized (this.a) {
            q60 q60Var = this.c;
            q60Var.e0(q60Var.N());
        }
    }

    @m(g$a.ON_PAUSE)
    public void onPause(uk2 uk2Var) {
        this.c.i(false);
    }

    @m(g$a.ON_RESUME)
    public void onResume(uk2 uk2Var) {
        this.c.i(true);
    }

    @m(g$a.ON_START)
    public void onStart(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                if (!this.e && !this.f) {
                    this.c.v();
                    this.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m(g$a.ON_STOP)
    public void onStop(uk2 uk2Var) {
        synchronized (this.a) {
            try {
                if (!this.e && !this.f) {
                    this.c.G();
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(lf4 lf4Var) {
        synchronized (this.a) {
            try {
                if (this.g == null) {
                    this.g = lf4Var;
                } else {
                    boolean zL = lf4Var.l();
                    lf4 lf4Var2 = this.g;
                    if (zL) {
                        if (!lf4Var2.l()) {
                            throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                        }
                        ArrayList arrayList = new ArrayList(this.g.j());
                        arrayList.addAll(lf4Var.j());
                        this.g = new xj2(arrayList, lf4Var.k(), lf4Var.b());
                    } else {
                        if (lf4Var2.l()) {
                            throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                        }
                        this.g = lf4Var;
                        q60 q60Var = this.c;
                        q60Var.e0(q60Var.N());
                    }
                }
                this.c.l0(lf4Var.k());
                this.c.h0(lf4Var.b());
                this.c.k0(lf4Var.h());
                this.c.j0(lf4Var.e());
                t64 t64VarB = t64.b(lf4Var, (w40) b());
                lf4Var.d().execute(new jk2(t64VarB, lf4Var));
                this.c.n(lf4Var.j(), t64VarB);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public q60 s() {
        return this.c;
    }

    public uk2 t() {
        uk2 uk2Var;
        synchronized (this.a) {
            uk2Var = this.b;
        }
        return uk2Var;
    }

    public List u() {
        List listUnmodifiableList;
        synchronized (this.a) {
            listUnmodifiableList = Collections.unmodifiableList(this.c.N());
        }
        return listUnmodifiableList;
    }

    public boolean v(c75 c75Var) {
        boolean zContains;
        synchronized (this.a) {
            zContains = this.c.N().contains(c75Var);
        }
        return zContains;
    }

    public boolean w() {
        boolean zL;
        synchronized (this.a) {
            lf4 lf4Var = this.g;
            zL = lf4Var == null ? false : lf4Var.l();
        }
        return zL;
    }

    public void x() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    return;
                }
                onStop(this.b);
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void y() {
        synchronized (this.a) {
            q60 q60Var = this.c;
            q60Var.e0(q60Var.N());
            this.g = null;
        }
    }

    public void z() {
        synchronized (this.a) {
            try {
                if (this.e) {
                    this.e = false;
                    if (this.b.getLifecycle().b().isAtLeast(g$b.STARTED)) {
                        onStart(this.b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
