package androidx.camera.view;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder$Callback;
import defpackage.eu4;
import defpackage.mk0;
import defpackage.wn2;
import defpackage.wt4;
import defpackage.wt4$g;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$b implements SurfaceHolder$Callback {
    public Size a;
    public wt4 b;
    public wt4 c;
    public c$a d;
    public Size e;
    public boolean f = false;
    public boolean g = false;
    public final /* synthetic */ d h;

    public d$b(d dVar) {
        this.h = dVar;
    }

    public static /* synthetic */ void a(c$a c_a, wt4$g wt4_g) {
        wn2.a("SurfaceViewImpl", "Safe to release surface.");
        if (c_a != null) {
            c_a.a();
        }
    }

    public final boolean b() {
        return (this.f || this.b == null || !Objects.equals(this.a, this.e)) ? false : true;
    }

    public final void c() {
        if (this.b != null) {
            wn2.a("SurfaceViewImpl", "Request canceled: " + this.b);
            this.b.w();
        }
    }

    public final void d() {
        if (this.b != null) {
            wn2.a("SurfaceViewImpl", "Surface closed " + this.b);
            this.b.n().d();
        }
    }

    public void e(wt4 wt4Var, c$a c_a) {
        c();
        if (this.g) {
            this.g = false;
            wt4Var.r();
            return;
        }
        this.b = wt4Var;
        this.d = c_a;
        Size sizeP = wt4Var.p();
        this.a = sizeP;
        this.f = false;
        if (f()) {
            return;
        }
        wn2.a("SurfaceViewImpl", "Wait for new Surface creation.");
        this.h.e.getHolder().setFixedSize(sizeP.getWidth(), sizeP.getHeight());
    }

    public final boolean f() {
        Surface surface = this.h.e.getHolder().getSurface();
        if (!b()) {
            return false;
        }
        wn2.a("SurfaceViewImpl", "Surface set on Preview.");
        c$a c_a = this.d;
        wt4 wt4Var = this.b;
        Objects.requireNonNull(wt4Var);
        wt4Var.t(surface, mk0.g(this.h.e.getContext()), new eu4(c_a));
        this.f = true;
        this.h.f();
        return true;
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        wn2.a("SurfaceViewImpl", "Surface changed. Size: " + i2 + "x" + i3);
        this.e = new Size(i2, i3);
        f();
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        wt4 wt4Var;
        wn2.a("SurfaceViewImpl", "Surface created.");
        if (!this.g || (wt4Var = this.c) == null) {
            return;
        }
        wt4Var.r();
        this.c = null;
        this.g = false;
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        wn2.a("SurfaceViewImpl", "Surface destroyed.");
        if (this.f) {
            d();
        } else {
            c();
        }
        this.g = true;
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            this.c = wt4Var;
        }
        this.f = false;
        this.b = null;
        this.d = null;
        this.e = null;
        this.a = null;
    }
}
