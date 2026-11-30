package androidx.media3.ui;

import android.os.Build$VERSION;
import android.view.SurfaceView;
import android.view.View;
import android.view.View$OnClickListener;
import defpackage.bm0;
import defpackage.fu3;
import defpackage.fu3$d;
import defpackage.fu3$e;
import defpackage.gv3;
import defpackage.ha5;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.o25;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PlayerView$c implements fu3$d, View$OnClickListener, c$m, c$d {
    public final iz4$b a = new iz4$b();
    public Object b;
    public final /* synthetic */ PlayerView c;

    public PlayerView$c(PlayerView playerView) {
        this.c = playerView;
    }

    @Override // androidx.media3.ui.c$m
    public void D(int i) {
        PlayerView.m(this.c);
        PlayerView.o(this.c);
    }

    @Override // androidx.media3.ui.c$d
    public void E(boolean z) {
        PlayerView.p(this.c);
    }

    @Override // defpackage.fu3$d
    public void F(int i) {
        PlayerView.g(this.c);
        PlayerView.h(this.c);
        PlayerView.i(this.c);
    }

    @Override // defpackage.fu3$d
    public void P() {
        if (PlayerView.v(this.c) != null) {
            PlayerView.v(this.c).setVisibility(4);
            boolean zW = PlayerView.w(this.c);
            PlayerView playerView = this.c;
            if (zW) {
                PlayerView.d(playerView);
            } else {
                PlayerView.e(playerView);
            }
        }
    }

    @Override // defpackage.fu3$d
    public void T(int i, int i2) {
        if (Build$VERSION.SDK_INT == 34 && (PlayerView.r(this.c) instanceof SurfaceView) && PlayerView.s(this.c)) {
            ((PlayerView$f) fw3.n(PlayerView.u(this.c))).d(PlayerView.t(this.c), (SurfaceView) PlayerView.r(this.c), new gv3(this.c));
        }
    }

    @Override // defpackage.fu3$d
    public void X(fu3$e fu3_e, fu3$e fu3_e2, int i) {
        if (PlayerView.j(this.c) && PlayerView.k(this.c)) {
            this.c.F();
        }
    }

    @Override // defpackage.fu3$d
    public void a(ha5 ha5Var) {
        if (ha5Var.equals(ha5.e) || PlayerView.n(this.c) == null || PlayerView.n(this.c).getPlaybackState() == 1) {
            return;
        }
        PlayerView.q(this.c);
    }

    @Override // defpackage.fu3$d
    public void f0(o25 o25Var) {
        fu3 fu3Var = (fu3) fw3.n(PlayerView.n(this.c));
        iz4 iz4VarS = fu3Var.p(17) ? fu3Var.s() : iz4.a;
        if (iz4VarS.q()) {
            this.b = null;
        } else if (!fu3Var.p(30) || fu3Var.k().b()) {
            Object obj = this.b;
            if (obj != null) {
                int iB = iz4VarS.b(obj);
                if (iB != -1) {
                    if (fu3Var.N() == iz4VarS.f(iB, this.a).c) {
                        return;
                    }
                }
                this.b = null;
            }
        } else {
            this.b = iz4VarS.g(fu3Var.E(), this.a, true).b;
        }
        PlayerView.f(this.c, false);
    }

    @Override // defpackage.fu3$d
    public void o0(boolean z, int i) {
        PlayerView.g(this.c);
        PlayerView.i(this.c);
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        PlayerView.l(this.c);
    }

    @Override // defpackage.fu3$d
    public void s(bm0 bm0Var) {
        if (PlayerView.c(this.c) != null) {
            PlayerView.c(this.c).setCues(bm0Var.a);
        }
    }
}
