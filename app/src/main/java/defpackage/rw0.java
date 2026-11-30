package defpackage;

import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.exoplayer.g;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rw0 implements ga5 {
    public final o95 a;
    public final p95 b;
    public final s95 c;
    public final Queue d;
    public Surface e;
    public zr1 f;
    public long g;
    public ga5$a h;
    public Executor i;
    public l95 j;

    public rw0(o95 o95Var, p95 p95Var, jc0 jc0Var) {
        this.a = o95Var;
        this.b = p95Var;
        o95Var.m(jc0Var);
        this.c = new s95(new rw0$b(this, null), o95Var, p95Var);
        this.d = new ArrayDeque();
        this.f = new zr1$b().P();
        this.g = -9223372036854775807L;
        this.h = ga5$a.a;
        this.i = new ow0();
        this.j = new pw0();
    }

    public static /* synthetic */ l95 B(rw0 rw0Var) {
        return rw0Var.j;
    }

    public static /* synthetic */ Queue C(rw0 rw0Var) {
        return rw0Var.d;
    }

    public static /* synthetic */ ga5$a D(rw0 rw0Var) {
        return rw0Var.h;
    }

    public static /* synthetic */ void b(rw0 rw0Var) {
        rw0Var.h.d();
    }

    public static /* synthetic */ Executor e(rw0 rw0Var) {
        return rw0Var.i;
    }

    public static /* synthetic */ Surface f(rw0 rw0Var) {
        return rw0Var.e;
    }

    @Override // defpackage.ga5
    public boolean A() {
        return true;
    }

    @Override // defpackage.ga5
    public boolean d() {
        return this.c.d();
    }

    @Override // defpackage.ga5
    public void g(long j, long j2) throws ga5$c {
        try {
            this.c.j(j, j2);
        } catch (g e) {
            throw new ga5$c(e, this.f);
        }
    }

    @Override // defpackage.ga5
    public void h(Surface surface, yi4 yi4Var) {
        this.e = surface;
        this.a.o(surface);
    }

    @Override // defpackage.ga5
    public void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ga5
    public void j() {
        this.c.l();
    }

    @Override // defpackage.ga5
    public void k(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ga5
    public boolean l(boolean z) {
        return this.a.d(z);
    }

    @Override // defpackage.ga5
    public void m(ga5$a ga5_a, Executor executor) {
        this.h = ga5_a;
        this.i = executor;
    }

    @Override // defpackage.ga5
    public void n() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ga5
    public void o() {
        this.a.a();
    }

    @Override // defpackage.ga5
    public Surface p() {
        return (Surface) fw3.n(this.e);
    }

    @Override // defpackage.ga5
    public boolean q(long j, ga5$b ga5_b) {
        this.d.add(ga5_b);
        this.c.g(j);
        this.i.execute(new qw0(this));
        return true;
    }

    @Override // defpackage.ga5
    public void r() {
        this.b.d();
        this.a.i();
    }

    @Override // defpackage.ga5
    public void s() {
        this.b.d();
        this.a.h();
    }

    @Override // defpackage.ga5
    public void setPlaybackSpeed(float f) {
        this.a.p(f);
    }

    @Override // defpackage.ga5
    public void t(int i) {
        this.a.l(i);
    }

    @Override // defpackage.ga5
    public void u() {
        this.e = null;
        this.a.o(null);
    }

    @Override // defpackage.ga5
    public boolean v(zr1 zr1Var) {
        return true;
    }

    @Override // defpackage.ga5
    public void w(boolean z) {
        if (z) {
            this.a.k();
        }
        this.b.d();
        this.c.b();
        this.d.clear();
    }

    @Override // defpackage.ga5
    public void x(boolean z) {
        this.a.e(z);
    }

    @Override // defpackage.ga5
    public void y(int i, zr1 zr1Var, long j, int i2, List list) {
        fw3.s(list.isEmpty());
        int i3 = zr1Var.v;
        zr1 zr1Var2 = this.f;
        if (i3 != zr1Var2.v || zr1Var.w != zr1Var2.w) {
            this.c.i(i3, zr1Var.w);
        }
        float f = zr1Var.z;
        if (f != this.f.z) {
            this.a.n(f);
        }
        this.f = zr1Var;
        if (j != this.g) {
            this.c.h(i2, j);
            this.g = j;
        }
    }

    @Override // defpackage.ga5
    public void z(l95 l95Var) {
        this.j = l95Var;
    }

    @Override // defpackage.ga5
    public void release() {
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void c(long j, long j2, zr1 zr1Var, MediaFormat mediaFormat) {
    }
}
