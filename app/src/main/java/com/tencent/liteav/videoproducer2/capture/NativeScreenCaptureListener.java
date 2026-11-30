package com.tencent.liteav.videoproducer2.capture;

import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CustomHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class NativeScreenCaptureListener implements SurfaceTexture$OnFrameAvailableListener {
    private final CustomHandler mCallbackHandler = new CustomHandler(Looper.myLooper());
    private long mNativeHandle;

    public NativeScreenCaptureListener(long j) {
        this.mNativeHandle = j;
    }

    public static /* synthetic */ void access$lambda$0(NativeScreenCaptureListener nativeScreenCaptureListener) {
        nativeScreenCaptureListener.notifyCaptureError();
    }

    public static /* synthetic */ void access$lambda$1(NativeScreenCaptureListener nativeScreenCaptureListener) {
        nativeScreenCaptureListener.notifyClassNotFound();
    }

    public static /* synthetic */ void lambda$onFrameAvailable$0(NativeScreenCaptureListener nativeScreenCaptureListener, SurfaceTexture surfaceTexture) {
        nativeScreenCaptureListener.notifyFrameAvailable(surfaceTexture);
    }

    public static /* synthetic */ void lambda$onStartFinish$1(NativeScreenCaptureListener nativeScreenCaptureListener, boolean z, boolean z2) {
        nativeScreenCaptureListener.notifyStartFinish(z, z2);
    }

    private static native void nativeOnCaptureError(long j);

    private static native void nativeOnClassNotFound(long j);

    private static native void nativeOnFrameAvailable(long j, SurfaceTexture surfaceTexture);

    private static native void nativeOnStartFinish(long j, boolean z, boolean z2);

    private synchronized void notifyCaptureError() {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeOnCaptureError(j);
        }
    }

    private synchronized void notifyClassNotFound() {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeOnClassNotFound(j);
        }
    }

    private synchronized void notifyFrameAvailable(SurfaceTexture surfaceTexture) {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeOnFrameAvailable(j, surfaceTexture);
        }
    }

    private synchronized void notifyStartFinish(boolean z, boolean z2) {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeOnStartFinish(j, z, z2);
        }
    }

    public Handler getCallbackHandler() {
        return this.mCallbackHandler;
    }

    public void onCaptureError() {
        this.mCallbackHandler.runOrPost(h.a(this));
    }

    public void onClassNotFound() {
        this.mCallbackHandler.runOrPost(i.a(this));
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.mCallbackHandler.runOrPost(f.a(this, surfaceTexture));
    }

    public void onStartFinish(boolean z, boolean z2) {
        this.mCallbackHandler.runOrPost(g.a(this, z, z2));
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandle = 0L;
    }
}
