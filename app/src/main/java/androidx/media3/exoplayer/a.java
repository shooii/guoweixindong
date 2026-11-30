package androidx.media3.exoplayer;

import defpackage.bs1;
import defpackage.cv2$b;
import defpackage.dv3;
import defpackage.ip0;
import defpackage.it2;
import defpackage.iz4;
import defpackage.jc0;
import defpackage.k54;
import defpackage.kb4;
import defpackage.zr1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a implements p, q {
    public final int b;
    public k54 d;
    public int e;
    public dv3 f;
    public jc0 g;
    public int h;
    public kb4 i;
    public zr1[] j;
    public long k;
    public long l;
    public boolean n;
    public boolean o;
    public cv2$b q;
    public q$a r;
    public final Object a = new Object();
    public final bs1 c = new bs1();
    public long m = Long.MIN_VALUE;
    public iz4 p = iz4.a;

    public a(int i) {
        this.b = i;
    }

    @Override // androidx.media3.exoplayer.p
    public final void B(iz4 iz4Var) {
        if (Objects.equals(this.p, iz4Var)) {
            return;
        }
        this.p = iz4Var;
        p0(iz4Var);
    }

    @Override // androidx.media3.exoplayer.p
    public final void F(zr1[] zr1VarArr, kb4 kb4Var, long j, long j2, cv2$b cv2_b) {
        fw3.s(!this.n);
        this.i = kb4Var;
        this.q = cv2_b;
        if (this.m == Long.MIN_VALUE) {
            this.m = j;
        }
        this.j = zr1VarArr;
        this.k = j2;
        o0(zr1VarArr, j, j2, cv2_b);
    }

    @Override // androidx.media3.exoplayer.p
    public final void H(long j, boolean z) {
        r0(j, false, z);
    }

    @Override // androidx.media3.exoplayer.p
    public final void I(int i, dv3 dv3Var, jc0 jc0Var) {
        this.e = i;
        this.f = dv3Var;
        this.g = jc0Var;
        h0();
    }

    @Override // androidx.media3.exoplayer.q
    public final void K(q$a q_a) {
        synchronized (this.a) {
            this.r = q_a;
        }
    }

    @Override // androidx.media3.exoplayer.q
    public int N() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.p
    public final kb4 O() {
        return this.i;
    }

    @Override // androidx.media3.exoplayer.p
    public final long P() {
        return this.m;
    }

    @Override // androidx.media3.exoplayer.p
    public it2 Q() {
        return null;
    }

    public final g S(Throwable th, zr1 zr1Var, int i) {
        return T(th, zr1Var, false, i);
    }

    public final g T(Throwable th, zr1 zr1Var, boolean z, int i) {
        int iR;
        if (zr1Var == null || this.o) {
            iR = 4;
        } else {
            this.o = true;
            try {
                iR = q.R(a(zr1Var));
                this.o = false;
            } catch (g unused) {
                this.o = false;
                iR = 4;
            } catch (Throwable th2) {
                this.o = false;
                throw th2;
            }
        }
        return g.createForRenderer(th, getName(), X(), zr1Var, iR, this.q, z, i);
    }

    public final jc0 U() {
        return (jc0) fw3.n(this.g);
    }

    public final k54 V() {
        return (k54) fw3.n(this.d);
    }

    public final bs1 W() {
        this.c.a();
        return this.c;
    }

    public final int X() {
        return this.e;
    }

    public final long Y() {
        return this.l;
    }

    public final cv2$b Z() {
        return this.q;
    }

    public final dv3 a0() {
        return (dv3) fw3.n(this.f);
    }

    public final zr1[] b0() {
        return (zr1[]) fw3.n(this.j);
    }

    public final long c0() {
        return this.k;
    }

    public final iz4 d0() {
        return this.p;
    }

    @Override // androidx.media3.exoplayer.p
    public final void e() {
        fw3.s(this.h == 1);
        this.c.a();
        this.h = 0;
        this.i = null;
        this.j = null;
        this.n = false;
        f0();
        this.q = null;
    }

    public final boolean e0() {
        return j() ? this.n : ((kb4) fw3.n(this.i)).isReady();
    }

    @Override // androidx.media3.exoplayer.p, androidx.media3.exoplayer.q
    public final int f() {
        return this.b;
    }

    public abstract void f0();

    @Override // androidx.media3.exoplayer.p
    public final int getState() {
        return this.h;
    }

    @Override // androidx.media3.exoplayer.q
    public final void i() {
        synchronized (this.a) {
            this.r = null;
        }
    }

    public abstract void i0(long j, boolean z, boolean z2);

    @Override // androidx.media3.exoplayer.p
    public final boolean j() {
        return this.m == Long.MIN_VALUE;
    }

    public final void k0() {
        q$a q_a;
        synchronized (this.a) {
            q_a = this.r;
        }
        if (q_a != null) {
            q_a.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.p
    public final void l(k54 k54Var, zr1[] zr1VarArr, kb4 kb4Var, long j, boolean z, boolean z2, long j2, long j3, cv2$b cv2_b) {
        fw3.s(this.h == 0);
        this.d = k54Var;
        this.q = cv2_b;
        this.h = 1;
        g0(z, z2);
        F(zr1VarArr, kb4Var, j2, j3, cv2_b);
        r0(j2, z, true);
    }

    @Override // androidx.media3.exoplayer.p
    public final void o() {
        this.n = true;
    }

    public final int q0(bs1 bs1Var, ip0 ip0Var, int i) {
        int iB = ((kb4) fw3.n(this.i)).b(bs1Var, ip0Var, i);
        if (iB != -4) {
            if (iB == -5) {
                zr1 zr1Var = (zr1) fw3.n(bs1Var.b);
                if (zr1Var.t != Long.MAX_VALUE) {
                    bs1Var.b = zr1Var.b().C0(zr1Var.t + this.k).P();
                }
            }
            return iB;
        }
        if (ip0Var.i()) {
            this.m = Long.MIN_VALUE;
            return this.n ? -4 : -3;
        }
        long j = ip0Var.f + this.k;
        ip0Var.f = j;
        this.m = Math.max(this.m, j);
        return iB;
    }

    public final void r0(long j, boolean z, boolean z2) {
        this.n = false;
        this.l = j;
        this.m = j;
        if (!z2) {
            z2 = s0(j) != 0;
        }
        i0(j, z, z2);
    }

    @Override // androidx.media3.exoplayer.p
    public final void release() {
        fw3.s(this.h == 0);
        j0();
    }

    @Override // androidx.media3.exoplayer.p
    public final void reset() {
        fw3.s(this.h == 0);
        this.c.a();
        l0();
    }

    public int s0(long j) {
        return ((kb4) fw3.n(this.i)).c(j - this.k);
    }

    @Override // androidx.media3.exoplayer.p
    public final void start() {
        fw3.s(this.h == 1);
        this.h = 2;
        m0();
    }

    @Override // androidx.media3.exoplayer.p
    public final void stop() {
        fw3.s(this.h == 2);
        this.h = 1;
        n0();
    }

    @Override // androidx.media3.exoplayer.p
    public final void w() {
        ((kb4) fw3.n(this.i)).a();
    }

    @Override // androidx.media3.exoplayer.p
    public final boolean z() {
        return this.n;
    }

    @Override // androidx.media3.exoplayer.p
    public final q J() {
        return this;
    }

    public void h0() {
    }

    public void j0() {
    }

    public void l0() {
    }

    public void m0() {
    }

    public void n0() {
    }

    public void p0(iz4 iz4Var) {
    }

    public void g0(boolean z, boolean z2) {
    }

    @Override // androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
    }

    public void o0(zr1[] zr1VarArr, long j, long j2, cv2$b cv2_b) {
    }
}
