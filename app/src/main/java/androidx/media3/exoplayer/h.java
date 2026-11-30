package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import com.google.common.collect.v;
import defpackage.ac1;
import defpackage.ai0;
import defpackage.bc1;
import defpackage.bm0;
import defpackage.cb1;
import defpackage.cc1;
import defpackage.cm2;
import defpackage.cv2;
import defpackage.cv2$a;
import defpackage.cv2$b;
import defpackage.db1;
import defpackage.dv3;
import defpackage.e25;
import defpackage.eb1;
import defpackage.eo;
import defpackage.eu2;
import defpackage.f85;
import defpackage.fb1;
import defpackage.fl4;
import defpackage.fp0;
import defpackage.fu2;
import defpackage.fu3;
import defpackage.fu3$b;
import defpackage.fu3$b$a;
import defpackage.fu3$c;
import defpackage.fu3$d;
import defpackage.fu3$e;
import defpackage.gb1;
import defpackage.gf;
import defpackage.h9;
import defpackage.ha5;
import defpackage.hb1;
import defpackage.hu2;
import defpackage.i9;
import defpackage.ib1;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.iz4$c;
import defpackage.jb1;
import defpackage.jc0;
import defpackage.jp4;
import defpackage.k25;
import defpackage.k25$c;
import defpackage.k54;
import defpackage.k95;
import defpackage.kb1;
import defpackage.kf;
import defpackage.kh4;
import defpackage.kh4$a;
import defpackage.kv3;
import defpackage.lb1;
import defpackage.lg;
import defpackage.m25;
import defpackage.m54;
import defpackage.mb1;
import defpackage.mq5;
import defpackage.mz1;
import defpackage.n25;
import defpackage.nb1;
import defpackage.ne5;
import defpackage.nn2;
import defpackage.nq1;
import defpackage.o25;
import defpackage.ob1;
import defpackage.pb1;
import defpackage.qb1;
import defpackage.qz0;
import defpackage.qz0$b;
import defpackage.rb1;
import defpackage.sb1;
import defpackage.sm;
import defpackage.tb1;
import defpackage.ub1;
import defpackage.ud4;
import defpackage.vb1;
import defpackage.wb1;
import defpackage.wc1;
import defpackage.wt3;
import defpackage.x52;
import defpackage.xb1;
import defpackage.xc1;
import defpackage.xm;
import defpackage.xt3;
import defpackage.yb1;
import defpackage.yd4;
import defpackage.yi4;
import defpackage.zb1;
import defpackage.zg5;
import defpackage.zr1;
import defpackage.zt3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h extends eo implements ExoPlayer {
    public final r A;
    public hu2 A0;
    public final ne5 B;
    public xt3 B0;
    public final zg5 C;
    public int C0;
    public final long D;
    public long D0;
    public final s E;
    public final sm F;
    public final jp4 G;
    public final h$g H;
    public final h$c I;
    public final h$c J;
    public int K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public v Q;
    public ud4 R;
    public yd4 S;
    public kh4 T;
    public ExoPlayer$c U;
    public boolean V;
    public fu3$b W;
    public hu2 X;
    public hu2 Y;
    public zr1 Z;
    public zr1 a0;
    public Object b0;
    public final n25 c;
    public Surface c0;
    public final fu3$b d;
    public SurfaceHolder d0;
    public final ai0 e = new ai0();
    public fl4 e0;
    public final Context f;
    public boolean f0;
    public final fu3 g;
    public TextureView g0;
    public final p[] h;
    public int h0;
    public final p[] i;
    public int i0;
    public final m25 j;
    public yi4 j0;
    public final mz1 k;
    public fp0 k0;
    public final i$f l;
    public fp0 l0;
    public final i m;
    public gf m0;
    public final cm2 n;
    public float n0;
    public final CopyOnWriteArraySet o;
    public boolean o0;
    public final iz4$b p;
    public bm0 p0;
    public final List q;
    public boolean q0;
    public final boolean r;
    public boolean r0;
    public final cv2$a s;
    public int s0;
    public final h9 t;
    public boolean t0;
    public final Looper u;
    public boolean u0;
    public final xm v;
    public qz0 v0;
    public final jc0 w;
    public ha5 w0;
    public final h$d x;
    public long x0;
    public final h$e y;
    public long y0;
    public final kf z;
    public long z0;

    static {
        fu2.a("media3.exoplayer");
    }

    public h(ExoPlayer$b exoPlayer$b, fu3 fu3Var) {
        jc0 jc0Var;
        try {
            nn2.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.3] [" + f85.e + "]");
            this.f = exoPlayer$b.a.getApplicationContext();
            this.t = (h9) exoPlayer$b.i.apply(exoPlayer$b.b);
            this.s0 = exoPlayer$b.l;
            this.m0 = exoPlayer$b.m;
            this.h0 = exoPlayer$b.t;
            this.i0 = exoPlayer$b.u;
            this.o0 = exoPlayer$b.r;
            this.D = exoPlayer$b.D;
            h$d h_d = new h$d(this, null);
            this.x = h_d;
            this.y = new h$e(null);
            Handler handler = new Handler(exoPlayer$b.k);
            m54 m54Var = (m54) exoPlayer$b.d.get();
            p[] pVarArrA = m54Var.a(handler, h_d, h_d, h_d, h_d);
            this.h = pVarArrA;
            fw3.s(pVarArrA.length > 0);
            this.i = new p[pVarArrA.length];
            int i = 0;
            while (true) {
                p[] pVarArr = this.i;
                if (i >= pVarArr.length) {
                    break;
                }
                p pVar = this.h[i];
                h$d h_d2 = this.x;
                pVarArr[i] = m54Var.b(pVar, handler, h_d2, h_d2, h_d2, h_d2);
                i++;
            }
            m25 m25Var = (m25) exoPlayer$b.f.get();
            this.j = m25Var;
            this.s = (cv2$a) exoPlayer$b.e.get();
            xm xmVar = (xm) exoPlayer$b.h.get();
            this.v = xmVar;
            this.r = exoPlayer$b.v;
            this.S = exoPlayer$b.w;
            this.x0 = exoPlayer$b.y;
            this.y0 = exoPlayer$b.z;
            this.z0 = exoPlayer$b.A;
            this.R = exoPlayer$b.x;
            this.V = exoPlayer$b.I;
            Looper looper = exoPlayer$b.k;
            this.u = looper;
            jc0 jc0Var2 = exoPlayer$b.b;
            this.w = jc0Var2;
            fu3 fu3Var2 = fu3Var == null ? this : fu3Var;
            this.g = fu3Var2;
            this.n = new cm2(looper, jc0Var2, new jb1(this));
            this.o = new CopyOnWriteArraySet();
            this.q = new ArrayList();
            this.T = new kh4$a(0);
            this.U = ExoPlayer$c.b;
            p[] pVarArr2 = this.h;
            n25 n25Var = new n25(new k54[pVarArr2.length], new xc1[pVarArr2.length], o25.b, null);
            this.c = n25Var;
            this.p = new iz4$b();
            fu3$b fu3_bE = new fu3$b$a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).d(29, m25Var.h()).d(23, exoPlayer$b.s).d(25, exoPlayer$b.s).d(33, exoPlayer$b.s).d(26, exoPlayer$b.s).d(34, exoPlayer$b.s).e();
            this.d = fu3_bE;
            this.W = new fu3$b$a().b(fu3_bE).a(4).a(10).e();
            this.k = jc0Var2.c(looper, null);
            kb1 kb1Var = new kb1(this);
            this.l = kb1Var;
            this.B0 = xt3.k(n25Var);
            this.t.L(fu3Var2, looper);
            dv3 dv3Var = new dv3(exoPlayer$b.N);
            i iVar = new i(this.f, this.h, this.i, m25Var, n25Var, (j) exoPlayer$b.g.get(), xmVar, this.K, this.L, this.t, this.S, exoPlayer$b.B, exoPlayer$b.C, this.V, exoPlayer$b.O, looper, jc0Var2, kb1Var, dv3Var, exoPlayer$b.K, this.U, this.y, exoPlayer$b.Q);
            this.m = iVar;
            Looper looperP = iVar.P();
            this.n0 = 1.0f;
            this.K = 0;
            hu2 hu2Var = hu2.J;
            this.X = hu2Var;
            this.Y = hu2Var;
            this.A0 = hu2Var;
            this.C0 = -1;
            this.p0 = bm0.d;
            this.q0 = true;
            C(this.t);
            xmVar.f(new Handler(looper), this.t);
            t1(this.x);
            long j = exoPlayer$b.c;
            if (j > 0) {
                iVar.H(j);
            }
            int i2 = Build$VERSION.SDK_INT;
            if (i2 >= 31) {
                h$b.b(this.f, this, exoPlayer$b.J, dv3Var);
            }
            sm smVar = new sm(0, looperP, looper, jc0Var2, new lb1(this));
            this.F = smVar;
            smVar.e(new mb1(this));
            kf kfVar = new kf(exoPlayer$b.a, looperP, exoPlayer$b.k, this.x, jc0Var2);
            jc0 jc0Var3 = jc0Var2;
            this.z = kfVar;
            kfVar.d(exoPlayer$b.q);
            if (exoPlayer$b.M) {
                s sVar = exoPlayer$b.P;
                this.E = sVar;
                sVar.b(new ob1(this), this.f, looper, looperP, jc0Var3);
                jc0Var3 = jc0Var3;
            } else {
                this.E = null;
            }
            if (exoPlayer$b.s) {
                jc0 jc0Var4 = jc0Var3;
                jc0Var = jc0Var4;
                this.A = new r(exoPlayer$b.a, this.x, this.m0.b(), looperP, looper, jc0Var4);
            } else {
                jc0Var = jc0Var3;
                this.A = null;
            }
            int i3 = exoPlayer$b.p ? exoPlayer$b.o : (exoPlayer$b.E == Integer.MAX_VALUE || exoPlayer$b.F == Integer.MAX_VALUE || exoPlayer$b.G == Integer.MAX_VALUE || exoPlayer$b.H == Integer.MAX_VALUE) ? 0 : 1;
            ne5 ne5Var = new ne5(exoPlayer$b.a, r16, jc0Var);
            this.B = ne5Var;
            ne5Var.f(i3 != 0);
            zg5 zg5Var = new zg5(exoPlayer$b.a, looperP, jc0Var);
            this.C = zg5Var;
            zg5Var.f(i3 == 2);
            this.v0 = qz0.e;
            this.w0 = ha5.e;
            this.j0 = yi4.c;
            this.H = i2 >= 34 ? new h$g(this, exoPlayer$b.a, null) : null;
            this.I = new h$c(this, 1, null);
            this.J = new h$c(this, 2, null);
            this.G = new jp4(this, this.x, jc0Var, exoPlayer$b.E, exoPlayer$b.F, exoPlayer$b.G, exoPlayer$b.H);
            iVar.z1(this.R);
            iVar.i1(this.m0, exoPlayer$b.n);
            X1(1, 3, this.m0);
            X1(2, 4, Integer.valueOf(this.h0));
            X1(2, 5, Integer.valueOf(this.i0));
            X1(1, 9, Boolean.valueOf(this.o0));
            X1(6, 8, this.y);
            Y1(16, Integer.valueOf(this.s0));
            lg lgVar = exoPlayer$b.j;
            if (lgVar != null) {
                X1(1, 20, lgVar);
            }
        } finally {
            this.e.f();
        }
    }

    public static /* synthetic */ void A0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.F(xt3Var.e);
    }

    public static /* synthetic */ void B0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.C(xt3Var.g);
        fu3_d.a0(xt3Var.g);
    }

    public static /* synthetic */ void C0(h hVar, boolean z) {
        hVar.U1(z);
    }

    public static /* synthetic */ void D0(k25 k25Var, fu3$d fu3_d) {
        fu3_d.Z(k25Var);
    }

    public static /* synthetic */ void E0(h hVar, i$e i_e) {
        hVar.M1(i_e);
    }

    public static /* synthetic */ void F0(fu3$d fu3_d) {
        fu3_d.e0(g.createForUnexpected(new wc1(1), 1003));
    }

    public static /* synthetic */ void G0(hu2 hu2Var, fu3$d fu3_d) {
        fu3_d.k0(hu2Var);
    }

    public static /* synthetic */ void H0(h hVar, i$e i_e) {
        hVar.k.j(new qb1(hVar, i_e));
    }

    public static /* synthetic */ void I0(h hVar, int i, int i2) {
        hVar.T1(i, i2);
    }

    public static /* synthetic */ void J0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.h0(xt3Var.f);
    }

    public static /* synthetic */ h9 K0(h hVar) {
        return hVar.t;
    }

    public static /* synthetic */ zr1 L0(h hVar, zr1 zr1Var) {
        hVar.Z = zr1Var;
        return zr1Var;
    }

    public static long L1(xt3 xt3Var) {
        iz4$c iz4_c = new iz4$c();
        iz4$b iz4_b = new iz4$b();
        xt3Var.a.h(xt3Var.b.a, iz4_b);
        return xt3Var.c == -9223372036854775807L ? xt3Var.a.n(iz4_b.c, iz4_c).c() : iz4_b.o() + xt3Var.c;
    }

    public static /* synthetic */ ha5 M0(h hVar, ha5 ha5Var) {
        hVar.w0 = ha5Var;
        return ha5Var;
    }

    public static /* synthetic */ cm2 N0(h hVar) {
        return hVar.n;
    }

    public static /* synthetic */ Object O0(h hVar) {
        return hVar.b0;
    }

    public static xt3 O1(xt3 xt3Var, int i) {
        xt3 xt3VarH = xt3Var.h(i);
        return (i == 1 || i == 4) ? xt3VarH.b(false) : xt3VarH;
    }

    public static /* synthetic */ fp0 P0(h hVar, fp0 fp0Var) {
        hVar.l0 = fp0Var;
        return fp0Var;
    }

    public static /* synthetic */ zr1 Q0(h hVar, zr1 zr1Var) {
        hVar.a0 = zr1Var;
        return zr1Var;
    }

    public static /* synthetic */ boolean R0(h hVar) {
        return hVar.o0;
    }

    public static /* synthetic */ boolean S0(h hVar, boolean z) {
        hVar.o0 = z;
        return z;
    }

    public static /* synthetic */ sm T0(h hVar) {
        return hVar.F;
    }

    public static /* synthetic */ h$c U0(h hVar) {
        return hVar.I;
    }

    public static /* synthetic */ h$c V0(h hVar) {
        return hVar.J;
    }

    public static /* synthetic */ bm0 W0(h hVar, bm0 bm0Var) {
        hVar.p0 = bm0Var;
        return bm0Var;
    }

    public static /* synthetic */ hu2 X0(h hVar) {
        return hVar.A0;
    }

    public static /* synthetic */ hu2 Y0(h hVar, hu2 hu2Var) {
        hVar.A0 = hu2Var;
        return hu2Var;
    }

    public static /* synthetic */ hu2 Z0(h hVar) {
        return hVar.v1();
    }

    public static /* synthetic */ hu2 a1(h hVar) {
        return hVar.X;
    }

    public static /* synthetic */ hu2 b1(h hVar, hu2 hu2Var) {
        hVar.X = hu2Var;
        return hu2Var;
    }

    public static /* synthetic */ boolean c1(h hVar) {
        return hVar.f0;
    }

    public static /* synthetic */ void d1(h hVar, Object obj) {
        hVar.f2(obj);
    }

    public static /* synthetic */ void e1(h hVar, int i, int i2) {
        hVar.R1(i, i2);
    }

    public static /* synthetic */ void f1(h hVar, SurfaceTexture surfaceTexture) {
        hVar.e2(surfaceTexture);
    }

    public static /* synthetic */ void g1(h hVar, boolean z, int i) {
        hVar.j2(z, i);
    }

    public static /* synthetic */ r h1(h hVar) {
        return hVar.A;
    }

    public static /* synthetic */ qz0 i1(r rVar) {
        return z1(rVar);
    }

    public static /* synthetic */ void j0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.o0(xt3Var.l, xt3Var.m);
    }

    public static /* synthetic */ qz0 j1(h hVar) {
        return hVar.v0;
    }

    public static /* synthetic */ void k0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.e0(xt3Var.f);
    }

    public static /* synthetic */ qz0 k1(h hVar, qz0 qz0Var) {
        hVar.v0 = qz0Var;
        return qz0Var;
    }

    public static /* synthetic */ void l0(int i, int i2, fu3$d fu3_d) {
        fu3_d.T(i, i2);
    }

    public static /* synthetic */ void l1(h hVar) {
        hVar.m2();
    }

    public static /* synthetic */ void m0(int i, fu3$e fu3_e, fu3$e fu3_e2, fu3$d fu3_d) {
        fu3_d.W(i);
        fu3_d.X(fu3_e, fu3_e2, i);
    }

    public static /* synthetic */ void m1(h hVar, g gVar) {
        hVar.h2(gVar);
    }

    public static /* synthetic */ void n0(boolean z, fu3$d fu3_d) {
        fu3_d.I(z);
    }

    public static /* synthetic */ Looper n1(h hVar) {
        return hVar.u;
    }

    public static /* synthetic */ void o0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.j0(xt3Var.l, xt3Var.e);
    }

    public static /* synthetic */ jc0 o1(h hVar) {
        return hVar.w;
    }

    public static /* synthetic */ void p0(int i, fu3$d fu3_d) {
        fu3_d.onRepeatModeChanged(i);
    }

    public static /* synthetic */ boolean p1(h hVar) {
        return hVar.u0;
    }

    public static /* synthetic */ void q0(eu2 eu2Var, int i, fu3$d fu3_d) {
        fu3_d.R(eu2Var, i);
    }

    public static /* synthetic */ void q1(h hVar, int i, int i2, Object obj) {
        hVar.X1(i, i2, obj);
    }

    public static /* synthetic */ void r0(h hVar) {
        hVar.F.g(Integer.valueOf(f85.I(hVar.f)));
    }

    public static /* synthetic */ fp0 r1(h hVar, fp0 fp0Var) {
        hVar.k0 = fp0Var;
        return fp0Var;
    }

    public static /* synthetic */ void s0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.q0(xt3Var.n());
    }

    public static /* synthetic */ void t0(h hVar, fu3$d fu3_d, nq1 nq1Var) {
        fu3_d.g0(hVar.g, new fu3$c(nq1Var));
    }

    public static /* synthetic */ void u0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.B(xt3Var.n);
    }

    public static k25 u1(k25 k25Var, v vVar) {
        k25$c k25_cA = k25Var.a();
        e65 it = vVar.iterator();
        while (it.hasNext()) {
            k25_cA.U(((Integer) it.next()).intValue(), true);
        }
        return k25_cA.J();
    }

    public static /* synthetic */ void v0(xt3 xt3Var, int i, fu3$d fu3_d) {
        fu3_d.l0(xt3Var.a, i);
    }

    public static /* synthetic */ void w0(h hVar, fu3$d fu3_d) {
        fu3_d.n0(hVar.W);
    }

    public static /* synthetic */ void x0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.f0(xt3Var.i.d);
    }

    public static /* synthetic */ void y0(int i, fu3$d fu3_d) {
        fu3_d.b(i);
    }

    public static /* synthetic */ void z0(xt3 xt3Var, fu3$d fu3_d) {
        fu3_d.x(xt3Var.o);
    }

    public static qz0 z1(r rVar) {
        return new qz0$b(0).g(rVar != null ? rVar.j() : 0).f(rVar != null ? rVar.i() : 0).e();
    }

    @Override // defpackage.fu3
    public void A(boolean z) {
        n2();
        if (this.L != z) {
            this.L = z;
            this.m.C1(z);
            this.n.g(9, new tb1(z));
            i2();
            this.n.e();
        }
    }

    public final iz4 A1() {
        return new kv3(this.q, this.T);
    }

    @Override // defpackage.fu3
    public long B() {
        n2();
        return this.z0;
    }

    public final o B1(o$b o_b) {
        int iG1 = G1(this.B0);
        i iVar = this.m;
        iz4 iz4Var = this.B0.a;
        if (iG1 == -1) {
            iG1 = 0;
        }
        return new o(iVar, o_b, iz4Var, iG1, this.w, iVar.P());
    }

    @Override // defpackage.fu3
    public void C(fu3$d fu3_d) {
        this.n.c((fu3$d) fw3.n(fu3_d));
    }

    public final Pair C1(xt3 xt3Var, xt3 xt3Var2, boolean z, int i, boolean z2, boolean z3) {
        iz4 iz4Var = xt3Var2.a;
        iz4 iz4Var2 = xt3Var.a;
        if (iz4Var2.q() && iz4Var.q()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (iz4Var2.q() != iz4Var.q()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (iz4Var.n(iz4Var.h(xt3Var2.b.a, this.p).c, this.b).a.equals(iz4Var2.n(iz4Var2.h(xt3Var.b.a, this.p).c, this.b).a)) {
            if (z && i == 0 && xt3Var2.b.d < xt3Var.b.d) {
                return new Pair(Boolean.TRUE, 0);
            }
            return (z && i == 1 && z3) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            mq5.a();
            return null;
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i2));
    }

    public jc0 D1() {
        return this.w;
    }

    @Override // defpackage.fu3
    public int E() {
        n2();
        if (!this.B0.a.q()) {
            xt3 xt3Var = this.B0;
            return xt3Var.a.b(xt3Var.b.a);
        }
        int i = this.C0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final long E1(xt3 xt3Var) {
        if (!xt3Var.b.b()) {
            return f85.r1(F1(xt3Var));
        }
        xt3Var.a.h(xt3Var.b.a, this.p);
        return xt3Var.c == -9223372036854775807L ? xt3Var.a.n(G1(xt3Var), this.b).b() : this.p.n() + f85.r1(xt3Var.c);
    }

    @Override // defpackage.fu3
    public void F(TextureView textureView) {
        n2();
        if (textureView == null || textureView != this.g0) {
            return;
        }
        w1();
    }

    public final long F1(xt3 xt3Var) {
        if (xt3Var.a.q()) {
            return f85.O0(this.D0);
        }
        long jM = xt3Var.p ? xt3Var.m() : xt3Var.s;
        return xt3Var.b.b() ? jM : V1(xt3Var.a, xt3Var.b, jM);
    }

    @Override // defpackage.fu3
    public ha5 G() {
        n2();
        return this.w0;
    }

    public final int G1(xt3 xt3Var) {
        return xt3Var.a.q() ? this.C0 : xt3Var.a.h(xt3Var.b.a, this.p).c;
    }

    public Looper H1() {
        return this.m.P();
    }

    @Override // defpackage.fu3
    public int I() {
        n2();
        if (a()) {
            return this.B0.b.c;
        }
        return -1;
    }

    public g I1() {
        n2();
        return this.B0.f;
    }

    @Override // defpackage.fu3
    public long J() {
        n2();
        return this.y0;
    }

    public final fu3$e J1(long j) {
        Object obj;
        eu2 eu2Var;
        Object obj2;
        int iN = N();
        int iE = E();
        if (this.B0.a.q()) {
            obj = null;
            eu2Var = null;
            obj2 = null;
        } else {
            xt3 xt3Var = this.B0;
            Object obj3 = xt3Var.b.a;
            xt3Var.a.h(obj3, this.p);
            iE = this.B0.a.b(obj3);
            obj2 = obj3;
            obj = this.B0.a.n(iN, this.b).a;
            eu2Var = this.b.c;
        }
        int i = iE;
        long jR1 = f85.r1(j);
        long jR2 = this.B0.b.b() ? f85.r1(L1(this.B0)) : jR1;
        cv2$b cv2_b = this.B0.b;
        return new fu3$e(obj, iN, eu2Var, obj2, i, jR1, jR2, cv2_b.b, cv2_b.c);
    }

    @Override // defpackage.fu3
    public long K() {
        n2();
        return E1(this.B0);
    }

    public final fu3$e K1(int i, xt3 xt3Var, int i2) {
        int i3;
        int i4;
        Object obj;
        eu2 eu2Var;
        Object obj2;
        long jL1;
        long jL2;
        iz4$b iz4_b = new iz4$b();
        if (xt3Var.a.q()) {
            i3 = i2;
            i4 = i3;
            obj = null;
            eu2Var = null;
            obj2 = null;
        } else {
            Object obj3 = xt3Var.b.a;
            xt3Var.a.h(obj3, iz4_b);
            int i5 = iz4_b.c;
            int iB = xt3Var.a.b(obj3);
            Object obj4 = xt3Var.a.n(i5, this.b).a;
            eu2Var = this.b.c;
            obj2 = obj3;
            i4 = iB;
            obj = obj4;
            i3 = i5;
        }
        cv2$b cv2_b = xt3Var.b;
        if (i == 0) {
            boolean zB = cv2_b.b();
            cv2$b cv2_b2 = xt3Var.b;
            if (zB) {
                jL1 = iz4_b.b(cv2_b2.b, cv2_b2.c);
                jL2 = L1(xt3Var);
            } else {
                jL1 = cv2_b2.e != -1 ? L1(this.B0) : iz4_b.e + iz4_b.d;
                jL2 = jL1;
            }
        } else if (cv2_b.b()) {
            jL1 = xt3Var.s;
            jL2 = L1(xt3Var);
        } else {
            jL1 = iz4_b.e + xt3Var.s;
            jL2 = jL1;
        }
        long jR1 = f85.r1(jL1);
        long jR2 = f85.r1(jL2);
        cv2$b cv2_b3 = xt3Var.b;
        return new fu3$e(obj, i3, eu2Var, obj2, i4, jR1, jR2, cv2_b3.b, cv2_b3.c);
    }

    @Override // defpackage.fu3
    public long L() {
        n2();
        if (!a()) {
            return R();
        }
        xt3 xt3Var = this.B0;
        return xt3Var.k.equals(xt3Var.b) ? f85.r1(this.B0.q) : getDuration();
    }

    public final void M1(i$e i_e) {
        int i;
        long j;
        boolean z;
        long jV1;
        int i2 = this.M - i_e.c;
        this.M = i2;
        boolean z2 = true;
        if (i_e.d) {
            this.N = i_e.e;
            this.O = true;
        }
        if (i2 == 0) {
            iz4 iz4Var = i_e.b.a;
            int iN = -1;
            if (!this.B0.a.q() && iz4Var.q()) {
                this.C0 = -1;
                this.D0 = 0L;
            }
            if (!iz4Var.q()) {
                List listF = ((kv3) iz4Var).F();
                fw3.s(listF.size() == this.q.size());
                for (int i3 = 0; i3 < listF.size(); i3++) {
                    ((h$f) this.q.get(i3)).b((iz4) listF.get(i3));
                }
            }
            long j2 = -9223372036854775807L;
            if (this.O) {
                boolean z3 = i_e.b.a.q() && this.B0.a.q();
                boolean zEquals = i_e.b.b.equals(this.B0.b);
                boolean z4 = i_e.b.d == this.B0.s;
                if (z3 || (zEquals && z4)) {
                    z2 = false;
                }
                if (z2) {
                    iN = N();
                    if (iz4Var.q() || i_e.b.b.b()) {
                        jV1 = i_e.b.d;
                    } else {
                        xt3 xt3Var = i_e.b;
                        jV1 = V1(iz4Var, xt3Var.b, xt3Var.d);
                    }
                    j2 = jV1;
                }
                z = z2;
                long j3 = j2;
                i = iN;
                j = j3;
            } else {
                i = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.O = false;
            k2(i_e.b, 1, z, this.N, j, i, false);
        }
    }

    @Override // defpackage.fu3
    public int N() {
        n2();
        int iG1 = G1(this.B0);
        if (iG1 == -1) {
            return 0;
        }
        return iG1;
    }

    public boolean N1() {
        n2();
        return this.B0.p;
    }

    @Override // defpackage.fu3
    public void O(fu3$d fu3_d) {
        n2();
        this.n.i((fu3$d) fw3.n(fu3_d));
    }

    @Override // defpackage.fu3
    public void P(SurfaceView surfaceView) {
        n2();
        x1(surfaceView == null ? null : surfaceView.getHolder());
    }

    public final xt3 P1(xt3 xt3Var, iz4 iz4Var, Pair pair) {
        fw3.d(iz4Var.q() || pair != null);
        iz4 iz4Var2 = xt3Var.a;
        long jE1 = E1(xt3Var);
        xt3 xt3VarJ = xt3Var.j(iz4Var);
        if (iz4Var.q()) {
            cv2$b cv2_bL = xt3.l();
            long jO0 = f85.O0(this.D0);
            xt3 xt3VarC = xt3VarJ.d(cv2_bL, jO0, jO0, jO0, 0L, e25.d, this.c, com.google.common.collect.p.of()).c(cv2_bL);
            xt3VarC.q = xt3VarC.s;
            return xt3VarC;
        }
        Object obj = xt3VarJ.b.a;
        boolean zEquals = obj.equals(((Pair) f85.h(pair)).first);
        cv2$b cv2_b = !zEquals ? new cv2$b(pair.first) : xt3VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jO1 = f85.O0(jE1);
        if (!iz4Var2.q()) {
            jO1 -= iz4Var2.h(obj, this.p).o();
            if (zEquals && jO1 - jLongValue == 1 && jO1 == iz4Var2.h(obj, this.p).d) {
                jO1--;
            }
        }
        if (!zEquals || jLongValue < jO1) {
            cv2$b cv2_b2 = cv2_b;
            fw3.s(!cv2_b2.b());
            xt3 xt3VarC2 = xt3VarJ.d(cv2_b2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? e25.d : xt3VarJ.h, !zEquals ? this.c : xt3VarJ.i, !zEquals ? com.google.common.collect.p.of() : xt3VarJ.j).c(cv2_b2);
            xt3VarC2.q = jLongValue;
            return xt3VarC2;
        }
        if (jLongValue != jO1) {
            cv2$b cv2_b3 = cv2_b;
            fw3.s(!cv2_b3.b());
            long jMax = Math.max(0L, xt3VarJ.r - (jLongValue - jO1));
            long j = xt3VarJ.q;
            if (xt3VarJ.k.equals(xt3VarJ.b)) {
                j = jLongValue + jMax;
            }
            xt3 xt3VarD = xt3VarJ.d(cv2_b3, jLongValue, jLongValue, jLongValue, jMax, xt3VarJ.h, xt3VarJ.i, xt3VarJ.j);
            xt3VarD.q = j;
            return xt3VarD;
        }
        int iB = iz4Var.b(xt3VarJ.k.a);
        if (iB != -1 && iz4Var.f(iB, this.p).c == iz4Var.h(cv2_b.a, this.p).c) {
            return xt3VarJ;
        }
        iz4Var.h(cv2_b.a, this.p);
        boolean zB = cv2_b.b();
        iz4$b iz4_b = this.p;
        long jB = zB ? iz4_b.b(cv2_b.b, cv2_b.c) : iz4_b.d;
        cv2$b cv2_b4 = cv2_b;
        xt3 xt3VarC3 = xt3VarJ.d(cv2_b4, xt3VarJ.s, xt3VarJ.s, xt3VarJ.d, jB - xt3VarJ.s, xt3VarJ.h, xt3VarJ.i, xt3VarJ.j).c(cv2_b4);
        xt3VarC3.q = jB;
        return xt3VarC3;
    }

    @Override // defpackage.fu3
    public boolean Q() {
        n2();
        return this.L;
    }

    public final Pair Q1(iz4 iz4Var, int i, long j) {
        if (iz4Var.q()) {
            this.C0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.D0 = j;
            return null;
        }
        if (i == -1 || i >= iz4Var.p()) {
            i = iz4Var.a(this.L);
            j = iz4Var.n(i, this.b).b();
        }
        return iz4Var.j(this.b, this.p, i, f85.O0(j));
    }

    @Override // defpackage.fu3
    public long R() {
        n2();
        if (this.B0.a.q()) {
            return this.D0;
        }
        xt3 xt3Var = this.B0;
        if (xt3Var.k.d != xt3Var.b.d) {
            return xt3Var.a.n(N(), this.b).d();
        }
        long j = xt3Var.q;
        if (this.B0.k.b()) {
            xt3 xt3Var2 = this.B0;
            iz4$b iz4_bH = xt3Var2.a.h(xt3Var2.k.a, this.p);
            long jF = iz4_bH.f(this.B0.k.b);
            j = jF == Long.MIN_VALUE ? iz4_bH.d : jF;
        }
        xt3 xt3Var3 = this.B0;
        return f85.r1(V1(xt3Var3.a, xt3Var3.k, j));
    }

    public final void R1(int i, int i2) {
        if (i == this.j0.b() && i2 == this.j0.a()) {
            return;
        }
        this.j0 = new yi4(i, i2);
        this.n.j(24, new pb1(i, i2));
        X1(2, 14, new yi4(i, i2));
    }

    public final void S1() {
        xt3 xt3Var = this.B0;
        j2(xt3Var.l, xt3Var.m);
    }

    public final void T1(int i, int i2) {
        n2();
        X1(1, 10, Integer.valueOf(i2));
        X1(2, 10, Integer.valueOf(i2));
        this.n.j(21, new sb1(i2));
    }

    @Override // defpackage.fu3
    public hu2 U() {
        n2();
        return this.X;
    }

    public final void U1(boolean z) {
        if (this.u0) {
            return;
        }
        if (!z) {
            S1();
        } else if (this.B0.n == 3) {
            S1();
        }
    }

    @Override // defpackage.fu3
    public long V() {
        n2();
        return f85.r1(F1(this.B0));
    }

    public final long V1(iz4 iz4Var, cv2$b cv2_b, long j) {
        iz4Var.h(cv2_b.a, this.p);
        return j + this.p.o();
    }

    @Override // defpackage.fu3
    public long W() {
        n2();
        return this.x0;
    }

    public final void W1() {
        if (this.e0 != null) {
            B1(this.y).m(10000).l(null).k();
            this.e0.g(this.x);
            this.e0 = null;
        }
        TextureView textureView = this.g0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.x) {
                nn2.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.g0.setSurfaceTextureListener(null);
            }
            this.g0 = null;
        }
        SurfaceHolder surfaceHolder = this.d0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.x);
            this.d0 = null;
        }
    }

    public final void X1(int i, int i2, Object obj) {
        for (p pVar : this.h) {
            if (i == -1 || pVar.f() == i) {
                B1(pVar).m(i2).l(obj).k();
            }
        }
        for (p pVar2 : this.i) {
            if (pVar2 != null && (i == -1 || pVar2.f() == i)) {
                B1(pVar2).m(i2).l(obj).k();
            }
        }
    }

    public final void Y1(int i, Object obj) {
        X1(-1, i, obj);
    }

    public final List Z1(List list, int i) {
        this.q.clear();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            n$c n_c = new n$c((cv2) list.get(i2), this.r);
            arrayList.add(n_c);
            this.q.add(i2, new h$f(n_c.b, n_c.a));
        }
        this.T = this.T.f(arrayList.size(), i);
        return arrayList;
    }

    @Override // defpackage.fu3
    public boolean a() {
        n2();
        return this.B0.b.b();
    }

    public void a2(List list) {
        n2();
        b2(list, true);
    }

    @Override // defpackage.fu3
    public zt3 b() {
        n2();
        return this.B0.o;
    }

    public void b2(List list, boolean z) {
        n2();
        c2(list, -1, -9223372036854775807L, z);
    }

    @Override // defpackage.fu3
    public void c(zt3 zt3Var) {
        n2();
        if (zt3Var == null) {
            zt3Var = zt3.d;
        }
        if (this.B0.o.equals(zt3Var)) {
            return;
        }
        xt3 xt3VarG = this.B0.g(zt3Var);
        this.M++;
        this.m.s1(zt3Var);
        k2(xt3VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void c2(List list, int i, long j, boolean z) {
        long j2;
        int iA;
        int i2;
        int iG1 = G1(this.B0);
        long jV = V();
        this.M++;
        List listZ1 = Z1(list, i);
        iz4 iz4VarA1 = A1();
        if (!iz4VarA1.q() && i >= iz4VarA1.p()) {
            throw new x52(iz4VarA1, i, j);
        }
        if (z) {
            j2 = -9223372036854775807L;
            iA = iz4VarA1.a(this.L);
        } else if (i == -1) {
            iA = iG1;
            j2 = jV;
        } else {
            j2 = j;
            iA = i;
        }
        xt3 xt3VarP1 = P1(this.B0, iz4VarA1, Q1(iz4VarA1, iA, j2));
        if (xt3VarP1.e == 1) {
            i2 = 1;
        } else {
            i2 = 4;
            if (!iz4VarA1.q()) {
                if (iA == -1) {
                    i2 = xt3VarP1.e;
                } else if (iA < iz4VarA1.p()) {
                    i2 = 2;
                }
            }
        }
        xt3 xt3VarO1 = O1(xt3VarP1, i2);
        this.m.n1(listZ1, iA, f85.O0(j2), this.T);
        k2(xt3VarO1, 0, (this.B0.b.a.equals(xt3VarO1.b.a) || this.B0.a.q()) ? false : true, 4, F1(xt3VarO1), -1, false);
    }

    @Override // defpackage.fu3
    public long d() {
        n2();
        return f85.r1(this.B0.r);
    }

    @Override // defpackage.eo
    public void d0(int i, long j, int i2, boolean z) {
        n2();
        if (i == -1) {
            return;
        }
        fw3.d(i >= 0);
        iz4 iz4Var = this.B0.a;
        if (iz4Var.q() || i < iz4Var.p()) {
            this.t.H();
            this.M++;
            if (a()) {
                nn2.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                i$e i_e = new i$e(this.B0);
                i_e.b(1);
                this.l.a(i_e);
                return;
            }
            xt3 xt3VarO1 = this.B0;
            int i3 = xt3VarO1.e;
            if (i3 == 3 || (i3 == 4 && !iz4Var.q())) {
                xt3VarO1 = O1(this.B0, 2);
            }
            int iN = N();
            xt3 xt3VarP1 = P1(xt3VarO1, iz4Var, Q1(iz4Var, i, j));
            this.m.Z0(iz4Var, i, f85.O0(j));
            k2(xt3VarP1, 0, true, 1, F1(xt3VarP1), iN, z);
        }
    }

    public final void d2(SurfaceHolder surfaceHolder) {
        this.f0 = false;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.d0.getSurface();
        if (surface == null || !surface.isValid()) {
            R1(0, 0);
        } else {
            Rect surfaceFrame = this.d0.getSurfaceFrame();
            R1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void e2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        f2(surface);
        this.c0 = surface;
    }

    @Override // defpackage.fu3
    public void f(SurfaceView surfaceView) {
        n2();
        if (surfaceView instanceof k95) {
            W1();
            f2(surfaceView);
            d2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof fl4)) {
                g2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            W1();
            this.e0 = (fl4) surfaceView;
            B1(this.y).m(10000).l(this.e0).k();
            this.e0.d(this.x);
            f2(this.e0.getVideoSurface());
            d2(surfaceView.getHolder());
        }
    }

    public final void f2(Object obj) {
        Object obj2 = this.b0;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        boolean zH1 = this.m.H1(obj, z ? this.D : -9223372036854775807L);
        if (z) {
            Object obj3 = this.b0;
            Surface surface = this.c0;
            if (obj3 == surface) {
                surface.release();
                this.c0 = null;
            }
        }
        this.b0 = obj;
        if (zH1) {
            return;
        }
        h2(g.createForUnexpected(new wc1(3), 1003));
    }

    @Override // defpackage.fu3
    public void g(k25 k25Var) {
        k25 k25VarU1;
        n2();
        if (this.j.h()) {
            k25 k25VarU = u();
            if (this.P) {
                this.Q = k25Var.I;
                k25VarU1 = u1(k25Var, this.R.a);
            } else {
                k25VarU1 = k25Var;
            }
            if (!k25VarU1.equals(this.j.c())) {
                this.j.m(k25VarU1);
            }
            if (k25VarU.equals(k25Var)) {
                return;
            }
            this.n.j(19, new ub1(k25Var));
        }
    }

    public void g2(SurfaceHolder surfaceHolder) {
        n2();
        if (surfaceHolder == null) {
            w1();
            return;
        }
        W1();
        this.f0 = true;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            f2(null);
            R1(0, 0);
        } else {
            f2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            R1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // defpackage.fu3
    public long getDuration() {
        n2();
        if (!a()) {
            return D();
        }
        xt3 xt3Var = this.B0;
        cv2$b cv2_b = xt3Var.b;
        xt3Var.a.h(cv2_b.a, this.p);
        return f85.r1(this.p.b(cv2_b.b, cv2_b.c));
    }

    @Override // defpackage.fu3
    public int getPlaybackState() {
        n2();
        return this.B0.e;
    }

    @Override // defpackage.fu3
    public int getRepeatMode() {
        n2();
        return this.K;
    }

    public final void h2(g gVar) {
        xt3 xt3Var = this.B0;
        xt3 xt3VarC = xt3Var.c(xt3Var.b);
        xt3VarC.q = xt3VarC.s;
        xt3VarC.r = 0L;
        xt3 xt3VarO1 = O1(xt3VarC, 1);
        if (gVar != null) {
            xt3VarO1 = xt3VarO1.f(gVar);
        }
        this.M++;
        this.m.R1();
        k2(xt3VarO1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.fu3
    public /* bridge */ /* synthetic */ wt3 i() {
        return I1();
    }

    public final void i2() {
        fu3$b fu3_b = this.W;
        fu3$b fu3_bN = f85.N(this.g, this.d);
        this.W = fu3_bN;
        if (fu3_bN.equals(fu3_b)) {
            return;
        }
        this.n.g(13, new rb1(this));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        n2();
        return this.P;
    }

    @Override // defpackage.fu3
    public void j(boolean z) {
        n2();
        j2(z, 1);
    }

    public final void j2(boolean z, int i) {
        int iY1 = y1(z);
        xt3 xt3VarA = this.B0;
        if (xt3VarA.l == z && xt3VarA.n == iY1 && xt3VarA.m == i) {
            return;
        }
        this.M++;
        if (xt3VarA.p) {
            xt3VarA = xt3VarA.a();
        }
        xt3 xt3VarE = xt3VarA.e(z, i, iY1);
        this.m.q1(z, i, iY1);
        k2(xt3VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.fu3
    public o25 k() {
        n2();
        return this.B0.i.d;
    }

    public final void k2(xt3 xt3Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        xt3 xt3Var2 = this.B0;
        this.B0 = xt3Var;
        boolean zEquals = xt3Var2.a.equals(xt3Var.a);
        Pair pairC1 = C1(xt3Var, xt3Var2, z, i2, !zEquals, z2);
        boolean zBooleanValue = ((Boolean) pairC1.first).booleanValue();
        int iIntValue = ((Integer) pairC1.second).intValue();
        eu2 eu2Var = null;
        if (zBooleanValue) {
            if (!xt3Var.a.q()) {
                eu2Var = xt3Var.a.n(xt3Var.a.h(xt3Var.b.a, this.p).c, this.b).c;
            }
            this.A0 = hu2.J;
        }
        if (zBooleanValue || !xt3Var2.j.equals(xt3Var.j)) {
            this.A0 = this.A0.a().O(xt3Var.j).K();
        }
        hu2 hu2VarV1 = v1();
        boolean zEquals2 = hu2VarV1.equals(this.X);
        this.X = hu2VarV1;
        boolean z3 = xt3Var2.l != xt3Var.l;
        boolean z4 = xt3Var2.e != xt3Var.e;
        if (z4 || z3) {
            m2();
        }
        boolean z5 = xt3Var2.g;
        boolean z6 = xt3Var.g;
        boolean z7 = z5 != z6;
        if (z7) {
            l2(z6);
        }
        if (!zEquals) {
            this.n.g(0, new cb1(xt3Var, i));
        }
        if (z) {
            this.n.g(11, new yb1(i2, K1(i2, xt3Var2, i3), J1(j)));
        }
        if (zBooleanValue) {
            this.n.g(1, new zb1(eu2Var, iIntValue));
        }
        if (xt3Var2.f != xt3Var.f) {
            this.n.g(10, new ac1(xt3Var));
            if (xt3Var.f != null) {
                this.n.g(10, new bc1(xt3Var));
            }
        }
        n25 n25Var = xt3Var2.i;
        n25 n25Var2 = xt3Var.i;
        if (n25Var != n25Var2) {
            this.j.i(n25Var2.e);
            this.n.g(2, new cc1(xt3Var));
        }
        if (!zEquals2) {
            this.n.g(14, new db1(this.X));
        }
        if (z7) {
            this.n.g(3, new eb1(xt3Var));
        }
        if (z4 || z3) {
            this.n.g(-1, new fb1(xt3Var));
        }
        if (z4) {
            this.n.g(4, new gb1(xt3Var));
        }
        if (z3 || xt3Var2.m != xt3Var.m) {
            this.n.g(5, new nb1(xt3Var));
        }
        if (xt3Var2.n != xt3Var.n) {
            this.n.g(6, new vb1(xt3Var));
        }
        if (xt3Var2.n() != xt3Var.n()) {
            this.n.g(7, new wb1(xt3Var));
        }
        if (!xt3Var2.o.equals(xt3Var.o)) {
            this.n.g(12, new xb1(xt3Var));
        }
        i2();
        this.n.e();
        if (xt3Var2.p != xt3Var.p) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((ExoPlayer$a) it.next()).I(xt3Var.p);
            }
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void l(cv2 cv2Var) {
        n2();
        a2(Collections.singletonList(cv2Var));
    }

    public final void m2() {
        int playbackState = getPlaybackState();
        boolean z = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean zN1 = N1();
                ne5 ne5Var = this.B;
                if (z() && !zN1) {
                    z = true;
                }
                ne5Var.g(z);
                this.C.g(z());
                return;
            }
            if (playbackState != 4) {
                mq5.a();
                return;
            }
        }
        this.B.g(false);
        this.C.g(false);
    }

    @Override // defpackage.fu3
    public bm0 n() {
        n2();
        return this.p0;
    }

    public final void n2() {
        this.e.b();
        if (Thread.currentThread() != t().getThread()) {
            String strF = f85.F("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), t().getThread().getName());
            if (this.q0) {
                uk5.a(strF);
            } else {
                nn2.i("ExoPlayerImpl", strF, this.r0 ? null : new IllegalStateException());
                this.r0 = true;
            }
        }
    }

    @Override // defpackage.fu3
    public int o() {
        n2();
        if (a()) {
            return this.B0.b.b;
        }
        return -1;
    }

    @Override // defpackage.fu3
    public void prepare() {
        n2();
        xt3 xt3Var = this.B0;
        if (xt3Var.e != 1) {
            return;
        }
        xt3 xt3VarF = xt3Var.f(null);
        xt3 xt3VarO1 = O1(xt3VarF, xt3VarF.a.q() ? 4 : 2);
        this.M++;
        this.m.H0();
        k2(xt3VarO1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.fu3
    public int r() {
        n2();
        return this.B0.n;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void release() {
        nn2.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.3] [" + f85.e + "] [" + fu2.b() + "]");
        n2();
        this.z.d(false);
        r rVar = this.A;
        if (rVar != null) {
            rVar.l();
        }
        this.B.g(false);
        this.C.g(false);
        s sVar = this.E;
        if (sVar != null) {
            sVar.e();
        }
        h$g h_g = this.H;
        if (h_g != null && Build$VERSION.SDK_INT >= 34) {
            h$g.b(h_g);
        }
        this.G.j();
        if (!this.m.J0()) {
            this.n.j(10, new hb1());
        }
        this.n.h();
        this.k.f(null);
        this.v.g(this.t);
        xt3 xt3VarA = this.B0;
        if (xt3VarA.p) {
            xt3VarA = xt3VarA.a();
            this.B0 = xt3VarA;
        }
        xt3 xt3VarO1 = O1(xt3VarA, 1);
        this.B0 = xt3VarO1;
        xt3 xt3VarC = xt3VarO1.c(xt3VarO1.b);
        this.B0 = xt3VarC;
        xt3VarC.q = xt3VarC.s;
        this.B0.r = 0L;
        this.t.release();
        W1();
        Surface surface = this.c0;
        if (surface != null) {
            surface.release();
            this.c0 = null;
        }
        if (this.t0) {
            ch5.a(fw3.n((Object) null));
            throw null;
        }
        this.p0 = bm0.d;
        this.u0 = true;
    }

    @Override // defpackage.fu3
    public iz4 s() {
        n2();
        return this.B0.a;
    }

    public void s1(i9 i9Var) {
        this.t.i0((i9) fw3.n(i9Var));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        n2();
        X1(4, 15, imageOutput);
    }

    @Override // defpackage.fu3
    public void setRepeatMode(int i) {
        n2();
        if (this.K != i) {
            this.K = i;
            this.m.v1(i);
            this.n.g(8, new ib1(i));
            i2();
            this.n.e();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z) {
        k25 k25VarJ;
        n2();
        if (z == this.P) {
            return;
        }
        this.P = z;
        if (!this.R.a.isEmpty() && this.j.h()) {
            k25 k25VarC = this.j.c();
            if (z) {
                this.Q = k25VarC.I;
                k25VarJ = u1(k25VarC, this.R.a);
            } else {
                k25VarJ = k25VarC.a().O(this.Q).J();
                this.Q = null;
            }
            if (!k25VarJ.equals(k25VarC)) {
                this.j.m(k25VarJ);
            }
        }
        this.m.x1(z);
        S1();
    }

    @Override // defpackage.fu3
    public Looper t() {
        return this.u;
    }

    public void t1(ExoPlayer$a exoPlayer$a) {
        this.o.add(exoPlayer$a);
    }

    @Override // defpackage.fu3
    public k25 u() {
        n2();
        k25 k25VarC = this.j.c();
        return this.P ? k25VarC.a().O(this.Q).J() : k25VarC;
    }

    public final hu2 v1() {
        iz4 iz4VarS = s();
        if (iz4VarS.q()) {
            return this.A0;
        }
        return this.A0.a().M(iz4VarS.n(N(), this.b).c.e).K();
    }

    @Override // defpackage.fu3
    public void w(TextureView textureView) {
        n2();
        if (textureView == null) {
            w1();
            return;
        }
        W1();
        this.g0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            nn2.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            f2(null);
            R1(0, 0);
        } else {
            e2(surfaceTexture);
            R1(textureView.getWidth(), textureView.getHeight());
        }
    }

    public void w1() {
        n2();
        W1();
        f2(null);
        R1(0, 0);
    }

    public void x1(SurfaceHolder surfaceHolder) {
        n2();
        if (surfaceHolder == null || surfaceHolder != this.d0) {
            return;
        }
        w1();
    }

    @Override // defpackage.fu3
    public fu3$b y() {
        n2();
        return this.W;
    }

    public final int y1(boolean z) {
        if (this.P) {
            return 4;
        }
        s sVar = this.E;
        if (sVar == null || sVar.a()) {
            return (this.B0.n != 1 || z) ? 0 : 1;
        }
        return 3;
    }

    @Override // defpackage.fu3
    public boolean z() {
        n2();
        return this.B0.l;
    }

    public final void l2(boolean z) {
    }
}
