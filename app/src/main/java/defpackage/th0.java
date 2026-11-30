package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class th0 extends bo {
    public final HashMap h = new HashMap();
    public Handler i;
    public s25 j;

    public static /* synthetic */ void B(th0 th0Var, Object obj, cv2 cv2Var, iz4 iz4Var) {
        th0Var.F(obj, cv2Var, iz4Var);
    }

    @Override // defpackage.bo
    public void A() {
        for (th0$b th0_b : this.h.values()) {
            th0_b.a.e(th0_b.b);
            th0_b.a.b(th0_b.c);
            th0_b.a.c(th0_b.c);
        }
        this.h.clear();
    }

    public abstract cv2$b C(Object obj, cv2$b cv2_b);

    public abstract long D(Object obj, long j, cv2$b cv2_b);

    public abstract int E(Object obj, int i);

    public abstract void F(Object obj, cv2 cv2Var, iz4 iz4Var);

    public final void G(Object obj, cv2 cv2Var) {
        fw3.d(!this.h.containsKey(obj));
        cv2$c sh0Var = new sh0(this, obj);
        th0$a th0_a = new th0$a(this, obj);
        this.h.put(obj, new th0$b(cv2Var, sh0Var, th0_a));
        cv2Var.a((Handler) fw3.n(this.i), th0_a);
        cv2Var.i((Handler) fw3.n(this.i), th0_a);
        cv2Var.j(sh0Var, this.j, w());
        if (x()) {
            return;
        }
        cv2Var.k(sh0Var);
    }

    @Override // defpackage.cv2
    public void l() {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((th0$b) it.next()).a.l();
        }
    }

    @Override // defpackage.bo
    public void u() {
        for (th0$b th0_b : this.h.values()) {
            th0_b.a.k(th0_b.b);
        }
    }

    @Override // defpackage.bo
    public void v() {
        for (th0$b th0_b : this.h.values()) {
            th0_b.a.g(th0_b.b);
        }
    }

    @Override // defpackage.bo
    public void y(s25 s25Var) {
        this.j = s25Var;
        this.i = f85.z();
    }
}
