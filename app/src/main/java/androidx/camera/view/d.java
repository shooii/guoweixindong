package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import defpackage.bu4;
import defpackage.cu4;
import defpackage.du4;
import defpackage.hw3;
import defpackage.mk0;
import defpackage.vw1;
import defpackage.wn2;
import defpackage.wt4;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d extends c {
    public SurfaceView e;
    public final d$b f;

    public d(FrameLayout frameLayout, b bVar) {
        super(frameLayout, bVar);
        this.f = new d$b(this);
    }

    public static /* synthetic */ void j(d dVar, wt4 wt4Var, c$a c_a) {
        dVar.f.e(wt4Var, c_a);
    }

    public static /* synthetic */ void k(Semaphore semaphore, int i) {
        if (i == 0) {
            wn2.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            wn2.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i);
        }
        semaphore.release();
    }

    public static boolean m(SurfaceView surfaceView, Size size, wt4 wt4Var) {
        return surfaceView != null && Objects.equals(size, wt4Var.p());
    }

    @Override // androidx.camera.view.c
    public View b() {
        return this.e;
    }

    @Override // androidx.camera.view.c
    public Bitmap c() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap$Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        d$a.a(this.e, bitmapCreateBitmap, new du4(semaphore), new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                wn2.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e) {
            wn2.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.c
    public void g(wt4 wt4Var, c$a c_a) {
        if (!m(this.e, this.a, wt4Var)) {
            this.a = wt4Var.p();
            l();
        }
        if (c_a != null) {
            wt4Var.k(mk0.g(this.e.getContext()), new bu4(c_a));
        }
        this.e.post(new cu4(this, wt4Var, c_a));
    }

    @Override // androidx.camera.view.c
    public yl2 i() {
        return vw1.p(null);
    }

    public void l() {
        hw3.g(this.b);
        hw3.g(this.a);
        SurfaceView surfaceView = new SurfaceView(this.b.getContext());
        this.e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout$LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.b.removeAllViews();
        this.b.addView(this.e);
        this.e.getHolder().addCallback(this.f);
    }

    @Override // androidx.camera.view.c
    public void d() {
    }

    @Override // androidx.camera.view.c
    public void e() {
    }
}
