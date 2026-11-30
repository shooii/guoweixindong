package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Bitmap;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
class NativeRenderViewListener implements RenderViewHelperInterface$RenderViewListener {
    private long mNativeHandler;

    public NativeRenderViewListener(long j) {
        this.mNativeHandler = j;
    }

    private static native void nativeOnRequestRedraw(long j, Bitmap bitmap);

    private static native void nativeOnSurfaceChanged(long j, Surface surface, boolean z);

    private static native void nativeOnSurfaceDestroy(long j);

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface$RenderViewListener
    public synchronized void onRequestRedraw(Bitmap bitmap) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnRequestRedraw(j, bitmap);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface$RenderViewListener
    public synchronized void onSurfaceChanged(Surface surface, boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnSurfaceChanged(j, surface, z);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.RenderViewHelperInterface$RenderViewListener
    public synchronized void onSurfaceDestroy() {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnSurfaceDestroy(j);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }
}
