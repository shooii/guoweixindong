package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.c$a;
import com.tencent.liteav.videobase.videobase.c$b;
import com.tencent.liteav.videobase.videobase.c$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
class NativeVideoCaptureListener implements CaptureSourceInterface$CaptureSourceListener {
    private static final String TAG = "NativeVideoCaptureListener";
    private long mNativeHandler;

    public NativeVideoCaptureListener(long j) {
        this.mNativeHandler = j;
    }

    private static native void nativeOnAutoFocusEnabled(long j, boolean z);

    private static native void nativeOnCaptureError(long j, int i, String str);

    private static native void nativeOnCaptureFirstFrame(long j);

    private static native void nativeOnCapturePaused(long j);

    private static native void nativeOnCaptureResumed(long j);

    private static native void nativeOnCaptureStopped(long j);

    private static native void nativeOnFrameAvailable(long j, PixelFrame pixelFrame);

    private static native void nativeOnScreenDisplayOrientationChanged(long j, int i);

    private static native void nativeOnStartFinish(long j, boolean z);

    private static native void nativeOnZoomEnabled(long j, boolean z);

    public synchronized void notifyError(c$a c_a, String str) {
        if (this.mNativeHandler == 0) {
            return;
        }
        int iA = com.tencent.liteav.videobase.videobase.c.a(c_a);
        if (iA != 0) {
            nativeOnCaptureError(this.mNativeHandler, iA, str);
            return;
        }
        LiteavLog.i(TAG, "notifyError error code:" + c_a + ", do not need transfer to LiteAvCode:" + iA);
    }

    public synchronized void notifyEvent(c$b c_b, Object obj, String str) {
        long j = this.mNativeHandler;
        if (j == 0) {
            return;
        }
        if (c_b == c$b.EVT_VIDEO_CAPTURE_FIRST_FRAME) {
            nativeOnCaptureFirstFrame(j);
            return;
        }
        if (c_b == c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_INTERRUPTED) {
            nativeOnCapturePaused(j);
        } else if (c_b == c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_RESUME) {
            nativeOnCaptureResumed(j);
        } else {
            if (c_b == c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_STOP_SUCCESS) {
                nativeOnCaptureStopped(j);
            }
        }
    }

    public synchronized void notifyWarning(c$c c_c, String str) {
    }

    public synchronized void onCameraTouchEnable(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnAutoFocusEnabled(j, !z);
        }
    }

    public synchronized void onCameraZoomEnable(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnZoomEnabled(j, z);
        }
    }

    public synchronized void onCaptureError() {
    }

    public synchronized void onCaptureFirstFrame() {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnCaptureFirstFrame(j);
        }
    }

    public synchronized void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnFrameAvailable(j, pixelFrame);
        }
    }

    public synchronized void onScreenDisplayOrientationChanged(l lVar) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnScreenDisplayOrientationChanged(j, l.a(lVar));
        }
    }

    public synchronized void onStartFinish(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnStartFinish(j, z);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }

    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.d dVar, Object obj) {
    }

    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.d dVar, int i, Object obj) {
    }

    public void notifyEvent(c$b c_b, int i, String str) {
    }
}
