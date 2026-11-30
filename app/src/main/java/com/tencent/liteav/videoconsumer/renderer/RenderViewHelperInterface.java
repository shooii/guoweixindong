package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.liteav.videobase.videobase.TXCCloudVideoViewMethodInvoker;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public abstract class RenderViewHelperInterface {
    private static final String TAG = "RenderViewHelperInterface";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.SurfaceView] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.TextureView] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static RenderViewHelperInterface create(String str, DisplayTarget displayTarget, RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener) {
        Surface surface;
        ?? textureView;
        ?? surfaceView;
        TXCloudVideoView tXCloudVideoView;
        if (displayTarget == null || displayTarget.getType() == null) {
            LiteavLog.w(TAG, "displayTarget or type is null. displayTarget=".concat(String.valueOf(displayTarget)));
            return null;
        }
        int i = RenderViewHelperInterface$1.a[displayTarget.getType().ordinal()];
        if (i == 1) {
            surface = null;
            textureView = 0;
            surfaceView = displayTarget.getSurfaceView();
            tXCloudVideoView = null;
        } else if (i != 2) {
            if (i == 3) {
                surface = displayTarget.getSurface();
                tXCloudVideoView = null;
            } else if (i != 4) {
                surface = null;
                tXCloudVideoView = null;
            } else {
                TXCloudVideoView tXCloudVideoView2 = displayTarget.getTXCloudVideoView();
                if (tXCloudVideoView2 == null) {
                    LiteavLog.w(TAG, "txCloudVideoView is null.");
                    surfaceView = 0;
                    textureView = 0;
                    tXCloudVideoView = tXCloudVideoView2;
                    surface = null;
                } else {
                    SurfaceView surfaceView2 = tXCloudVideoView2.getSurfaceView();
                    textureView = TXCCloudVideoViewMethodInvoker.getTextureViewSetByUser(tXCloudVideoView2);
                    surfaceView = surfaceView2;
                    tXCloudVideoView = tXCloudVideoView2;
                    surface = null;
                }
            }
            TXCloudVideoView tXCloudVideoView3 = tXCloudVideoView;
            textureView = tXCloudVideoView3;
            surfaceView = tXCloudVideoView3;
        } else {
            surface = null;
            tXCloudVideoView = null;
            textureView = displayTarget.getTextureView();
            surfaceView = 0;
        }
        if (surfaceView != 0) {
            return new e(str, surfaceView, renderViewHelperInterface$RenderViewListener);
        }
        if (textureView != 0) {
            return new j(str, (TextureView) textureView, renderViewHelperInterface$RenderViewListener);
        }
        if (surface != null) {
            return new a(str, surface, renderViewHelperInterface$RenderViewListener);
        }
        if (tXCloudVideoView != null) {
            return new j(str, tXCloudVideoView, renderViewHelperInterface$RenderViewListener);
        }
        LiteavLog.w(TAG, "RenderViewHelper not created. displayTarget=".concat(String.valueOf(displayTarget)));
        return null;
    }

    public static GLConstants$GLScaleType createScaleType(int i) {
        return GLConstants$GLScaleType.a(i);
    }

    public static void releaseSurface(Surface surface) {
        if (surface != null) {
            surface.release();
        }
    }

    public static void setBackgroundColor(DisplayTarget displayTarget, int i) {
        TXCloudVideoView tXCloudVideoView;
        if (displayTarget == null || displayTarget.getType() == null) {
            LiteavLog.w(TAG, "displayTarget or type is null. displayTarget=".concat(String.valueOf(displayTarget)));
        } else if (RenderViewHelperInterface$1.a[displayTarget.getType().ordinal()] == 4 && (tXCloudVideoView = displayTarget.getTXCloudVideoView()) != null) {
            TXCCloudVideoViewMethodInvoker.setBackgroundColorForInternalView(tXCloudVideoView, i);
        }
    }

    public abstract void checkViewAvailability();

    public abstract void enableNonUniformScale(boolean z);

    public abstract Matrix getTransformMatrix(int i, int i2);

    public abstract boolean isUsingTextureView();

    public abstract boolean isVisible();

    public abstract void release(boolean z);

    public abstract void updateVideoFrameInfo(GLConstants$GLScaleType gLConstants$GLScaleType, int i, int i2, boolean z);

    public static RenderViewHelperInterface create(DisplayTarget displayTarget, RenderViewHelperInterface$RenderViewListener renderViewHelperInterface$RenderViewListener) {
        return create("", displayTarget, renderViewHelperInterface$RenderViewListener);
    }
}
