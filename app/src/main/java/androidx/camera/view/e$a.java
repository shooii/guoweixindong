package androidx.camera.view;

import android.graphics.SurfaceTexture;
import android.view.TextureView$SurfaceTextureListener;
import defpackage.hw3;
import defpackage.iy$a;
import defpackage.mk0;
import defpackage.vw1;
import defpackage.wn2;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a implements TextureView$SurfaceTextureListener {
    public final /* synthetic */ e a;

    public e$a(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        wn2.a("TextureViewImpl", "SurfaceTexture available. Size: " + i + "x" + i2);
        e eVar = this.a;
        eVar.f = surfaceTexture;
        if (eVar.g == null) {
            eVar.q();
            return;
        }
        hw3.g(eVar.h);
        wn2.a("TextureViewImpl", "Surface invalidated " + this.a.h);
        this.a.h.n().d();
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        e eVar = this.a;
        eVar.f = null;
        yl2 yl2Var = eVar.g;
        if (yl2Var == null) {
            wn2.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }
        vw1.j(yl2Var, new e$a$a(this, surfaceTexture), mk0.g(this.a.e.getContext()));
        this.a.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        wn2.a("TextureViewImpl", "SurfaceTexture size changed: " + i + "x" + i2);
    }

    @Override // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        iy$a iy_a = (iy$a) this.a.k.getAndSet(null);
        if (iy_a != null) {
            iy_a.c(null);
        }
        this.a.getClass();
        Executor executor = this.a.m;
    }
}
