package androidx.media3.ui;

import android.view.View;
import android.view.View$OnClickListener;
import android.widget.ImageView;
import android.widget.PopupWindow$OnDismissListener;
import defpackage.f85;
import defpackage.fu3;
import defpackage.fu3$c;
import defpackage.fu3$d;
import defpackage.nn2;
import defpackage.o54;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$c implements fu3$d, e$a, View$OnClickListener, PopupWindow$OnDismissListener {
    public final /* synthetic */ c a;

    public c$c(c cVar) {
        this.a = cVar;
    }

    @Override // androidx.media3.ui.e$a
    public void D(e eVar, long j) {
        c.f(this.a, true);
        if (c.g(this.a) != null) {
            c.g(this.a).setText(f85.m0(c.h(this.a), c.i(this.a), j));
        }
        c.x(this.a).S();
        if (c.j(this.a) != null && c.k(this.a)) {
            c cVar = this.a;
            boolean zL = c.l(cVar, c.j(cVar));
            c cVar2 = this.a;
            if (zL) {
                try {
                    ((Method) fw3.n(c.m(cVar2))).invoke(c.j(this.a), Boolean.TRUE);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    t42.a(e);
                    return;
                }
            } else {
                boolean zN = c.n(cVar2, c.j(cVar2));
                c cVar3 = this.a;
                if (zN) {
                    try {
                        ((Method) fw3.n(c.o(cVar3))).invoke(c.j(this.a), Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        t42.a(e2);
                        return;
                    }
                } else {
                    nn2.h("PlayerControlView", "Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=" + ((fu3) fw3.n(c.j(cVar3))).getClass());
                }
            }
        }
        c cVar4 = this.a;
        if (c.p(cVar4, c.j(cVar4))) {
            c cVar5 = this.a;
            c.q(cVar5, c.j(cVar5), j);
        }
    }

    @Override // androidx.media3.ui.e$a
    public void E(e eVar, long j) {
        if (c.g(this.a) != null) {
            c.g(this.a).setText(f85.m0(c.h(this.a), c.i(this.a), j));
        }
        c cVar = this.a;
        if (c.p(cVar, c.j(cVar))) {
            c cVar2 = this.a;
            c.q(cVar2, c.j(cVar2), j);
        }
    }

    @Override // androidx.media3.ui.e$a
    public void G(e eVar, long j, boolean z) {
        c.f(this.a, false);
        if (c.j(this.a) != null) {
            if (!z) {
                c cVar = this.a;
                c.q(cVar, c.j(cVar), j);
            }
            c cVar2 = this.a;
            boolean zL = c.l(cVar2, c.j(cVar2));
            c cVar3 = this.a;
            if (zL) {
                try {
                    ((Method) fw3.n(c.m(cVar3))).invoke(c.j(this.a), Boolean.FALSE);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    t42.a(e);
                    return;
                }
            } else if (c.n(cVar3, c.j(cVar3))) {
                try {
                    ((Method) fw3.n(c.o(this.a))).invoke(c.j(this.a), Boolean.FALSE);
                } catch (IllegalAccessException | InvocationTargetException e2) {
                    t42.a(e2);
                    return;
                }
            }
        }
        c.x(this.a).T();
    }

    @Override // defpackage.fu3$d
    public void g0(fu3 fu3Var, fu3$c fu3_c) {
        if (fu3_c.a(4, 5, 13)) {
            c.I(this.a);
        }
        if (fu3_c.a(4, 5, 7, 13)) {
            c.Q(this.a);
        }
        if (fu3_c.a(8, 13)) {
            c.U(this.a);
        }
        if (fu3_c.a(9, 13)) {
            c.V(this.a);
        }
        if (fu3_c.a(8, 9, 11, 0, 16, 17, 13)) {
            c.W(this.a);
        }
        if (fu3_c.a(11, 0, 13)) {
            c.X(this.a);
        }
        if (fu3_c.a(12, 13)) {
            c.d(this.a);
        }
        if (fu3_c.a(2, 13)) {
            c.e(this.a);
        }
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        fu3 fu3VarJ = c.j(this.a);
        if (fu3VarJ == null) {
            return;
        }
        c.x(this.a).T();
        if (c.s(this.a) == view) {
            if (fu3VarJ.p(9)) {
                fu3VarJ.v();
                return;
            }
            return;
        }
        if (c.t(this.a) == view) {
            if (fu3VarJ.p(7)) {
                fu3VarJ.h();
                return;
            }
            return;
        }
        if (c.u(this.a) == view) {
            if (fu3VarJ.getPlaybackState() == 4 || !fu3VarJ.p(12)) {
                return;
            }
            fu3VarJ.S();
            return;
        }
        if (c.v(this.a) == view) {
            if (fu3VarJ.p(11)) {
                fu3VarJ.T();
                return;
            }
            return;
        }
        ImageView imageViewW = c.w(this.a);
        c cVar = this.a;
        if (imageViewW == view) {
            f85.v0(fu3VarJ, c.y(cVar));
            return;
        }
        if (c.z(cVar) == view) {
            if (fu3VarJ.p(15)) {
                fu3VarJ.setRepeatMode(o54.a(fu3VarJ.getRepeatMode(), c.A(this.a)));
                return;
            }
            return;
        }
        if (c.B(this.a) == view) {
            if (fu3VarJ.p(14)) {
                fu3VarJ.A(!fu3VarJ.Q());
                return;
            }
            return;
        }
        View viewC = c.C(this.a);
        c cVar2 = this.a;
        if (viewC == view) {
            c.x(cVar2).S();
            c cVar3 = this.a;
            c.E(cVar3, c.D(cVar3), c.C(this.a));
            return;
        }
        View viewF = c.F(cVar2);
        c cVar4 = this.a;
        if (viewF == view) {
            c.x(cVar4).S();
            c cVar5 = this.a;
            c.E(cVar5, c.G(cVar5), c.F(this.a));
            return;
        }
        View viewH = c.H(cVar4);
        c cVar6 = this.a;
        if (viewH == view) {
            c.x(cVar6).S();
            c cVar7 = this.a;
            c.E(cVar7, c.J(cVar7), c.H(this.a));
        } else if (c.K(cVar6) == view) {
            c.x(this.a).S();
            c cVar8 = this.a;
            c.E(cVar8, c.L(cVar8), c.K(this.a));
        }
    }

    @Override // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        if (c.r(this.a)) {
            c.x(this.a).T();
        }
    }

    public /* synthetic */ c$c(c cVar, c$a c_a) {
        this(cVar);
    }
}
