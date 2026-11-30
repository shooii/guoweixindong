package androidx.camera.view;

import defpackage.b50$a;
import defpackage.b70;
import defpackage.bx3;
import defpackage.cx3;
import defpackage.dx3;
import defpackage.f33;
import defpackage.gi3$a;
import defpackage.iy;
import defpackage.iy$a;
import defpackage.lw1;
import defpackage.v40;
import defpackage.vw1;
import defpackage.w40;
import defpackage.wn2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a implements gi3$a {
    public final w40 a;
    public final f33 b;
    public PreviewView$e c;
    public final c d;
    public yl2 e;
    public boolean f = false;

    public a(w40 w40Var, f33 f33Var, c cVar) {
        this.a = w40Var;
        this.b = f33Var;
        this.d = cVar;
        synchronized (this) {
            this.c = (PreviewView$e) f33Var.e();
        }
    }

    public static /* synthetic */ Object b(a aVar, v40 v40Var, List list, iy$a iy_a) {
        aVar.getClass();
        a$b a_b = new a$b(aVar, iy_a, v40Var);
        list.add(a_b);
        ((w40) v40Var).j(b70.a(), a_b);
        return "waitForCaptureResult";
    }

    public static /* synthetic */ yl2 c(a aVar, Void r1) {
        return aVar.d.i();
    }

    public static /* synthetic */ Void d(a aVar, Void r1) {
        aVar.getClass();
        aVar.i(PreviewView$e.STREAMING);
        return null;
    }

    @Override // defpackage.gi3$a
    public /* bridge */ /* synthetic */ void a(Object obj) {
        g((b50$a) obj);
    }

    public final void e() {
        yl2 yl2Var = this.e;
        if (yl2Var != null) {
            yl2Var.cancel(false);
            this.e = null;
        }
    }

    public void f() {
        e();
    }

    public void g(b50$a b50_a) {
        if (b50_a == b50$a.CLOSING || b50_a == b50$a.CLOSED || b50_a == b50$a.RELEASING || b50_a == b50$a.RELEASED) {
            i(PreviewView$e.IDLE);
            if (this.f) {
                this.f = false;
                e();
                return;
            }
            return;
        }
        if ((b50_a == b50$a.OPENING || b50_a == b50$a.OPEN || b50_a == b50$a.PENDING_OPEN) && !this.f) {
            h(this.a);
            this.f = true;
        }
    }

    public final void h(v40 v40Var) {
        i(PreviewView$e.IDLE);
        ArrayList arrayList = new ArrayList();
        lw1 lw1VarE = lw1.b(j(v40Var, arrayList)).f(new bx3(this), b70.a()).e(new cx3(this), b70.a());
        this.e = lw1VarE;
        vw1.j(lw1VarE, new a$a(this, arrayList, v40Var), b70.a());
    }

    public void i(PreviewView$e previewView$e) {
        synchronized (this) {
            try {
                if (this.c.equals(previewView$e)) {
                    return;
                }
                this.c = previewView$e;
                wn2.a("StreamStateObserver", "Update Preview stream state to " + previewView$e);
                this.b.l(previewView$e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final yl2 j(v40 v40Var, List list) {
        return iy.a(new dx3(this, v40Var, list));
    }

    @Override // defpackage.gi3$a
    public void onError(Throwable th) {
        f();
        i(PreviewView$e.IDLE);
    }
}
