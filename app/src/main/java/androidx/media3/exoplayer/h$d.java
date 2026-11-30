package androidx.media3.exoplayer;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder$Callback;
import android.view.TextureView$SurfaceTextureListener;
import defpackage.bm0;
import defpackage.dh;
import defpackage.ec1;
import defpackage.eh$a;
import defpackage.fa5;
import defpackage.fc1;
import defpackage.fl4$b;
import defpackage.fp0;
import defpackage.fu3$d;
import defpackage.gc1;
import defpackage.ha5;
import defpackage.hc1;
import defpackage.hu2;
import defpackage.ic1;
import defpackage.iy2;
import defpackage.jc1;
import defpackage.jp4$b;
import defpackage.kc1;
import defpackage.kf$c;
import defpackage.kp4;
import defpackage.lc1;
import defpackage.mc1;
import defpackage.mp0;
import defpackage.nc1;
import defpackage.oc1;
import defpackage.ox4;
import defpackage.qz0;
import defpackage.wx2;
import defpackage.zr1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$d implements fa5, dh, ox4, iy2, SurfaceHolder$Callback, TextureView$SurfaceTextureListener, fl4$b, kf$c, r$b, ExoPlayer$a, jp4$b {
    public final /* synthetic */ h a;

    public h$d(h hVar) {
        this.a = hVar;
    }

    public static /* synthetic */ void K(int i, boolean z, fu3$d fu3_d) {
        fu3_d.M(i, z);
    }

    public static /* synthetic */ void L(qz0 qz0Var, fu3$d fu3_d) {
        fu3_d.Q(qz0Var);
    }

    public static /* synthetic */ Integer M(int i, Integer num) {
        return Integer.valueOf(i);
    }

    public static /* synthetic */ void N(wx2 wx2Var, fu3$d fu3_d) {
        fu3_d.n(wx2Var);
    }

    public static /* synthetic */ void O(ha5 ha5Var, fu3$d fu3_d) {
        fu3_d.a(ha5Var);
    }

    public static /* synthetic */ Integer P(int i, Integer num) {
        return Integer.valueOf(i);
    }

    public static /* synthetic */ void Q(h$d h_d, fu3$d fu3_d) {
        fu3_d.k0(h.a1(h_d.a));
    }

    public static /* synthetic */ void R(bm0 bm0Var, fu3$d fu3_d) {
        fu3_d.s(bm0Var);
    }

    public static /* synthetic */ void S(boolean z, fu3$d fu3_d) {
        fu3_d.e(z);
    }

    public static /* synthetic */ void T(List list, fu3$d fu3_d) {
        fu3_d.l(list);
    }

    @Override // defpackage.fa5
    public void A(long j, int i) {
        h.K0(this.a).A(j, i);
    }

    @Override // androidx.media3.exoplayer.r$b
    public void B(int i) {
        qz0 qz0VarI1 = h.i1(h.h1(this.a));
        if (qz0VarI1.equals(h.j1(this.a))) {
            return;
        }
        h.k1(this.a, qz0VarI1);
        h.N0(this.a).j(29, new kc1(qz0VarI1));
    }

    @Override // defpackage.kf$c
    public void C() {
        h.g1(this.a, false, 3);
    }

    @Override // defpackage.dh
    public void D(b bVar) {
        h$c.a(h.U0(this.a), bVar);
    }

    @Override // defpackage.fl4$b
    public void E(Surface surface) {
        h.d1(this.a, null);
    }

    @Override // defpackage.fl4$b
    public void G(Surface surface) {
        h.d1(this.a, surface);
    }

    @Override // androidx.media3.exoplayer.r$b
    public void H(int i, boolean z) {
        h.N0(this.a).j(30, new lc1(i, z));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer$a
    public void I(boolean z) {
        h.l1(this.a);
    }

    @Override // defpackage.jp4$b
    public void J(kp4 kp4Var) {
        h.m1(this.a, g.createForUnexpected(kp4Var, 1003));
    }

    @Override // defpackage.fa5
    public void a(ha5 ha5Var) {
        h.M0(this.a, ha5Var);
        h.N0(this.a).j(25, new jc1(ha5Var));
    }

    @Override // defpackage.dh
    public void b(int i) {
        h.T0(this.a).h(new nc1(i), new oc1(i));
    }

    @Override // defpackage.dh
    public void c(eh$a eh_a) {
        h.K0(this.a).c(eh_a);
    }

    @Override // defpackage.dh
    public void d(eh$a eh_a) {
        h.K0(this.a).d(eh_a);
    }

    @Override // defpackage.dh
    public void e(boolean z) {
        if (h.R0(this.a) == z) {
            return;
        }
        h.S0(this.a, z);
        h.N0(this.a).j(23, new fc1(z));
    }

    @Override // defpackage.dh
    public void f(Exception exc) {
        h.K0(this.a).f(exc);
    }

    @Override // defpackage.fa5
    public void g(String str) {
        h.K0(this.a).g(str);
    }

    @Override // defpackage.fa5
    public void h(String str, long j, long j2) {
        h.K0(this.a).h(str, j, j2);
    }

    @Override // defpackage.dh
    public void i(String str) {
        h.K0(this.a).i(str);
    }

    @Override // defpackage.dh
    public void j(String str, long j, long j2) {
        h.K0(this.a).j(str, j, j2);
    }

    @Override // defpackage.dh
    public void k(zr1 zr1Var, mp0 mp0Var) {
        h.Q0(this.a, zr1Var);
        h.K0(this.a).k(zr1Var, mp0Var);
    }

    @Override // defpackage.ox4
    public void l(List list) {
        h.N0(this.a).j(27, new ic1(list));
    }

    @Override // defpackage.dh
    public void m(long j) {
        h.K0(this.a).m(j);
    }

    @Override // defpackage.iy2
    public void n(wx2 wx2Var) {
        h hVar = this.a;
        h.Y0(hVar, h.X0(hVar).a().N(wx2Var).K());
        hu2 hu2VarZ0 = h.Z0(this.a);
        if (!hu2VarZ0.equals(h.a1(this.a))) {
            h.b1(this.a, hu2VarZ0);
            h.N0(this.a).g(14, new gc1(this));
        }
        h.N0(this.a).g(28, new hc1(wx2Var));
        h.N0(this.a).e();
    }

    @Override // defpackage.fa5
    public void o(Exception exc) {
        h.K0(this.a).o(exc);
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        h.f1(this.a, surfaceTexture);
        h.e1(this.a, i, i2);
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h.d1(this.a, null);
        h.e1(this.a, 0, 0);
        return true;
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        h.e1(this.a, i, i2);
    }

    @Override // defpackage.fa5
    public void p(fp0 fp0Var) {
        h.K0(this.a).p(fp0Var);
        h.L0(this.a, null);
        h.r1(this.a, null);
    }

    @Override // defpackage.fa5
    public void q(fp0 fp0Var) {
        h.r1(this.a, fp0Var);
        h.K0(this.a).q(fp0Var);
    }

    @Override // defpackage.dh
    public void r(fp0 fp0Var) {
        h.K0(this.a).r(fp0Var);
        h.Q0(this.a, null);
        h.P0(this.a, null);
    }

    @Override // defpackage.ox4
    public void s(bm0 bm0Var) {
        h.W0(this.a, bm0Var);
        h.N0(this.a).j(27, new ec1(bm0Var));
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        h.e1(this.a, i2, i3);
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (h.c1(this.a)) {
            h.d1(this.a, surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (h.c1(this.a)) {
            h.d1(this.a, null);
        }
        h.e1(this.a, 0, 0);
    }

    @Override // defpackage.fa5
    public void t(int i, long j) {
        h.K0(this.a).t(i, j);
    }

    @Override // defpackage.fa5
    public void u(Object obj, long j) {
        h.K0(this.a).u(obj, j);
        if (h.O0(this.a) == obj) {
            h.N0(this.a).j(26, new mc1());
        }
    }

    @Override // defpackage.fa5
    public void v(zr1 zr1Var, mp0 mp0Var) {
        h.L0(this.a, zr1Var);
        h.K0(this.a).v(zr1Var, mp0Var);
    }

    @Override // defpackage.dh
    public void w(Exception exc) {
        h.K0(this.a).w(exc);
    }

    @Override // defpackage.fa5
    public void x(b bVar) {
        h$c.a(h.V0(this.a), bVar);
    }

    @Override // defpackage.dh
    public void y(int i, long j, long j2) {
        h.K0(this.a).y(i, j, j2);
    }

    @Override // defpackage.dh
    public void z(fp0 fp0Var) {
        h.P0(this.a, fp0Var);
        h.K0(this.a).z(fp0Var);
    }

    public /* synthetic */ h$d(h hVar, h$a h_a) {
        this(hVar);
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
