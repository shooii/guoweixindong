package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bo implements cv2 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jv2$a c = new jv2$a();
    public final e41$a d = new e41$a();
    public Looper e;
    public iz4 f;
    public dv3 g;

    public abstract void A();

    @Override // defpackage.cv2
    public final void a(Handler handler, jv2 jv2Var) {
        fw3.n(handler);
        fw3.n(jv2Var);
        this.c.g(handler, jv2Var);
    }

    @Override // defpackage.cv2
    public final void b(jv2 jv2Var) {
        this.c.s(jv2Var);
    }

    @Override // defpackage.cv2
    public final void c(e41 e41Var) {
        this.d.n(e41Var);
    }

    @Override // defpackage.cv2
    public final void e(cv2$c cv2_c) {
        this.a.remove(cv2_c);
        if (!this.a.isEmpty()) {
            k(cv2_c);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        A();
    }

    @Override // defpackage.cv2
    public final void g(cv2$c cv2_c) {
        fw3.n(this.e);
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(cv2_c);
        if (zIsEmpty) {
            v();
        }
    }

    @Override // defpackage.cv2
    public final void i(Handler handler, e41 e41Var) {
        fw3.n(handler);
        fw3.n(e41Var);
        this.d.g(handler, e41Var);
    }

    @Override // defpackage.cv2
    public final void j(cv2$c cv2_c, s25 s25Var, dv3 dv3Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        fw3.d(looper == null || looper == looperMyLooper);
        this.g = dv3Var;
        iz4 iz4Var = this.f;
        this.a.add(cv2_c);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(cv2_c);
            y(s25Var);
        } else if (iz4Var != null) {
            g(cv2_c);
            cv2_c.a(this, iz4Var);
        }
    }

    @Override // defpackage.cv2
    public final void k(cv2$c cv2_c) {
        boolean zIsEmpty = this.b.isEmpty();
        this.b.remove(cv2_c);
        if (zIsEmpty || !this.b.isEmpty()) {
            return;
        }
        u();
    }

    public final e41$a q(int i, cv2$b cv2_b) {
        return this.d.o(i, cv2_b);
    }

    public final e41$a r(cv2$b cv2_b) {
        return this.d.o(0, cv2_b);
    }

    public final jv2$a s(int i, cv2$b cv2_b) {
        return this.c.t(i, cv2_b);
    }

    public final jv2$a t(cv2$b cv2_b) {
        return this.c.t(0, cv2_b);
    }

    public final dv3 w() {
        return (dv3) fw3.n(this.g);
    }

    public final boolean x() {
        return !this.b.isEmpty();
    }

    public abstract void y(s25 s25Var);

    public final void z(iz4 iz4Var) {
        this.f = iz4Var;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cv2$c) obj).a(this, iz4Var);
        }
    }

    public void u() {
    }

    public void v() {
    }
}
