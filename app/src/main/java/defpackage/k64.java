package defpackage;

import android.graphics.Bitmap;
import androidx.camera.core.c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k64 implements rv4 {
    public final cw4 a;
    public final cw4$a b;
    public iy$a e;
    public iy$a f;
    public yl2 i;
    public boolean g = false;
    public boolean h = false;
    public final yl2 c = iy.a(new i64(this));
    public final yl2 d = iy.a(new j64(this));

    public k64(cw4 cw4Var, cw4$a cw4_a) {
        this.a = cw4Var;
        this.b = cw4_a;
    }

    public static /* synthetic */ Object i(k64 k64Var, iy$a iy_a) {
        k64Var.e = iy_a;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object j(k64 k64Var, iy$a iy_a) {
        k64Var.f = iy_a;
        return "RequestCompleteFuture";
    }

    @Override // defpackage.rv4
    public void a(m62 m62Var) {
        wy4.b();
        if (this.g) {
            return;
        }
        boolean zF = this.a.f();
        if (!zF) {
            r(m62Var);
        }
        q();
        this.e.f(m62Var);
        if (zF) {
            this.b.e(this.a);
        }
    }

    @Override // defpackage.rv4
    public void b(i62$h i62_h) {
        wy4.b();
        if (this.g) {
            return;
        }
        n();
        q();
        this.a.z(i62_h);
    }

    @Override // defpackage.rv4
    public void c(c cVar) {
        wy4.b();
        if (this.g) {
            cVar.close();
            return;
        }
        n();
        q();
        this.a.A(cVar);
    }

    @Override // defpackage.rv4
    public void d(m62 m62Var) {
        wy4.b();
        if (this.g) {
            return;
        }
        n();
        q();
        r(m62Var);
    }

    @Override // defpackage.rv4
    public void e(int i) {
        wy4.b();
        if (this.g) {
            return;
        }
        this.a.w(i);
    }

    @Override // defpackage.rv4
    public void f() {
        wy4.b();
        if (this.g) {
            return;
        }
        if (!this.h) {
            h();
        }
        this.e.c(null);
    }

    @Override // defpackage.rv4
    public void g(Bitmap bitmap) {
        wy4.b();
        if (this.g) {
            return;
        }
        this.a.y(bitmap);
    }

    @Override // defpackage.rv4
    public void h() {
        wy4.b();
        if (this.g || this.h) {
            return;
        }
        this.h = true;
        i62$e i62_eJ = this.a.j();
        if (i62_eJ != null) {
            i62_eJ.b();
        }
        this.a.l();
    }

    @Override // defpackage.rv4
    public boolean isAborted() {
        return this.g;
    }

    public final void k(m62 m62Var) {
        wy4.b();
        this.g = true;
        yl2 yl2Var = this.i;
        Objects.requireNonNull(yl2Var);
        yl2Var.cancel(true);
        this.e.f(m62Var);
        this.f.c(null);
    }

    public void l(m62 m62Var) {
        wy4.b();
        if (this.d.isDone()) {
            return;
        }
        k(m62Var);
        r(m62Var);
    }

    public void m() {
        wy4.b();
        if (this.d.isDone()) {
            return;
        }
        k(new m62(3, "The request is aborted silently and retried.", null));
        this.b.e(this.a);
    }

    public final void n() {
        hw3.j(this.c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    public yl2 o() {
        wy4.b();
        return this.c;
    }

    public yl2 p() {
        wy4.b();
        return this.d;
    }

    public final void q() {
        if (!this.a.t() || this.a.s()) {
            if (!this.a.t()) {
                hw3.j(!this.d.isDone(), "The callback can only complete once.");
            }
            this.f.c(null);
        }
    }

    public final void r(m62 m62Var) {
        wy4.b();
        this.a.x(m62Var);
    }

    public void s(yl2 yl2Var) {
        wy4.b();
        hw3.j(this.i == null, "CaptureRequestFuture can only be set once.");
        this.i = yl2Var;
    }
}
