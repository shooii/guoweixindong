package defpackage;

import android.net.Uri;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wy3 extends bo implements vy3$d {
    public final pn0$a h;
    public final qy3$a i;
    public final f41 j;
    public final nm2 k;
    public final int l;
    public final boolean m;
    public final int n;
    public final zr1 o;
    public final mr4 p;
    public boolean q;
    public long r;
    public boolean s;
    public boolean t;
    public boolean u;
    public s25 v;
    public eu2 w;

    public wy3(eu2 eu2Var, pn0$a pn0_a, qy3$a qy3_a, f41 f41Var, nm2 nm2Var, int i, boolean z, int i2, zr1 zr1Var, mr4 mr4Var) {
        this.w = eu2Var;
        this.h = pn0_a;
        this.i = qy3_a;
        this.j = f41Var;
        this.k = nm2Var;
        this.l = i;
        this.m = z;
        this.o = zr1Var;
        this.n = i2;
        this.q = true;
        this.r = -9223372036854775807L;
        this.p = mr4Var;
    }

    @Override // defpackage.bo
    public void A() {
        this.j.release();
    }

    public final eu2$h B() {
        return (eu2$h) fw3.n(d().b);
    }

    public final void C() {
        iz4 qi4Var = new qi4(this.r, this.s, false, this.t, null, d());
        if (this.q) {
            qi4Var = new wy3$a(this, qi4Var);
        }
        z(qi4Var);
    }

    @Override // defpackage.cv2
    public synchronized eu2 d() {
        return this.w;
    }

    @Override // defpackage.cv2
    public synchronized void f(eu2 eu2Var) {
        this.w = eu2Var;
    }

    @Override // defpackage.cv2
    public vu2 h(cv2$b cv2_b, c9 c9Var, long j) {
        pn0 pn0VarA = this.h.a();
        s25 s25Var = this.v;
        if (s25Var != null) {
            pn0VarA.i(s25Var);
        }
        eu2$h eu2_hB = B();
        Uri uri = eu2_hB.a;
        qy3 qy3VarA = this.i.a(w());
        f41 f41Var = this.j;
        e41$a e41_aR = r(cv2_b);
        nm2 nm2Var = this.k;
        jv2$a jv2_aT = t(cv2_b);
        String str = eu2_hB.e;
        int i = this.l;
        boolean z = this.m;
        int i2 = this.n;
        zr1 zr1Var = this.o;
        long jO0 = f85.O0(eu2_hB.i);
        mr4 mr4Var = this.p;
        return new vy3(uri, pn0VarA, qy3VarA, f41Var, e41_aR, nm2Var, jv2_aT, this, c9Var, str, i, z, i2, zr1Var, jO0, mr4Var != null ? (d54) mr4Var.get() : null);
    }

    @Override // defpackage.vy3$d
    public void o(long j, xd4 xd4Var, boolean z) {
        if (this.u && xd4Var.b()) {
            return;
        }
        this.u = !xd4Var.b();
        if (j == -9223372036854775807L) {
            j = this.r;
        }
        boolean zE = xd4Var.e();
        if (!this.q && this.r == j && this.s == zE && this.t == z) {
            return;
        }
        this.r = j;
        this.s = zE;
        this.t = z;
        this.q = false;
        C();
    }

    @Override // defpackage.cv2
    public void p(vu2 vu2Var) {
        ((vy3) vu2Var).f0();
    }

    @Override // defpackage.bo
    public void y(s25 s25Var) {
        this.v = s25Var;
        this.j.b((Looper) fw3.n(Looper.myLooper()), w());
        this.j.prepare();
        C();
    }

    @Override // defpackage.cv2
    public void l() {
    }

    public /* synthetic */ wy3(eu2 eu2Var, pn0$a pn0_a, qy3$a qy3_a, f41 f41Var, nm2 nm2Var, int i, boolean z, int i2, zr1 zr1Var, mr4 mr4Var, wy3$a wy3_a) {
        this(eu2Var, pn0_a, qy3_a, f41Var, nm2Var, i, z, i2, zr1Var, mr4Var);
    }
}
