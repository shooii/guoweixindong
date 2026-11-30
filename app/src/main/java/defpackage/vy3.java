package defpackage;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.k;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vy3 implements vu2, pd1, sm2$b, sm2$f, jb4$d {
    public static final Map T = N();
    public static final zr1 U = new zr1$b().j0("icy").y0("application/x-icy").P();
    public boolean A;
    public boolean B;
    public boolean C;
    public vy3$g D;
    public xd4 E;
    public long F;
    public boolean G;
    public int H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public boolean P;
    public int Q;
    public boolean R;
    public boolean S;
    public final Uri a;
    public final pn0 b;
    public final f41 c;
    public final nm2 d;
    public final jv2$a e;
    public final e41$a f;
    public final vy3$d g;
    public final c9 h;
    public final String i;
    public final long j;
    public final boolean k;
    public final int l;
    public final zr1 m;
    public final long n;
    public final sm2 o;
    public final qy3 p;
    public final ai0 q;
    public final Runnable r;
    public final Runnable s;
    public final Handler t;
    public vu2$a u;
    public o52 v;
    public vy3$b[] w;
    public jb4[] x;
    public vy3$f[] y;
    public boolean z;

    public vy3(Uri uri, pn0 pn0Var, qy3 qy3Var, f41 f41Var, e41$a e41_a, nm2 nm2Var, jv2$a jv2_a, vy3$d vy3_d, c9 c9Var, String str, int i, boolean z, int i2, zr1 zr1Var, long j, d54 d54Var) {
        this.a = uri;
        this.b = pn0Var;
        this.c = f41Var;
        this.f = e41_a;
        this.d = nm2Var;
        this.e = jv2_a;
        this.g = vy3_d;
        this.h = c9Var;
        this.i = str;
        this.j = i;
        this.k = z;
        this.l = i2;
        this.m = zr1Var;
        this.o = d54Var != null ? new sm2(d54Var) : new sm2("ProgressiveMediaPeriod");
        this.p = qy3Var;
        this.n = j;
        this.q = new ai0();
        this.r = new ry3(this);
        this.s = new sy3(this);
        this.t = f85.z();
        this.y = new vy3$f[0];
        this.x = new jb4[0];
        this.w = new vy3$b[0];
        this.O = -9223372036854775807L;
        this.H = 1;
    }

    public static /* synthetic */ long A(vy3 vy3Var) {
        return vy3Var.j;
    }

    public static /* synthetic */ Runnable B(vy3 vy3Var) {
        return vy3Var.s;
    }

    public static /* synthetic */ Handler C(vy3 vy3Var) {
        return vy3Var.t;
    }

    public static /* synthetic */ long D(vy3 vy3Var, boolean z) {
        return vy3Var.P(z);
    }

    public static /* synthetic */ Map E() {
        return T;
    }

    public static /* synthetic */ String F(vy3 vy3Var) {
        return vy3Var.i;
    }

    public static /* synthetic */ long G(vy3 vy3Var) {
        return vy3Var.F;
    }

    public static /* synthetic */ void H(vy3 vy3Var) {
        vy3Var.Y();
    }

    public static /* synthetic */ o52 I(vy3 vy3Var) {
        return vy3Var.v;
    }

    public static /* synthetic */ o52 J(vy3 vy3Var, o52 o52Var) {
        vy3Var.v = o52Var;
        return o52Var;
    }

    public static /* synthetic */ zr1 K() {
        return U;
    }

    public static Map N() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", WakedResultReceiver.CONTEXT_KEY);
        return Collections.unmodifiableMap(map);
    }

    public static /* synthetic */ void w(vy3 vy3Var, xd4 xd4Var) {
        vy3Var.h0(xd4Var);
    }

    public static /* synthetic */ void x(vy3 vy3Var) {
        vy3Var.T();
    }

    public static /* synthetic */ void y(vy3 vy3Var) {
        if (vy3Var.S) {
            return;
        }
        ((vu2$a) fw3.n(vy3Var.u)).f(vy3Var);
    }

    public static /* synthetic */ void z(vy3 vy3Var) {
        vy3Var.M = true;
    }

    public final void L() {
        fw3.s(this.A);
        fw3.n(this.D);
        fw3.n(this.E);
    }

    public final boolean M(vy3$c vy3_c, int i) {
        xd4 xd4Var;
        if (this.M || !((xd4Var = this.E) == null || xd4Var.h() == -9223372036854775807L)) {
            this.Q = i;
            return true;
        }
        if (this.A && !k0()) {
            this.P = true;
            return false;
        }
        this.J = this.A;
        this.N = 0L;
        this.Q = 0;
        for (jb4 jb4Var : this.x) {
            jb4Var.P();
        }
        vy3$c.h(vy3_c, 0L, 0L);
        return true;
    }

    public final int O() {
        int iD = 0;
        for (jb4 jb4Var : this.x) {
            iD += jb4Var.D();
        }
        return iD;
    }

    public final long P(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.x.length; i++) {
            if (z || ((vy3$g) fw3.n(this.D)).c[i]) {
                jMax = Math.max(jMax, this.x[i].w());
            }
        }
        return jMax;
    }

    public g25 Q() {
        return d0(new vy3$f(0, true));
    }

    public final boolean R() {
        return this.O != -9223372036854775807L;
    }

    public boolean S(int i) {
        return !k0() && this.x[i].G(this.R);
    }

    public final void T() {
        if (this.S || this.A || !this.z || this.E == null) {
            return;
        }
        for (jb4 jb4Var : this.x) {
            if (jb4Var.C() == null) {
                return;
            }
        }
        this.q.d();
        int length = this.x.length;
        d25[] d25VarArr = new d25[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zr1 zr1VarP = (zr1) fw3.n(this.x[i].C());
            String str = zr1VarP.o;
            boolean zL = vz2.l(str);
            boolean z = zL || vz2.o(str);
            zArr[i] = z;
            this.B = z | this.B;
            this.C = this.n != -9223372036854775807L && length == 1 && vz2.m(str);
            o52 o52Var = this.v;
            if (o52Var != null) {
                if (zL || this.y[i].b) {
                    wx2 wx2Var = zr1VarP.l;
                    zr1VarP = zr1VarP.b().r0(wx2Var == null ? new wx2(o52Var) : wx2Var.a(o52Var)).P();
                }
                if (zL && zr1VarP.h == -1 && zr1VarP.i == -1 && o52Var.a != -1) {
                    zr1VarP = zr1VarP.b().S(o52Var.a).P();
                }
            }
            zr1 zr1VarC = zr1VarP.c(this.c.c(zr1VarP));
            d25VarArr[i] = new d25(Integer.toString(i), zr1VarC);
            this.K = zr1VarC.u | this.K;
        }
        this.D = new vy3$g(new e25(d25VarArr), zArr);
        if (this.C && this.F == -9223372036854775807L) {
            this.F = this.n;
            this.E = new vy3$a(this, this.E);
        }
        this.g.o(this.F, this.E, this.G);
        this.A = true;
        ((vu2$a) fw3.n(this.u)).j(this);
    }

    public final void U(int i) {
        L();
        vy3$g vy3_g = this.D;
        boolean[] zArr = vy3_g.d;
        if (zArr[i]) {
            return;
        }
        zr1 zr1VarA = vy3_g.a.a(i).a(0);
        this.e.i(vz2.i(zr1VarA.o), zr1VarA, 0, null, this.N);
        zArr[i] = true;
    }

    public final void V(int i) {
        L();
        if (this.P) {
            if (!this.B || this.D.b[i]) {
                if (this.x[i].G(false)) {
                    return;
                }
                this.O = 0L;
                this.P = false;
                this.J = true;
                this.N = 0L;
                this.Q = 0;
                for (jb4 jb4Var : this.x) {
                    jb4Var.P();
                }
                ((vu2$a) fw3.n(this.u)).f(this);
            }
        }
    }

    public void W() throws IOException {
        this.o.j(this.d.b(this.H));
    }

    public void X(int i) throws IOException {
        this.x[i].I();
        W();
    }

    public final void Y() {
        this.t.post(new ty3(this));
    }

    public void Z(vy3$c vy3_c, long j, long j2, boolean z) {
        rm4 rm4VarD = vy3$c.d(vy3_c);
        om2 om2Var = new om2(vy3$c.e(vy3_c), vy3$c.f(vy3_c), rm4VarD.q(), rm4VarD.r(), j, j2, rm4VarD.p());
        this.d.c(vy3$c.e(vy3_c));
        this.e.k(om2Var, 1, -1, null, 0, null, vy3$c.g(vy3_c), this.F);
        if (z) {
            return;
        }
        for (jb4 jb4Var : this.x) {
            jb4Var.P();
        }
        if (this.L > 0) {
            ((vu2$a) fw3.n(this.u)).f(this);
        }
    }

    @Override // defpackage.sm2$b
    public /* bridge */ /* synthetic */ void a(sm2$e sm2_e, long j, long j2, boolean z) {
        Z((vy3$c) sm2_e, j, j2, z);
    }

    public void a0(vy3$c vy3_c, long j, long j2) {
        if (this.F == -9223372036854775807L && this.E != null) {
            long jP = P(true);
            long j3 = jP == Long.MIN_VALUE ? 0L : jP + 10000;
            this.F = j3;
            this.g.o(j3, this.E, this.G);
        }
        rm4 rm4VarD = vy3$c.d(vy3_c);
        om2 om2Var = new om2(vy3$c.e(vy3_c), vy3$c.f(vy3_c), rm4VarD.q(), rm4VarD.r(), j, j2, rm4VarD.p());
        this.d.c(vy3$c.e(vy3_c));
        this.e.m(om2Var, 1, -1, null, 0, null, vy3$c.g(vy3_c), this.F);
        this.R = true;
        ((vu2$a) fw3.n(this.u)).f(this);
    }

    @Override // defpackage.vu2
    public boolean b(k kVar) {
        if (this.R || this.o.h() || this.P) {
            return false;
        }
        if ((this.A || this.m != null) && this.L == 0) {
            return false;
        }
        boolean zF = this.q.f();
        if (this.o.i()) {
            return zF;
        }
        j0();
        return true;
    }

    public sm2$c b0(vy3$c vy3_c, long j, long j2, IOException iOException, int i) {
        vy3$c vy3_c2;
        sm2$c sm2_cG;
        rm4 rm4VarD = vy3$c.d(vy3_c);
        om2 om2Var = new om2(vy3$c.e(vy3_c), vy3$c.f(vy3_c), rm4VarD.q(), rm4VarD.r(), j, j2, rm4VarD.p());
        long jA = this.d.a(new nm2$a(om2Var, new gu2(1, -1, null, 0, null, f85.r1(vy3$c.g(vy3_c)), f85.r1(this.F)), iOException, i));
        if (jA == -9223372036854775807L) {
            sm2_cG = sm2.g;
            vy3_c2 = vy3_c;
        } else {
            int iO = O();
            vy3_c2 = vy3_c;
            sm2_cG = M(vy3_c2, iO) ? sm2.g(iO > this.Q, jA) : sm2.f;
        }
        boolean zC = sm2_cG.c();
        this.e.o(om2Var, 1, -1, null, 0, null, vy3$c.g(vy3_c2), this.F, iOException, !zC);
        if (!zC) {
            this.d.c(vy3$c.e(vy3_c2));
        }
        return sm2_cG;
    }

    @Override // defpackage.vu2
    public long c(xc1[] xc1VarArr, boolean[] zArr, kb4[] kb4VarArr, boolean[] zArr2, long j) {
        xc1 xc1Var;
        L();
        vy3$g vy3_g = this.D;
        e25 e25Var = vy3_g.a;
        boolean[] zArr3 = vy3_g.c;
        int i = this.L;
        int i2 = 0;
        for (int i3 = 0; i3 < xc1VarArr.length; i3++) {
            kb4 kb4Var = kb4VarArr[i3];
            if (kb4Var != null && (xc1VarArr[i3] == null || !zArr[i3])) {
                int iD = vy3$e.d((vy3$e) kb4Var);
                fw3.s(zArr3[iD]);
                this.L--;
                zArr3[iD] = false;
                kb4VarArr[i3] = null;
            }
        }
        boolean z = !this.I ? j == 0 || this.C : i != 0;
        for (int i4 = 0; i4 < xc1VarArr.length; i4++) {
            if (kb4VarArr[i4] == null && (xc1Var = xc1VarArr[i4]) != null) {
                fw3.s(xc1Var.length() == 1);
                fw3.s(xc1Var.b(0) == 0);
                int iB = e25Var.b(xc1Var.d());
                fw3.s(!zArr3[iB]);
                this.L++;
                zArr3[iB] = true;
                this.K = xc1Var.k().u | this.K;
                kb4VarArr[i4] = new vy3$e(this, iB);
                zArr2[i4] = true;
                if (this.k) {
                    z |= this.I;
                } else if (!z) {
                    jb4 jb4Var = this.x[iB];
                    z = (jb4Var.z() == 0 || jb4Var.T(j, true)) ? false : true;
                }
            }
        }
        if (this.k) {
            int i5 = 0;
            while (true) {
                vy3$b[] vy3_bArr = this.w;
                if (i5 >= vy3_bArr.length) {
                    break;
                }
                vy3_bArr[i5].j(zArr3[i5]);
                i5++;
            }
        }
        if (this.L == 0) {
            this.P = false;
            this.J = false;
            this.K = false;
            if (this.o.i()) {
                jb4[] jb4VarArr = this.x;
                int length = jb4VarArr.length;
                while (i2 < length) {
                    jb4VarArr[i2].q();
                    i2++;
                }
                this.o.e();
            } else {
                this.R = false;
                jb4[] jb4VarArr2 = this.x;
                int length2 = jb4VarArr2.length;
                while (i2 < length2) {
                    jb4VarArr2[i2].P();
                    i2++;
                }
            }
        } else if (z) {
            j = g(j);
            while (i2 < kb4VarArr.length) {
                if (kb4VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.I = true;
        return j;
    }

    public void c0(vy3$c vy3_c, long j, long j2, int i) {
        rm4 rm4VarD = vy3$c.d(vy3_c);
        this.e.q(i == 0 ? new om2(vy3$c.e(vy3_c), vy3$c.f(vy3_c), j) : new om2(vy3$c.e(vy3_c), vy3$c.f(vy3_c), rm4VarD.q(), rm4VarD.r(), j, j2, rm4VarD.p()), 1, -1, null, 0, null, vy3$c.g(vy3_c), this.F, i);
    }

    @Override // defpackage.vu2
    public long d() {
        return r();
    }

    public final g25 d0(vy3$f vy3_f) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            if (vy3_f.equals(this.y[i])) {
                return this.x[i];
            }
        }
        if (this.z) {
            nn2.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + vy3_f.a + ") after finishing tracks.");
            return new c21();
        }
        jb4 jb4VarL = jb4.l(this.h, this.c, this.f);
        vy3$b vy3_b = new vy3$b(jb4VarL);
        jb4VarL.W(this);
        int i2 = length + 1;
        vy3$f[] vy3_fArr = (vy3$f[]) Arrays.copyOf(this.y, i2);
        vy3_fArr[length] = vy3_f;
        this.y = (vy3$f[]) f85.i(vy3_fArr);
        jb4[] jb4VarArr = (jb4[]) Arrays.copyOf(this.x, i2);
        jb4VarArr[length] = jb4VarL;
        this.x = (jb4[]) f85.i(jb4VarArr);
        vy3$b[] vy3_bArr = (vy3$b[]) Arrays.copyOf(this.w, i2);
        vy3_bArr[length] = vy3_b;
        this.w = (vy3$b[]) f85.i(vy3_bArr);
        return vy3_b;
    }

    @Override // defpackage.vu2
    public long e(long j, yd4 yd4Var) {
        L();
        if (!this.E.e()) {
            return 0L;
        }
        xd4$a xd4_aC = this.E.c(j);
        return yd4Var.a(j, xd4_aC.a.a, xd4_aC.b.a);
    }

    public int e0(int i, bs1 bs1Var, ip0 ip0Var, int i2) {
        if (k0()) {
            return -3;
        }
        U(i);
        int iM = this.x[i].M(bs1Var, ip0Var, i2, this.R);
        if (iM == -3) {
            V(i);
        }
        return iM;
    }

    @Override // defpackage.sm2$b
    public /* bridge */ /* synthetic */ void f(sm2$e sm2_e, long j, long j2) {
        a0((vy3$c) sm2_e, j, j2);
    }

    public void f0() {
        if (this.A) {
            for (jb4 jb4Var : this.x) {
                jb4Var.L();
            }
        }
        this.o.k(this);
        this.t.removeCallbacksAndMessages(null);
        this.u = null;
        this.S = true;
    }

    @Override // defpackage.vu2
    public long g(long j) {
        L();
        boolean[] zArr = this.D.b;
        if (!this.E.e()) {
            j = 0;
        }
        int i = 0;
        this.J = false;
        boolean z = this.N == j;
        this.N = j;
        if (R()) {
            this.O = j;
            return j;
        }
        if (this.H == 7 || ((!this.R && !this.o.i()) || !g0(zArr, j, z))) {
            this.P = false;
            this.O = j;
            this.R = false;
            this.K = false;
            if (this.o.i()) {
                jb4[] jb4VarArr = this.x;
                int length = jb4VarArr.length;
                while (i < length) {
                    jb4VarArr[i].q();
                    i++;
                }
                this.o.e();
                return j;
            }
            this.o.f();
            jb4[] jb4VarArr2 = this.x;
            int length2 = jb4VarArr2.length;
            while (i < length2) {
                jb4VarArr2[i].P();
                i++;
            }
        }
        return j;
    }

    public final boolean g0(boolean[] zArr, long j, boolean z) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            jb4 jb4Var = this.x[i];
            if (this.w[i].i() && (jb4Var.z() != 0 || !z)) {
                if (!(this.C ? jb4Var.S(jb4Var.v()) : jb4Var.T(j, this.R)) && (zArr[i] || !this.B)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.vu2
    public boolean h() {
        return this.o.i() && this.q.e();
    }

    public final void h0(xd4 xd4Var) {
        this.E = this.v == null ? xd4Var : new xd4$b(-9223372036854775807L);
        this.F = xd4Var.h();
        boolean z = !this.M && xd4Var.h() == -9223372036854775807L;
        this.G = z;
        this.H = z ? 7 : 1;
        if (this.A) {
            this.g.o(this.F, xd4Var, z);
        } else {
            T();
        }
    }

    @Override // defpackage.vu2
    public long i() {
        if (this.K) {
            this.K = false;
            return this.N;
        }
        if (!this.J) {
            return -9223372036854775807L;
        }
        if (!this.R && O() <= this.Q) {
            return -9223372036854775807L;
        }
        this.J = false;
        return this.N;
    }

    public int i0(int i, long j) throws Throwable {
        if (k0()) {
            return 0;
        }
        U(i);
        jb4 jb4Var = this.x[i];
        int iB = jb4Var.B(j, this.R);
        jb4Var.X(iB);
        if (iB == 0) {
            V(i);
        }
        return iB;
    }

    @Override // defpackage.pd1
    public void j(xd4 xd4Var) {
        this.t.post(new uy3(this, xd4Var));
    }

    public final void j0() {
        vy3$c vy3_c = new vy3$c(this, this.a, this.b, this.p, this, this.q);
        if (this.A) {
            fw3.s(R());
            long j = this.F;
            if (j != -9223372036854775807L && this.O > j) {
                this.R = true;
                this.O = -9223372036854775807L;
                return;
            }
            vy3$c.h(vy3_c, ((xd4) fw3.n(this.E)).c(this.O).a.b, this.O);
            for (jb4 jb4Var : this.x) {
                jb4Var.U(this.O);
            }
            this.O = -9223372036854775807L;
        }
        this.Q = O();
        this.o.l(vy3_c, this, this.d.b(this.H));
    }

    @Override // defpackage.sm2$f
    public void k() {
        for (jb4 jb4Var : this.x) {
            jb4Var.N();
        }
        this.p.release();
    }

    public final boolean k0() {
        return this.J || R();
    }

    @Override // defpackage.vu2
    public void l() throws IOException {
        W();
        if (this.R && !this.A) {
            throw rp3.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // defpackage.pd1
    public void m() {
        this.z = true;
        this.t.post(this.r);
    }

    @Override // defpackage.sm2$b
    public /* bridge */ /* synthetic */ void n(sm2$e sm2_e, long j, long j2, int i) {
        c0((vy3$c) sm2_e, j, j2, i);
    }

    @Override // defpackage.vu2
    public void o(vu2$a vu2_a, long j) {
        this.u = vu2_a;
        if (this.m == null) {
            this.q.f();
            j0();
        } else {
            q(this.l, 3).g(this.m);
            h0(new y82(new long[]{0}, new long[]{0}, -9223372036854775807L));
            m();
            this.O = j;
        }
    }

    @Override // defpackage.vu2
    public e25 p() {
        L();
        return this.D.a;
    }

    @Override // defpackage.pd1
    public g25 q(int i, int i2) {
        return d0(new vy3$f(i, false));
    }

    @Override // defpackage.vu2
    public long r() {
        long jP;
        L();
        if (this.R || this.L == 0) {
            return Long.MIN_VALUE;
        }
        if (R()) {
            return this.O;
        }
        if (this.B) {
            int length = this.x.length;
            jP = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                vy3$g vy3_g = this.D;
                if (vy3_g.b[i] && vy3_g.c[i] && !this.x[i].F()) {
                    jP = Math.min(jP, this.x[i].w());
                }
            }
        } else {
            jP = Long.MAX_VALUE;
        }
        if (jP == Long.MAX_VALUE) {
            jP = P(false);
        }
        return jP == Long.MIN_VALUE ? this.N : jP;
    }

    @Override // defpackage.vu2
    public void s(long j, boolean z) {
        if (this.C) {
            return;
        }
        L();
        if (R()) {
            return;
        }
        boolean[] zArr = this.D.c;
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            this.x[i].p(j, z, zArr[i]);
        }
    }

    @Override // defpackage.sm2$b
    public /* bridge */ /* synthetic */ sm2$c t(sm2$e sm2_e, long j, long j2, IOException iOException, int i) {
        return b0((vy3$c) sm2_e, j, j2, iOException, i);
    }

    @Override // defpackage.jb4$d
    public void u(zr1 zr1Var) {
        this.t.post(this.r);
    }

    @Override // defpackage.vu2
    public void v(long j) {
    }
}
