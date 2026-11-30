package androidx.camera.view;

import defpackage.b50;
import defpackage.hx3;
import defpackage.ix3;
import defpackage.jx3;
import defpackage.mk0;
import defpackage.w40;
import defpackage.wn2;
import defpackage.wt4;
import defpackage.wt4$h;
import defpackage.ww3$c;
import defpackage.wy4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PreviewView$a implements ww3$c {
    public final /* synthetic */ PreviewView a;

    public PreviewView$a(PreviewView previewView) {
        this.a = previewView;
    }

    public static /* synthetic */ void a(PreviewView$a previewView$a, wt4 wt4Var) {
        previewView$a.a.n.onSurfaceRequested(wt4Var);
    }

    public static /* synthetic */ void b(PreviewView$a previewView$a, a aVar, b50 b50Var) {
        if (gx3.a(previewView$a.a.g, aVar, (Object) null)) {
            aVar.i(PreviewView$e.IDLE);
        }
        aVar.f();
        b50Var.c().b(aVar);
    }

    public static /* synthetic */ void c(PreviewView$a previewView$a, b50 b50Var, wt4 wt4Var, wt4$h wt4_h) {
        PreviewView previewView;
        c cVar;
        previewView$a.getClass();
        wn2.a("PreviewView", "Preview transformation info updated. " + wt4_h);
        previewView$a.a.d.r(wt4_h, wt4Var.p(), b50Var.l().i() == 0);
        if (wt4_h.d() == -1 || ((cVar = (previewView = previewView$a.a).b) != null && (cVar instanceof d))) {
            previewView = previewView$a.a;
            previewView.e = true;
        } else {
            previewView.e = false;
        }
        previewView.d();
    }

    @Override // defpackage.ww3$c
    public void onSurfaceRequested(wt4 wt4Var) {
        if (!wy4.d()) {
            mk0.g(this.a.getContext()).execute(new hx3(this, wt4Var));
            return;
        }
        wn2.a("PreviewView", "Surface requested by Preview.");
        b50 b50VarM = wt4Var.m();
        this.a.j = b50VarM.l();
        this.a.h.g(b50VarM.l().h());
        wt4Var.u(mk0.g(this.a.getContext()), new ix3(this, b50VarM, wt4Var));
        PreviewView previewView = this.a;
        if (!PreviewView.e(previewView.b, wt4Var, previewView.a)) {
            PreviewView previewView2 = this.a;
            boolean zF = PreviewView.f(wt4Var, previewView2.a);
            PreviewView previewView3 = this.a;
            previewView2.b = zF ? new e(previewView3, previewView3.d) : new d(previewView3, previewView3.d);
        }
        w40 w40VarL = b50VarM.l();
        PreviewView previewView4 = this.a;
        a aVar = new a(w40VarL, previewView4.f, previewView4.b);
        this.a.g.set(aVar);
        b50VarM.c().c(mk0.g(this.a.getContext()), aVar);
        this.a.b.g(wt4Var, new jx3(this, aVar, b50VarM));
        PreviewView previewView5 = this.a;
        if (previewView5.indexOfChild(previewView5.c) == -1) {
            PreviewView previewView6 = this.a;
            previewView6.addView(previewView6.c);
        }
        this.a.getClass();
    }
}
