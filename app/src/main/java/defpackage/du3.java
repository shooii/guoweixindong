package defpackage;

import android.content.Context;
import android.os.Build$VERSION;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import com.google.common.collect.p;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class du3 implements t95$b {
    public static final Executor C = new cu3();
    public int A;
    public int B;
    public final Context a;
    public final t95$a b;
    public final SparseArray c;
    public final boolean d;
    public final ga5 e;
    public final ga5$b f;
    public final jc0 g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final p95 j;
    public hz4 k;
    public zr1 l;
    public g95 m;
    public p n;
    public mz1 o;
    public l95 p;
    public boolean q;
    public boolean r;
    public long s;
    public int t;
    public Pair u;
    public int v;
    public int w;
    public long x;
    public long y;
    public boolean z;

    public du3(du3$b du3_b) {
        this.a = du3$b.a(du3_b);
        this.k = new hz4();
        this.b = (t95$a) fw3.n(du3$b.b(du3_b));
        this.c = new SparseArray();
        this.n = p.of();
        this.m = g95.a;
        this.d = du3$b.c(du3_b);
        jc0 jc0VarD = du3$b.d(du3_b);
        this.g = jc0VarD;
        this.i = du3$b.e(du3_b) != -9223372036854775807L ? -du3$b.e(du3_b) : -9223372036854775807L;
        p95 p95VarF = du3$b.f(du3_b);
        this.j = p95VarF;
        this.e = new rw0(du3$b.g(du3_b), p95VarF, jc0VarD);
        this.f = new du3$a(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new zr1$b().P();
        this.s = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.A = -1;
        this.w = 0;
    }

    public static /* synthetic */ void b(du3 du3Var) {
        du3Var.v--;
    }

    public static /* synthetic */ Executor c() {
        return C;
    }

    public static /* synthetic */ boolean d(du3 du3Var) {
        return du3Var.d;
    }

    public static /* synthetic */ boolean e(du3 du3Var, zr1 zr1Var, int i) {
        return du3Var.M(zr1Var, i);
    }

    public static /* synthetic */ long f(du3 du3Var) {
        return du3Var.x;
    }

    public static /* synthetic */ void g(du3 du3Var, boolean z) {
        du3Var.D(z);
    }

    public static /* synthetic */ boolean h(du3 du3Var, boolean z) {
        return du3Var.I(z);
    }

    public static /* synthetic */ long i(du3 du3Var) {
        return du3Var.y;
    }

    public static /* synthetic */ long j(du3 du3Var, long j) {
        du3Var.y = j;
        return j;
    }

    public static /* synthetic */ void k(du3 du3Var) {
        du3Var.V();
    }

    public static /* synthetic */ boolean l(du3 du3Var) {
        return du3Var.G();
    }

    public static /* synthetic */ boolean m(du3 du3Var, boolean z) {
        du3Var.z = z;
        return z;
    }

    public static /* synthetic */ hz4 n(du3 du3Var) {
        return du3Var.k;
    }

    public static /* synthetic */ hz4 o(du3 du3Var, hz4 hz4Var) {
        du3Var.k = hz4Var;
        return hz4Var;
    }

    public static /* synthetic */ void p(du3 du3Var) {
        du3Var.B();
    }

    public static /* synthetic */ void q(du3 du3Var, l95 l95Var) {
        du3Var.T(l95Var);
    }

    public static /* synthetic */ void r(du3 du3Var, float f) {
        du3Var.R(f);
    }

    public static /* synthetic */ void s(du3 du3Var, int i) {
        du3Var.P(i);
    }

    public static /* synthetic */ p95 t(du3 du3Var) {
        return du3Var.j;
    }

    public static /* synthetic */ long u(du3 du3Var) {
        return du3Var.i;
    }

    public static /* synthetic */ boolean v(du3 du3Var) {
        return du3Var.U();
    }

    public static /* synthetic */ void w(du3 du3Var, long j, long j2) {
        du3Var.O(j, j2);
    }

    public static /* synthetic */ void x(du3 du3Var, boolean z) {
        du3Var.J(z);
    }

    public static /* synthetic */ rf0 y(du3 du3Var, rf0 rf0Var) {
        return du3Var.E(rf0Var);
    }

    public static /* synthetic */ t95 z(du3 du3Var) {
        du3Var.getClass();
        return null;
    }

    public void A(du3$d du3_d) {
        this.h.add(du3_d);
    }

    public final void B() {
        this.e.o();
    }

    public void C() {
        yi4 yi4Var = yi4.c;
        K(null, yi4Var.b(), yi4Var.a());
        this.u = null;
    }

    public final void D(boolean z) {
        hz4 hz4Var;
        if (H()) {
            this.v++;
            this.e.w(z);
            while (true) {
                int iL = this.k.l();
                hz4Var = this.k;
                if (iL <= 1) {
                    break;
                } else {
                    hz4Var.i();
                }
            }
            if (hz4Var.l() == 1) {
                du3$g du3_g = (du3$g) fw3.n((du3$g) this.k.i());
                this.s = du3_g.a;
                this.t = du3_g.b;
                L();
            }
            this.x = -9223372036854775807L;
            if (z) {
                this.y = -9223372036854775807L;
                this.z = false;
            }
            ((mz1) fw3.n(this.o)).j(new bu3(this));
        }
    }

    public final rf0 E(rf0 rf0Var) {
        return (rf0Var == null || !rf0Var.g() || this.r) ? rf0.h : rf0Var;
    }

    public ga5 F(int i) {
        if (f85.p(this.c, i)) {
            return (ga5) this.c.get(i);
        }
        du3$c du3_c = new du3$c(this, this.a, i);
        if (i == 0) {
            A(du3_c);
        }
        this.c.put(i, du3_c);
        return du3_c;
    }

    public final boolean G() {
        return this.v == 0 && this.z && this.e.d();
    }

    public final boolean H() {
        return this.w == 1;
    }

    public final boolean I(boolean z) {
        return this.e.l(z && this.v == 0);
    }

    public final void J(boolean z) {
        this.e.x(z);
    }

    public final void L() {
        this.e.y(1, this.l, this.s, this.t, p.of());
    }

    public final boolean M(zr1 zr1Var, int i) throws ga5$c {
        if (i != 0) {
            if (!H()) {
                return false;
            }
            try {
                ch5.a(fw3.n((Object) null));
                throw null;
            } catch (m95 e) {
                throw new ga5$c(e, zr1Var);
            }
        }
        fw3.s(this.w == 0);
        rf0 rf0VarE = E(zr1Var.E);
        try {
            if (this.q) {
                rf0VarE = rf0.h;
            } else if (rf0VarE.c == 7 && Build$VERSION.SDK_INT < 34 && xx1.j()) {
                rf0VarE = rf0VarE.a().e(6).a();
            } else if (xx1.k(rf0VarE.c)) {
                int i2 = rf0VarE.c;
                if (i2 == 2 || i2 == 10) {
                    rf0VarE = rf0.h;
                }
            } else {
                nn2.h("PlaybackVidGraphWrapper", f85.F("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(rf0VarE.c)));
                rf0VarE = rf0.h;
            }
            rf0 rf0Var = rf0VarE;
            mz1 mz1VarC = this.g.c((Looper) fw3.n(Looper.myLooper()), null);
            this.o = mz1VarC;
            try {
                t95$a t95_a = this.b;
                Context context = this.a;
                io0 io0Var = io0.a;
                Objects.requireNonNull(mz1VarC);
                t95_a.a(context, rf0Var, io0Var, this, new qc1(mz1VarC), 0L, false);
                throw null;
            } catch (m95 e2) {
                throw new ga5$c(e2, zr1Var);
            }
        } catch (xx1$a e3) {
            throw new ga5$c(e3, zr1Var);
        }
    }

    public void N() {
        if (this.w == 2) {
            return;
        }
        mz1 mz1Var = this.o;
        if (mz1Var != null) {
            mz1Var.f(null);
        }
        this.u = null;
        this.w = 2;
    }

    public final void O(long j, long j2) {
        this.e.g(j, j2);
    }

    public final void P(int i) {
        this.e.t(i);
    }

    public void Q(Surface surface, yi4 yi4Var) {
        Pair pair = this.u;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((yi4) this.u.second).equals(yi4Var)) {
            return;
        }
        this.u = Pair.create(surface, yi4Var);
        K(surface, yi4Var.b(), yi4Var.a());
    }

    public final void R(float f) {
        this.j.e(f);
        this.e.setPlaybackSpeed(f);
    }

    public void S(int i) {
        if (i < this.A) {
            return;
        }
        this.A = i;
    }

    public final void T(l95 l95Var) {
        this.p = l95Var;
        this.e.z(l95Var);
    }

    public final boolean U() {
        int i = this.A;
        return i != -1 && i == this.B;
    }

    public final void V() {
        this.e.j();
        this.z = true;
    }

    public void W() {
        this.e.s();
    }

    public void X() {
        this.e.r();
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public final void K(Surface surface, int i, int i2) {
    }

    public /* synthetic */ du3(du3$b du3_b, du3$a du3_a) {
        this(du3_b);
    }
}
