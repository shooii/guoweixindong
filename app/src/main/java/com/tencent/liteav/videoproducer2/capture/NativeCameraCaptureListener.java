package com.tencent.liteav.videoproducer2.capture;

import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class NativeCameraCaptureListener implements SurfaceTexture$OnFrameAvailableListener, CameraEventCallback {
    private final CustomHandler mCallbackHandler = new CustomHandler(Looper.myLooper());
    private long mNativeHandle;

    public NativeCameraCaptureListener(long j) {
        this.mNativeHandle = j;
    }

    public static /* synthetic */ void lambda$null$0(NativeCameraCaptureListener nativeCameraCaptureListener, int i) {
        nativeOnCameraError(nativeCameraCaptureListener.mNativeHandle, i);
    }

    public static /* synthetic */ void lambda$null$2(NativeCameraCaptureListener nativeCameraCaptureListener, SurfaceTexture surfaceTexture) {
        nativeOnFrameAvailable(nativeCameraCaptureListener.mNativeHandle, surfaceTexture);
    }

    public static /* synthetic */ void lambda$onCameraError$1(NativeCameraCaptureListener nativeCameraCaptureListener, int i) {
        nativeCameraCaptureListener.runInNative(e.a(nativeCameraCaptureListener, i));
    }

    public static /* synthetic */ void lambda$onFrameAvailable$3(NativeCameraCaptureListener nativeCameraCaptureListener, SurfaceTexture surfaceTexture) {
        nativeCameraCaptureListener.runInNative(d.a(nativeCameraCaptureListener, surfaceTexture));
    }

    private static native void nativeOnCameraError(long j, int i);

    private static native void nativeOnFrameAvailable(long j, SurfaceTexture surfaceTexture);

    private synchronized void runInNative(Runnable runnable) {
        if (this.mNativeHandle != 0) {
            runnable.run();
        }
    }

    public Handler getCallbackHandler() {
        return this.mCallbackHandler;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CameraEventCallback
    public void onCameraError(CameraControllerInterface cameraControllerInterface, int i) {
        this.mCallbackHandler.runOrPost(b.a(this, i));
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.mCallbackHandler.runOrPost(c.a(this, surfaceTexture));
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandle = 0L;
    }
}
