package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import defpackage.b70;
import defpackage.gy4;
import defpackage.hw3;
import defpackage.hy4;
import defpackage.iy;
import defpackage.iy$a;
import defpackage.iy4;
import defpackage.jy4;
import defpackage.ky4;
import defpackage.mk0;
import defpackage.wn2;
import defpackage.wt4;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e extends c {
    public TextureView e;
    public SurfaceTexture f;
    public yl2 g;
    public wt4 h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public c$a l;
    public Executor m;

    public e(FrameLayout frameLayout, b bVar) {
        super(frameLayout, bVar);
        this.i = false;
        this.k = new AtomicReference();
    }

    public static /* synthetic */ Object j(e eVar, Surface surface, iy$a iy_a) {
        eVar.getClass();
        wn2.a("TextureViewImpl", "Surface set on Preview.");
        wt4 wt4Var = eVar.h;
        Executor executorA = b70.a();
        Objects.requireNonNull(iy_a);
        wt4Var.t(surface, executorA, new ky4(iy_a));
        return "provideSurface[request=" + eVar.h + " surface=" + surface + "]";
    }

    public static /* synthetic */ void k(e eVar, Surface surface, yl2 yl2Var, wt4 wt4Var) {
        eVar.getClass();
        wn2.a("TextureViewImpl", "Safe to release surface.");
        eVar.o();
        surface.release();
        if (eVar.g == yl2Var) {
            eVar.g = null;
        }
        if (eVar.h == wt4Var) {
            eVar.h = null;
        }
    }

    public static /* synthetic */ void l(e eVar, wt4 wt4Var) {
        wt4 wt4Var2 = eVar.h;
        if (wt4Var2 != null && wt4Var2 == wt4Var) {
            eVar.h = null;
            eVar.g = null;
        }
        eVar.o();
    }

    public static /* synthetic */ Object m(e eVar, iy$a iy_a) {
        eVar.k.set(iy_a);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.c
    public View b() {
        return this.e;
    }

    @Override // androidx.camera.view.c
    public Bitmap c() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // androidx.camera.view.c
    public void d() {
        p();
    }

    @Override // androidx.camera.view.c
    public void e() {
        this.i = true;
    }

    @Override // androidx.camera.view.c
    public void g(wt4 wt4Var, c$a c_a) {
        this.a = wt4Var.p();
        this.l = c_a;
        n();
        wt4 wt4Var2 = this.h;
        if (wt4Var2 != null) {
            wt4Var2.w();
        }
        this.h = wt4Var;
        wt4Var.k(mk0.g(this.e.getContext()), new gy4(this, wt4Var));
        q();
    }

    @Override // androidx.camera.view.c
    public yl2 i() {
        return iy.a(new hy4(this));
    }

    public void n() {
        hw3.g(this.b);
        hw3.g(this.a);
        TextureView textureView = new TextureView(this.b.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout$LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new e$a(this));
        this.b.removeAllViews();
        this.b.addView(this.e);
    }

    public final void o() {
        c$a c_a = this.l;
        if (c_a != null) {
            c_a.a();
            this.l = null;
        }
    }

    public final void p() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    public void q() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        wt4 wt4Var = this.h;
        yl2 yl2VarA = iy.a(new iy4(this, surface));
        this.g = yl2VarA;
        yl2VarA.a(new jy4(this, surface, yl2VarA, wt4Var), mk0.g(this.e.getContext()));
        f();
    }
}
