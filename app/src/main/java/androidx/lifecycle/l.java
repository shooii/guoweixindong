package androidx.lifecycle;

import defpackage.aj3;
import defpackage.cb4;
import defpackage.cb4$d;
import defpackage.em2;
import defpackage.gd;
import defpackage.uk2;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l {
    public static final Object k = new Object();
    public final Object a;
    public cb4 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final Runnable j;

    public l() {
        this.a = new Object();
        this.b = new cb4();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new l$a(this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (gd.h().c()) {
            return;
        }
        em2.a("Cannot invoke ", str, " on a background thread");
    }

    public void b(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    j();
                } else if (z2) {
                    k();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public final void c(l$d l_d) {
        if (l_d.b) {
            if (!l_d.d()) {
                l_d.a(false);
                return;
            }
            int i = l_d.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            l_d.c = i2;
            l_d.a.onChanged(this.e);
        }
    }

    public void d(l$d l_d) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (l_d != null) {
                c(l_d);
                l_d = null;
            } else {
                cb4$d cb4_dD = this.b.d();
                while (cb4_dD.hasNext()) {
                    c((l$d) ((Map$Entry) cb4_dD.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object e() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public int f() {
        return this.g;
    }

    public boolean g() {
        return this.c > 0;
    }

    public void h(uk2 uk2Var, aj3 aj3Var) {
        a("observe");
        if (uk2Var.getLifecycle().b() == g$b.DESTROYED) {
            return;
        }
        l$c l_c = new l$c(this, uk2Var, aj3Var);
        l$d l_d = (l$d) this.b.h(aj3Var, l_c);
        if (l_d != null && !l_d.c(uk2Var)) {
            xm5.a("Cannot add the same observer with different lifecycles");
        } else {
            if (l_d != null) {
                return;
            }
            uk2Var.getLifecycle().a(l_c);
        }
    }

    public void i(aj3 aj3Var) {
        a("observeForever");
        l$b l_b = new l$b(this, aj3Var);
        l$d l_d = (l$d) this.b.h(aj3Var, l_b);
        if (l_d instanceof l$c) {
            xm5.a("Cannot add the same observer with different lifecycles");
        } else {
            if (l_d != null) {
                return;
            }
            l_b.a(true);
        }
    }

    public void l(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            gd.h().d(this.j);
        }
    }

    public void m(aj3 aj3Var) {
        a("removeObserver");
        l$d l_d = (l$d) this.b.i(aj3Var);
        if (l_d == null) {
            return;
        }
        l_d.b();
        l_d.a(false);
    }

    public void n(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        d(null);
    }

    public void j() {
    }

    public void k() {
    }

    public l(Object obj) {
        this.a = new Object();
        this.b = new cb4();
        this.c = 0;
        this.f = k;
        this.j = new l$a(this);
        this.e = obj;
        this.g = 0;
    }
}
