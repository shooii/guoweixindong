package defpackage;

import android.content.Context;
import android.view.Surface;
import com.google.common.collect.p;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class du3$c implements ga5, du3$d {
    public final int a;
    public final int b;
    public zr1 d;
    public int e;
    public long f;
    public int h;
    public boolean k;
    public boolean l;
    public final /* synthetic */ du3 m;
    public p c = p.of();
    public long g = -9223372036854775807L;
    public ga5$a i = ga5$a.a;
    public Executor j = du3.c();

    public du3$c(du3 du3Var, Context context, int i) {
        this.m = du3Var;
        this.b = i;
        this.a = f85.c0(context);
    }

    @Override // defpackage.ga5
    public boolean A() {
        return this.l;
    }

    public final void a(zr1 zr1Var) {
        zr1Var.b().V(du3.y(this.m, zr1Var.E)).P();
        du3.z(this.m);
        ch5.a(fw3.n((Object) null));
        throw null;
    }

    @Override // defpackage.ga5
    public boolean d() {
        return A() && du3.l(this.m);
    }

    @Override // defpackage.ga5
    public void g(long j, long j2) {
        du3.w(this.m, j + this.f, j2);
    }

    @Override // defpackage.ga5
    public void h(Surface surface, yi4 yi4Var) {
        this.m.Q(surface, yi4Var);
    }

    @Override // defpackage.ga5
    public void i(long j) {
        this.f = j;
    }

    @Override // defpackage.ga5
    public void j() {
        du3.j(this.m, this.g);
        if (du3.f(this.m) >= du3.i(this.m)) {
            du3.k(this.m);
        }
    }

    @Override // defpackage.ga5
    public void k(List list) {
        if (this.c.equals(list)) {
            return;
        }
        this.c = p.copyOf(list);
        zr1 zr1Var = this.d;
        if (zr1Var != null) {
            a(zr1Var);
        }
    }

    @Override // defpackage.ga5
    public boolean l(boolean z) {
        return du3.h(this.m, z && A());
    }

    @Override // defpackage.ga5
    public void m(ga5$a ga5_a, Executor executor) {
        this.i = ga5_a;
        this.j = executor;
    }

    @Override // defpackage.ga5
    public void n() {
        if (A()) {
            du3.f(this.m);
            du3.g(this.m, false);
            du3.z(this.m);
            ch5.a(fw3.n((Object) null));
            throw null;
        }
    }

    @Override // defpackage.ga5
    public void o() {
        if (du3.n(this.m).l() == 0) {
            du3.p(this.m);
            return;
        }
        hz4 hz4Var = new hz4();
        boolean z = true;
        while (true) {
            int iL = du3.n(this.m).l();
            du3 du3Var = this.m;
            if (iL <= 0) {
                du3.o(du3Var, hz4Var);
                return;
            }
            du3$g du3_g = (du3$g) fw3.n((du3$g) du3.n(du3Var).i());
            if (z) {
                int i = du3_g.b;
                if (i == 0 || i == 1) {
                    du3_g = new du3$g(du3_g.a, 0, du3_g.c);
                } else {
                    du3.p(this.m);
                }
                z = false;
            }
            hz4Var.a(du3_g.c, du3_g);
        }
    }

    @Override // defpackage.ga5
    public Surface p() {
        fw3.s(A());
        du3.z(this.m);
        ch5.a(fw3.n((Object) null));
        throw null;
    }

    @Override // defpackage.ga5
    public boolean q(long j, ga5$b ga5_b) {
        int i;
        fw3.s(A());
        long jC = du3.t(this.m).c(j + this.f);
        if (jC != -9223372036854775807L && du3.u(this.m) != -9223372036854775807L && jC < du3.u(this.m) && (i = this.h) < 2) {
            this.h = i + 1;
            ga5_b.b();
            return true;
        }
        if (!du3.v(this.m)) {
            return false;
        }
        du3.z(this.m);
        ch5.a(fw3.n((Object) null));
        throw null;
    }

    @Override // defpackage.ga5
    public void r() {
        if (du3.d(this.m)) {
            this.m.X();
        }
    }

    @Override // defpackage.ga5
    public void release() {
        this.m.N();
    }

    @Override // defpackage.ga5
    public void s() {
        if (du3.d(this.m)) {
            this.m.W();
        }
    }

    @Override // defpackage.ga5
    public void setPlaybackSpeed(float f) {
        if (this.b == 0) {
            du3.r(this.m, f);
        }
    }

    @Override // defpackage.ga5
    public void t(int i) {
        if (this.b == 0) {
            du3.s(this.m, i);
        }
    }

    @Override // defpackage.ga5
    public void u() {
        this.m.C();
    }

    @Override // defpackage.ga5
    public boolean v(zr1 zr1Var) {
        fw3.s(!A());
        boolean zE = du3.e(this.m, zr1Var, this.b);
        this.l = zE;
        return zE;
    }

    @Override // defpackage.ga5
    public void w(boolean z) {
        if (A()) {
            du3.z(this.m);
            ch5.a(fw3.n((Object) null));
            throw null;
        }
        this.g = -9223372036854775807L;
        du3.g(this.m, z);
        this.k = false;
    }

    @Override // defpackage.ga5
    public void x(boolean z) {
        if (du3.d(this.m)) {
            du3.x(this.m, z);
        }
    }

    @Override // defpackage.ga5
    public void y(int i, zr1 zr1Var, long j, int i2, List list) {
        fw3.s(A());
        this.c = p.copyOf(list);
        this.e = i;
        this.d = zr1Var;
        du3.j(this.m, -9223372036854775807L);
        du3.m(this.m, false);
        a(zr1Var);
        boolean z = this.g == -9223372036854775807L;
        if (du3.d(this.m) || (this.b == 0 && z)) {
            long j2 = z ? -4611686018427387904L : this.g + 1;
            du3.n(this.m).a(j2, new du3$g(this.f + j, i2, j2));
        }
    }

    @Override // defpackage.ga5
    public void z(l95 l95Var) {
        if (this.b == 0) {
            du3.q(this.m, l95Var);
        }
    }
}
