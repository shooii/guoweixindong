package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a extends RenderViewHelperInterface {
    private final String a;
    private final CustomHandler b;
    private final RenderViewHelperInterface$RenderViewListener c;
    private Surface d;

    public a(String str, Surface surface, RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener) {
        CustomHandler customHandler = new CustomHandler(Looper.getMainLooper());
        this.b = customHandler;
        String str2 = str + "SurfaceRenderHelper_" + hashCode();
        this.a = str2;
        this.c = renderViewHelperInterface$RenderViewListener;
        if (surface == null) {
            LiteavLog.w(str2, "surface is null.");
        } else {
            this.d = surface;
            customHandler.post(b.a(this, surface));
        }
    }

    public static /* synthetic */ void a(a aVar) {
        Surface surface = aVar.d;
        if (surface == null) {
            LiteavLog.i(aVar.a, "view is not available when surface is null");
        } else {
            if (surface.isValid()) {
                return;
            }
            LiteavLog.i(aVar.a, "view is not available when %s is not valid", aVar.d);
        }
    }

    public static /* synthetic */ void b(a aVar) {
        LiteavLog.i(aVar.a, "release,mSurface=" + aVar.d);
        if (aVar.d == null) {
            return;
        }
        RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener = aVar.c;
        if (renderViewHelperInterface$RenderViewListener != null) {
            renderViewHelperInterface$RenderViewListener.onSurfaceDestroy();
        }
        aVar.d = null;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void checkViewAvailability() {
        this.b.post(d.a(this));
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
        return true;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void release(boolean z) {
        this.b.post(c.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void enableNonUniformScale(boolean z) {
    }

    public static /* synthetic */ void a(a aVar, Surface surface) {
        LiteavLog.i(aVar.a, "construct,surface=".concat(String.valueOf(surface)));
        RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener = aVar.c;
        if (renderViewHelperInterface$RenderViewListener != null) {
            renderViewHelperInterface$RenderViewListener.onSurfaceChanged(surface, false);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface
    public final void updateVideoFrameInfo(GLConstants$GLScaleType gLConstants$GLScaleType, int i, int i2, boolean z) {
    }
}
