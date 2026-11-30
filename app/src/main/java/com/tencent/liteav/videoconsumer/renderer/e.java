package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder$Callback;
import android.view.SurfaceView;
import android.view.View$OnLayoutChangeListener;
import android.view.ViewGroup$LayoutParams;
import android.widget.FrameLayout$LayoutParams;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e extends RenderViewHelperInterface {
    private final String a;
    private final CustomHandler b;
    private final RenderViewHelperInterface$RenderViewListener c;
    private SurfaceView d;
    private final Size e;
    private final Size f;
    private GLConstants$GLScaleType g;
    private boolean h;
    private boolean i;
    private final SurfaceHolder$Callback j;
    private final View$OnLayoutChangeListener k;

    public e(String str, SurfaceView surfaceView, RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener) {
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.b = customHandler;
        this.e = new Size();
        this.f = new Size();
        this.g = null;
        this.h = false;
        this.i = true;
        this.j = new e$1(this);
        this.k = new e$2(this);
        String str2 = str + "SurfaceViewRenderHelper_" + hashCode();
        this.a = str2;
        this.c = renderViewHelperInterface$RenderViewListener;
        if (surfaceView == null) {
            LiteavLog.w(str2, "surfaceView is null.");
        } else {
            this.d = surfaceView;
            customHandler.post(f.a(this, surfaceView));
        }
    }

    public static /* synthetic */ void a(e eVar, SurfaceView surfaceView) {
        SurfaceHolder holder = surfaceView.getHolder();
        if (holder.getSurface().isValid()) {
            Surface surface = holder.getSurface();
            Rect surfaceFrame = holder.getSurfaceFrame();
            LiteavLog.i(eVar.a, "construct,surface=%s,Size(%dx%d)", surface, Integer.valueOf(surfaceFrame.width()), Integer.valueOf(surfaceFrame.height()));
            eVar.a(surface);
        } else {
            LiteavLog.i(eVar.a, "construct,surfaceView not valid.");
        }
        holder.addCallback(eVar.j);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    private void b() {
        double d;
        SurfaceView surfaceView = this.d;
        if (surfaceView == null || !(surfaceView.getParent() instanceof TXCloudVideoView)) {
            return;
        }
        TXCloudVideoView tXCloudVideoView = (TXCloudVideoView) this.d.getParent();
        Size size = new Size(tXCloudVideoView.getWidth(), tXCloudVideoView.getHeight());
        if (this.e.isValid() && size.isValid()) {
            if (!this.f.isValid()) {
                tXCloudVideoView.addOnLayoutChangeListener(this.k);
            }
            this.f.set(size);
            double dAspectRatio = size.aspectRatio();
            double dAspectRatio2 = this.e.aspectRatio();
            GLConstants$GLScaleType gLConstants$GLScaleType = this.g;
            double d2 = 1.0d;
            if (dAspectRatio2 < dAspectRatio) {
                if (gLConstants$GLScaleType == GLConstants$GLScaleType.FIT_CENTER) {
                    double d3 = dAspectRatio2 / dAspectRatio;
                    d = 1.0d;
                    d2 = d3;
                } else if (gLConstants$GLScaleType == GLConstants$GLScaleType.CENTER_CROP) {
                    d = dAspectRatio / dAspectRatio2;
                } else {
                    d = 1.0d;
                }
            } else if (gLConstants$GLScaleType == GLConstants$GLScaleType.FIT_CENTER) {
                d = dAspectRatio / dAspectRatio2;
            } else if (gLConstants$GLScaleType == GLConstants$GLScaleType.CENTER_CROP) {
                double d4 = dAspectRatio2 / dAspectRatio;
                d = 1.0d;
                d2 = d4;
            } else {
                d = 1.0d;
            }
            ViewGroup$LayoutParams layoutParams = this.d.getLayoutParams();
            layoutParams.width = (int) (((double) size.getWidth()) * d2);
            layoutParams.height = (int) (((double) size.getHeight()) * d);
            if (layoutParams instanceof FrameLayout$LayoutParams) {
                ((FrameLayout$LayoutParams) layoutParams).gravity = 17;
            }
            this.d.setLayoutParams(layoutParams);
            LiteavLog.i(this.a, "adjust view size to %d*%d", Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height));
        }
    }

    public static /* synthetic */ void c(e eVar) {
        LiteavLog.i(eVar.a, "release,mSurfaceView=" + eVar.d);
        if (eVar.d == null) {
            return;
        }
        eVar.a();
        eVar.d.getHolder().removeCallback(eVar.j);
        eVar.d = null;
    }

    public static /* synthetic */ String d(e eVar) {
        return eVar.a;
    }

    public static /* synthetic */ void e(e eVar) {
        eVar.a();
    }

    public static /* synthetic */ boolean f(e eVar) {
        return eVar.h;
    }

    public static /* synthetic */ Size g(e eVar) {
        return eVar.f;
    }

    public static /* synthetic */ void h(e eVar) {
        eVar.b();
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void checkViewAvailability() {
        this.b.post(h.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final Matrix getTransformMatrix(int i, int i2) {
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, -1.0f, i / 2.0f, i2 / 2.0f);
        return matrix;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final boolean isUsingTextureView() {
        return false;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final boolean isVisible() {
        return this.i;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void release(boolean z) {
        this.b.post(g.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void updateVideoFrameInfo(GLConstants$GLScaleType gLConstants$GLScaleType, int i, int i2, boolean z) {
        if (this.g == gLConstants$GLScaleType && this.h == z) {
            Size size = this.e;
            if (size.width == i && size.height == i2) {
                return;
            }
        }
        this.h = z;
        this.g = gLConstants$GLScaleType;
        this.e.set(i, i2);
        if (this.h) {
            this.b.runOrPost(i.a(this));
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void enableNonUniformScale(boolean z) {
    }

    public static /* synthetic */ void a(e eVar, Surface surface) {
        eVar.a(surface);
    }

    public static /* synthetic */ void a(e eVar) {
        eVar.b();
    }

    private void a(Surface surface) {
        RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener = this.c;
        if (renderViewHelperInterface$RenderViewListener != null) {
            renderViewHelperInterface$RenderViewListener.onSurfaceChanged(surface, false);
        }
    }

    private void a() {
        RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener = this.c;
        if (renderViewHelperInterface$RenderViewListener != null) {
            renderViewHelperInterface$RenderViewListener.onSurfaceDestroy();
        }
    }

    public static /* synthetic */ void b(e eVar) {
        SurfaceView surfaceView = eVar.d;
        if (surfaceView == null) {
            LiteavLog.i(eVar.a, "view is not available when surfaceView is null");
            return;
        }
        Surface surface = surfaceView.getHolder().getSurface();
        boolean z = surface != null && surface.isValid();
        if (!z || eVar.d.getWidth() == 0 || eVar.d.getHeight() == 0 || !eVar.d.isShown()) {
            String str = eVar.a;
            SurfaceView surfaceView2 = eVar.d;
            LiteavLog.i(str, "%s is not available when isShown:%b, surface isValid:%b", surfaceView2, Boolean.valueOf(surfaceView2.isShown()), Boolean.valueOf(z));
        }
        eVar.i = eVar.d.isShown();
    }
}
