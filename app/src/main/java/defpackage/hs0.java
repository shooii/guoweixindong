package defpackage;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.exoplayer.g;
import com.amap.api.services.core.AMapException;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hs0 implements h9 {
    public final jc0 a;
    public final iz4$b b;
    public final iz4$c c;
    public final hs0$a d;
    public final SparseArray e;
    public cm2 f = new cm2(f85.T());
    public fu3 g;
    public mz1 h;
    public boolean i;

    public hs0(jc0 jc0Var) {
        this.a = (jc0) fw3.n(jc0Var);
        iz4$b iz4_b = new iz4$b();
        this.b = iz4_b;
        this.c = new iz4$c();
        this.d = new hs0$a(iz4_b);
        this.e = new SparseArray();
    }

    public static /* synthetic */ void A0(i9$a i9_a, String str, i9 i9Var) {
        i9Var.I(i9_a, str);
    }

    public static /* synthetic */ void A1(i9$a i9_a, Exception exc, i9 i9Var) {
        i9Var.d(i9_a, exc);
    }

    public static /* synthetic */ void B0(i9$a i9_a, i9 i9Var) {
        i9Var.H(i9_a);
    }

    public static /* synthetic */ void B1(i9$a i9_a, int i, i9 i9Var) {
        i9Var.O(i9_a, i);
    }

    public static /* synthetic */ void C0(i9$a i9_a, hu2 hu2Var, i9 i9Var) {
        i9Var.p0(i9_a, hu2Var);
    }

    public static /* synthetic */ void C1(i9$a i9_a, i9 i9Var) {
        i9Var.M(i9_a);
    }

    public static /* synthetic */ void D0(i9$a i9_a, ha5 ha5Var, i9 i9Var) {
        i9Var.t(i9_a, ha5Var);
        i9Var.v(i9_a, ha5Var.a, ha5Var.b, 0, ha5Var.d);
    }

    public static /* synthetic */ void D1(i9$a i9_a, boolean z, i9 i9Var) {
        i9Var.c(i9_a, z);
    }

    public static /* synthetic */ void E0(i9$a i9_a, om2 om2Var, gu2 gu2Var, int i, i9 i9Var) {
        i9Var.n(i9_a, om2Var, gu2Var);
        i9Var.p(i9_a, om2Var, gu2Var, i);
    }

    public static /* synthetic */ void F0(i9$a i9_a, Object obj, long j, i9 i9Var) {
        i9Var.y(i9_a, obj, j);
    }

    public static /* synthetic */ void G0(i9$a i9_a, int i, i9 i9Var) {
        i9Var.K(i9_a, i);
    }

    public static /* synthetic */ void H0(i9$a i9_a, om2 om2Var, gu2 gu2Var, i9 i9Var) {
        i9Var.C(i9_a, om2Var, gu2Var);
    }

    public static /* synthetic */ void I0(i9$a i9_a, int i, long j, i9 i9Var) {
        i9Var.m0(i9_a, i, j);
    }

    public static /* synthetic */ void J0(i9$a i9_a, fp0 fp0Var, i9 i9Var) {
        i9Var.U(i9_a, fp0Var);
    }

    public static /* synthetic */ void K0(i9$a i9_a, o25 o25Var, i9 i9Var) {
        i9Var.r0(i9_a, o25Var);
    }

    public static /* synthetic */ void L0(i9$a i9_a, zr1 zr1Var, mp0 mp0Var, i9 i9Var) {
        i9Var.i0(i9_a, zr1Var, mp0Var);
    }

    public static /* synthetic */ void M0(i9$a i9_a, qz0 qz0Var, i9 i9Var) {
        i9Var.Q(i9_a, qz0Var);
    }

    public static /* synthetic */ void N0(hs0 hs0Var, fu3 fu3Var, i9 i9Var, nq1 nq1Var) {
        i9Var.x0(fu3Var, new i9$b(nq1Var, hs0Var.e));
    }

    public static /* synthetic */ void O0(i9$a i9_a, Exception exc, i9 i9Var) {
        i9Var.P(i9_a, exc);
    }

    public static /* synthetic */ void P0(i9$a i9_a, wx2 wx2Var, i9 i9Var) {
        i9Var.l(i9_a, wx2Var);
    }

    public static /* synthetic */ void Q0(i9$a i9_a, int i, i9 i9Var) {
        i9Var.R(i9_a, i);
    }

    public static /* synthetic */ void R0(i9$a i9_a, boolean z, i9 i9Var) {
        i9Var.t0(i9_a, z);
        i9Var.n0(i9_a, z);
    }

    public static /* synthetic */ void S0(i9$a i9_a, boolean z, int i, i9 i9Var) {
        i9Var.o0(i9_a, z, i);
    }

    public static /* synthetic */ void T0(i9$a i9_a, zt3 zt3Var, i9 i9Var) {
        i9Var.i(i9_a, zt3Var);
    }

    public static /* synthetic */ void U0(i9$a i9_a, gu2 gu2Var, i9 i9Var) {
        i9Var.h0(i9_a, gu2Var);
    }

    public static /* synthetic */ void V0(i9$a i9_a, int i, i9 i9Var) {
        i9Var.u0(i9_a, i);
    }

    public static /* synthetic */ void W0(i9$a i9_a, eh$a eh_a, i9 i9Var) {
        i9Var.s(i9_a, eh_a);
    }

    public static /* synthetic */ void X0(i9$a i9_a, List list, i9 i9Var) {
        i9Var.f(i9_a, list);
    }

    public static /* synthetic */ void Y0(i9$a i9_a, boolean z, i9 i9Var) {
        i9Var.g(i9_a, z);
    }

    public static /* synthetic */ void Z0(i9$a i9_a, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z, i9 i9Var) {
        i9Var.j(i9_a, om2Var, gu2Var, iOException, z);
    }

    public static /* synthetic */ void a1(i9$a i9_a, int i, fu3$e fu3_e, fu3$e fu3_e2, i9 i9Var) {
        i9Var.D(i9_a, i);
        i9Var.h(i9_a, fu3_e, fu3_e2, i);
    }

    public static /* synthetic */ void b1(i9$a i9_a, int i, int i2, i9 i9Var) {
        i9Var.q(i9_a, i, i2);
    }

    public static /* synthetic */ void c1(i9$a i9_a, long j, int i, i9 i9Var) {
        i9Var.k(i9_a, j, i);
    }

    public static /* synthetic */ void d1(hs0 hs0Var) {
        hs0Var.M1();
    }

    public static /* synthetic */ void e1(i9$a i9_a, wt3 wt3Var, i9 i9Var) {
        i9Var.b(i9_a, wt3Var);
    }

    public static /* synthetic */ void f1(i9$a i9_a, int i, i9 i9Var) {
        i9Var.c0(i9_a, i);
    }

    public static /* synthetic */ void g1(i9$a i9_a, boolean z, i9 i9Var) {
        i9Var.F(i9_a, z);
    }

    public static /* synthetic */ void h1(i9$a i9_a, i9 i9Var) {
        i9Var.l0(i9_a);
    }

    public static /* synthetic */ void i1(i9$a i9_a, eh$a eh_a, i9 i9Var) {
        i9Var.Y(i9_a, eh_a);
    }

    public static /* synthetic */ void j1(i9$a i9_a, fp0 fp0Var, i9 i9Var) {
        i9Var.q0(i9_a, fp0Var);
    }

    public static /* synthetic */ void k1(i9$a i9_a, om2 om2Var, gu2 gu2Var, i9 i9Var) {
        i9Var.e0(i9_a, om2Var, gu2Var);
    }

    public static /* synthetic */ void l1(i9$a i9_a, String str, long j, long j2, i9 i9Var) {
        i9Var.X(i9_a, str, j);
        i9Var.N(i9_a, str, j2, j);
    }

    public static /* synthetic */ void m1(i9$a i9_a, i9 i9Var) {
        i9Var.o(i9_a);
    }

    public static /* synthetic */ void n1(i9$a i9_a, fu3$b fu3_b, i9 i9Var) {
        i9Var.k0(i9_a, fu3_b);
    }

    public static /* synthetic */ void o1(i9$a i9_a, Exception exc, i9 i9Var) {
        i9Var.s0(i9_a, exc);
    }

    public static /* synthetic */ void p1(i9$a i9_a, ii2 ii2Var, i9 i9Var) {
        i9Var.a(i9_a);
        i9Var.w(i9_a, ii2Var);
    }

    public static /* synthetic */ void q1(i9$a i9_a, i9 i9Var) {
        i9Var.v0(i9_a);
    }

    public static /* synthetic */ void r0(i9$a i9_a, k25 k25Var, i9 i9Var) {
        i9Var.d0(i9_a, k25Var);
    }

    public static /* synthetic */ void r1(i9$a i9_a, int i, long j, long j2, i9 i9Var) {
        i9Var.f0(i9_a, i, j, j2);
    }

    public static /* synthetic */ void s0(i9$a i9_a, Exception exc, i9 i9Var) {
        i9Var.e(i9_a, exc);
    }

    public static /* synthetic */ void s1(i9$a i9_a, int i, i9 i9Var) {
        i9Var.S(i9_a, i);
    }

    public static /* synthetic */ void t0(i9$a i9_a, int i, long j, long j2, i9 i9Var) {
        i9Var.g0(i9_a, i, j, j2);
    }

    public static /* synthetic */ void t1(i9$a i9_a, int i, boolean z, i9 i9Var) {
        i9Var.j0(i9_a, i, z);
    }

    public static /* synthetic */ void u0(i9$a i9_a, String str, long j, long j2, i9 i9Var) {
        i9Var.E(i9_a, str, j);
        i9Var.T(i9_a, str, j2, j);
    }

    public static /* synthetic */ void u1(i9$a i9_a, bm0 bm0Var, i9 i9Var) {
        i9Var.B(i9_a, bm0Var);
    }

    public static /* synthetic */ void v0(i9$a i9_a, int i, i9 i9Var) {
        i9Var.L(i9_a);
        i9Var.b0(i9_a, i);
    }

    public static /* synthetic */ void v1(i9$a i9_a, long j, i9 i9Var) {
        i9Var.m(i9_a, j);
    }

    public static /* synthetic */ void w0(i9$a i9_a, wt3 wt3Var, i9 i9Var) {
        i9Var.w0(i9_a, wt3Var);
    }

    public static /* synthetic */ void w1(i9$a i9_a, int i, int i2, boolean z, i9 i9Var) {
        i9Var.Z(i9_a, i, i2, z);
    }

    public static /* synthetic */ void x0(i9$a i9_a, fp0 fp0Var, i9 i9Var) {
        i9Var.a0(i9_a, fp0Var);
    }

    public static /* synthetic */ void x1(i9$a i9_a, eu2 eu2Var, int i, i9 i9Var) {
        i9Var.u(i9_a, eu2Var, i);
    }

    public static /* synthetic */ void y0(i9$a i9_a, fp0 fp0Var, i9 i9Var) {
        i9Var.A(i9_a, fp0Var);
    }

    public static /* synthetic */ void y1(i9$a i9_a, boolean z, int i, i9 i9Var) {
        i9Var.V(i9_a, z, i);
    }

    public static /* synthetic */ void z0(i9$a i9_a, zr1 zr1Var, mp0 mp0Var, i9 i9Var) {
        i9Var.x(i9_a, zr1Var, mp0Var);
    }

    public static /* synthetic */ void z1(i9$a i9_a, String str, i9 i9Var) {
        i9Var.W(i9_a, str);
    }

    @Override // defpackage.h9
    public final void A(long j, int i) {
        i9$a i9_aJ1 = J1();
        N1(i9_aJ1, 1021, new yq0(i9_aJ1, j, i));
    }

    @Override // defpackage.fu3$d
    public final void B(int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 6, new aq0(i9_aE1, i));
    }

    @Override // defpackage.e41
    public final void D(int i, cv2$b cv2_b, Exception exc) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, DataUtil.SIZE_1K, new dr0(i9_aI1, exc));
    }

    @Override // defpackage.e41
    public final void E(int i, cv2$b cv2_b, int i2) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1022, new ar0(i9_aI1, i2));
    }

    public final i9$a E1() {
        return F1(this.d.d());
    }

    @Override // defpackage.fu3$d
    public final void F(int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 4, new jq0(i9_aE1, i));
    }

    public final i9$a F1(cv2$b cv2_b) {
        fw3.n(this.g);
        iz4 iz4VarF = cv2_b == null ? null : this.d.f(cv2_b);
        if (cv2_b != null && iz4VarF != null) {
            return G1(iz4VarF, iz4VarF.h(cv2_b.a, this.b).c, cv2_b);
        }
        int iN = this.g.N();
        iz4 iz4VarS = this.g.s();
        if (iN >= iz4VarS.p()) {
            iz4VarS = iz4.a;
        }
        return G1(iz4VarS, iN, null);
    }

    @Override // defpackage.xm$a
    public final void G(int i, long j, long j2) {
        i9$a i9_aH1 = H1();
        N1(i9_aH1, AMapException.CODE_AMAP_INVALID_USER_IP, new or0(i9_aH1, i, j, j2));
    }

    public final i9$a G1(iz4 iz4Var, int i, cv2$b cv2_b) {
        cv2$b cv2_b2 = iz4Var.q() ? null : cv2_b;
        long jD = this.a.d();
        boolean z = iz4Var.equals(this.g.s()) && i == this.g.N();
        long jB = 0;
        if (cv2_b2 == null || !cv2_b2.b()) {
            if (z) {
                jB = this.g.K();
            } else if (!iz4Var.q()) {
                jB = iz4Var.n(i, this.c).b();
            }
        } else if (z && this.g.o() == cv2_b2.b && this.g.I() == cv2_b2.c) {
            jB = this.g.V();
        }
        return new i9$a(jD, iz4Var, i, cv2_b2, jB, this.g.s(), this.g.N(), this.d.d(), this.g.V(), this.g.d());
    }

    @Override // defpackage.h9
    public final void H() {
        if (this.i) {
            return;
        }
        i9$a i9_aE1 = E1();
        this.i = true;
        N1(i9_aE1, -1, new kq0(i9_aE1));
    }

    public final i9$a H1() {
        return F1(this.d.e());
    }

    @Override // defpackage.fu3$d
    public final void I(boolean z) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 9, new as0(i9_aE1, z));
    }

    public final i9$a I1(int i, cv2$b cv2_b) {
        fw3.n(this.g);
        if (cv2_b != null) {
            return this.d.f(cv2_b) != null ? F1(cv2_b) : G1(iz4.a, i, cv2_b);
        }
        iz4 iz4VarS = this.g.s();
        if (i >= iz4VarS.p()) {
            iz4VarS = iz4.a;
        }
        return G1(iz4VarS, i, null);
    }

    @Override // defpackage.jv2
    public final void J(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1003, new sr0(i9_aI1, om2Var, gu2Var, iOException, z));
    }

    public final i9$a J1() {
        return F1(this.d.g());
    }

    @Override // defpackage.e41
    public final void K(int i, cv2$b cv2_b) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1025, new zr0(i9_aI1));
    }

    public final i9$a K1() {
        return F1(this.d.h());
    }

    @Override // defpackage.h9
    public void L(fu3 fu3Var, Looper looper) {
        fw3.s(this.g == null || hs0$a.a(this.d).isEmpty());
        this.g = (fu3) fw3.n(fu3Var);
        this.h = this.a.c(looper, null);
        this.f = this.f.d(looper, this.a, new vp0(this, fu3Var));
    }

    public final i9$a L1(wt3 wt3Var) {
        cv2$b cv2_b;
        return (!(wt3Var instanceof g) || (cv2_b = ((g) wt3Var).mediaPeriodId) == null) ? E1() : F1(cv2_b);
    }

    @Override // defpackage.fu3$d
    public void M(int i, boolean z) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 30, new xq0(i9_aE1, i, z));
    }

    public final void M1() {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 1028, new uq0(i9_aE1));
        this.f.h();
    }

    @Override // defpackage.e41
    public final void N(int i, cv2$b cv2_b) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1026, new wr0(i9_aI1));
    }

    public final void N1(i9$a i9_a, int i, cm2$a cm2_a) {
        this.e.put(i, i9_a);
        this.f.j(i, cm2_a);
    }

    @Override // defpackage.fu3$d
    public void Q(qz0 qz0Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 29, new cr0(i9_aE1, qz0Var));
    }

    @Override // defpackage.fu3$d
    public final void R(eu2 eu2Var, int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 1, new fs0(i9_aE1, eu2Var, i));
    }

    @Override // defpackage.h9
    public void S(int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 1034, new hq0(i9_aE1, i));
    }

    @Override // defpackage.fu3$d
    public final void T(int i, int i2) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 24, new rq0(i9_aK1, i, i2));
    }

    @Override // defpackage.h9
    public final void U(List list, cv2$b cv2_b) {
        this.d.k(list, cv2_b, (fu3) fw3.n(this.g));
    }

    @Override // defpackage.jv2
    public final void V(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, int i2) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1000, new pr0(i9_aI1, om2Var, gu2Var, i2));
    }

    @Override // defpackage.fu3$d
    public final void X(fu3$e fu3_e, fu3$e fu3_e2, int i) {
        if (i == 1) {
            this.i = false;
        }
        this.d.j((fu3) fw3.n(this.g));
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 11, new lq0(i9_aE1, i, fu3_e, fu3_e2));
    }

    @Override // defpackage.jv2
    public final void Y(int i, cv2$b cv2_b, gu2 gu2Var) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1004, new sq0(i9_aI1, gu2Var));
    }

    @Override // defpackage.fu3$d
    public void Z(k25 k25Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 19, new bs0(i9_aE1, k25Var));
    }

    @Override // defpackage.fu3$d
    public final void a(ha5 ha5Var) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 25, new hr0(i9_aK1, ha5Var));
    }

    @Override // defpackage.fu3$d
    public final void a0(boolean z) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 3, new mr0(i9_aE1, z));
    }

    @Override // defpackage.fu3$d
    public final void b(int i) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 21, new gr0(i9_aK1, i));
    }

    @Override // defpackage.jv2
    public final void b0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1002, new vr0(i9_aI1, om2Var, gu2Var));
    }

    @Override // defpackage.h9
    public void c(eh$a eh_a) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1032, new cs0(i9_aK1, eh_a));
    }

    @Override // defpackage.jv2
    public final void c0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1001, new yr0(i9_aI1, om2Var, gu2Var));
    }

    @Override // defpackage.h9
    public void d(eh$a eh_a) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1031, new fr0(i9_aK1, eh_a));
    }

    @Override // defpackage.h9
    public void d0(int i, int i2, boolean z) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1033, new eq0(i9_aK1, i, i2, z));
    }

    @Override // defpackage.fu3$d
    public final void e(boolean z) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 23, new qr0(i9_aK1, z));
    }

    @Override // defpackage.fu3$d
    public final void e0(wt3 wt3Var) {
        i9$a i9_aL1 = L1(wt3Var);
        N1(i9_aL1, 10, new iq0(i9_aL1, wt3Var));
    }

    @Override // defpackage.h9
    public final void f(Exception exc) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1014, new nr0(i9_aK1, exc));
    }

    @Override // defpackage.fu3$d
    public void f0(o25 o25Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 2, new fq0(i9_aE1, o25Var));
    }

    @Override // defpackage.h9
    public final void g(String str) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1019, new bq0(i9_aK1, str));
    }

    @Override // defpackage.h9
    public final void h(String str, long j, long j2) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1016, new pq0(i9_aK1, str, j2, j));
    }

    @Override // defpackage.fu3$d
    public void h0(wt3 wt3Var) {
        i9$a i9_aL1 = L1(wt3Var);
        N1(i9_aL1, 10, new cq0(i9_aL1, wt3Var));
    }

    @Override // defpackage.h9
    public final void i(String str) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1012, new xr0(i9_aK1, str));
    }

    @Override // defpackage.h9
    public void i0(i9 i9Var) {
        fw3.n(i9Var);
        this.f.c(i9Var);
    }

    @Override // defpackage.h9
    public final void j(String str, long j, long j2) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, AMapException.CODE_AMAP_INVALID_USER_SCODE, new zp0(i9_aK1, str, j2, j));
    }

    @Override // defpackage.fu3$d
    public final void j0(boolean z, int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, -1, new wp0(i9_aE1, z, i));
    }

    @Override // defpackage.h9
    public final void k(zr1 zr1Var, mp0 mp0Var) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH, new ir0(i9_aK1, zr1Var, mp0Var));
    }

    @Override // defpackage.fu3$d
    public void k0(hu2 hu2Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 14, new br0(i9_aE1, hu2Var));
    }

    @Override // defpackage.fu3$d
    public void l(List list) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 27, new gq0(i9_aE1, list));
    }

    @Override // defpackage.fu3$d
    public final void l0(iz4 iz4Var, int i) {
        this.d.l((fu3) fw3.n(this.g));
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 0, new es0(i9_aE1, i));
    }

    @Override // defpackage.h9
    public final void m(long j) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1010, new tr0(i9_aK1, j));
    }

    @Override // defpackage.e41
    public final void m0(int i, cv2$b cv2_b) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1027, new lr0(i9_aI1));
    }

    @Override // defpackage.fu3$d
    public final void n(wx2 wx2Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 28, new xp0(i9_aE1, wx2Var));
    }

    @Override // defpackage.fu3$d
    public void n0(fu3$b fu3_b) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 13, new ds0(i9_aE1, fu3_b));
    }

    @Override // defpackage.h9
    public final void o(Exception exc) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1030, new gs0(i9_aK1, exc));
    }

    @Override // defpackage.fu3$d
    public final void o0(boolean z, int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 5, new dq0(i9_aE1, z, i));
    }

    @Override // defpackage.fu3$d
    public final void onRepeatModeChanged(int i) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 8, new nq0(i9_aE1, i));
    }

    @Override // defpackage.h9
    public final void p(fp0 fp0Var) {
        i9$a i9_aJ1 = J1();
        N1(i9_aJ1, 1020, new tq0(i9_aJ1, fp0Var));
    }

    @Override // defpackage.e41
    public void p0(int i, cv2$b cv2_b, ii2 ii2Var) {
        i9$a i9_aI1 = I1(i, cv2_b);
        N1(i9_aI1, 1023, new ur0(i9_aI1, ii2Var));
    }

    @Override // defpackage.h9
    public final void q(fp0 fp0Var) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1015, new jr0(i9_aK1, fp0Var));
    }

    @Override // defpackage.fu3$d
    public void q0(boolean z) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 7, new yp0(i9_aE1, z));
    }

    @Override // defpackage.h9
    public final void r(fp0 fp0Var) {
        i9$a i9_aJ1 = J1();
        N1(i9_aJ1, 1013, new zq0(i9_aJ1, fp0Var));
    }

    @Override // defpackage.h9
    public void release() {
        ((mz1) fw3.n(this.h)).j(new mq0(this));
    }

    @Override // defpackage.fu3$d
    public void s(bm0 bm0Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 27, new qq0(i9_aE1, bm0Var));
    }

    @Override // defpackage.h9
    public final void t(int i, long j) {
        i9$a i9_aJ1 = J1();
        N1(i9_aJ1, 1018, new wq0(i9_aJ1, i, j));
    }

    @Override // defpackage.h9
    public final void u(Object obj, long j) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 26, new kr0(i9_aK1, obj, j));
    }

    @Override // defpackage.h9
    public final void v(zr1 zr1Var, mp0 mp0Var) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1017, new er0(i9_aK1, zr1Var, mp0Var));
    }

    @Override // defpackage.h9
    public final void w(Exception exc) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, 1029, new oq0(i9_aK1, exc));
    }

    @Override // defpackage.fu3$d
    public final void x(zt3 zt3Var) {
        i9$a i9_aE1 = E1();
        N1(i9_aE1, 12, new up0(i9_aE1, zt3Var));
    }

    @Override // defpackage.h9
    public final void y(int i, long j, long j2) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, new rr0(i9_aK1, i, j, j2));
    }

    @Override // defpackage.h9
    public final void z(fp0 fp0Var) {
        i9$a i9_aK1 = K1();
        N1(i9_aK1, AMapException.CODE_AMAP_INVALID_USER_DOMAIN, new vq0(i9_aK1, fp0Var));
    }

    @Override // defpackage.fu3$d
    public void P() {
    }

    @Override // defpackage.fu3$d
    public void C(boolean z) {
    }

    @Override // defpackage.fu3$d
    public void W(int i) {
    }

    @Override // defpackage.fu3$d
    public void g0(fu3 fu3Var, fu3$c fu3_c) {
    }
}
