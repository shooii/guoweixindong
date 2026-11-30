package com.tencent.liteav.videoproducer2.capture;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.rtmp.video.ScreenCaptureService;
import com.tencent.rtmp.video.VirtualDisplayManagerProxy;
import com.tencent.rtmp.video.VirtualDisplayWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class NativeScreenCapture {
    private static final String TAG = "NativeScreenCapture";
    static boolean sIsCaptureClassExist = false;
    static boolean sIsCheck = false;
    private NativeScreenCaptureListener mListener;
    private MediaProjection mMediaProjection;
    private j mScreenCaptureBridge;
    private Surface mSurface;

    public NativeScreenCapture(Surface surface, MediaProjection mediaProjection, NativeScreenCaptureListener nativeScreenCaptureListener) {
        this.mSurface = surface;
        this.mMediaProjection = mediaProjection;
        this.mListener = nativeScreenCaptureListener;
    }

    private static boolean checkIfScreenCaptureClassExist() {
        boolean z;
        if (sIsCheck) {
            return sIsCaptureClassExist;
        }
        try {
            int i = ScreenCaptureService.a;
            try {
                LiteavLog.i(TAG, "Detect screen capture class!");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = true;
                LiteavLog.e(TAG, "Detect screen capture class failed!");
            }
        } catch (ClassNotFoundException unused2) {
            z = false;
        }
        sIsCaptureClassExist = z;
        sIsCheck = true;
        return z;
    }

    public void startVirtualDisplaySync(int i, int i2) {
        if (!checkIfScreenCaptureClassExist()) {
            this.mListener.onClassNotFound();
            return;
        }
        j jVar = this.mScreenCaptureBridge;
        if (jVar == null) {
            j jVar2 = new j(this.mSurface, i, i2, this.mMediaProjection, this.mListener);
            this.mScreenCaptureBridge = jVar2;
            jVar = jVar2;
        }
        VirtualDisplayManagerProxy.getInstance().startVirtualDisplaySync(jVar.a, jVar.c, jVar.d, jVar.b, jVar.f);
    }

    public void stopVirtualDisplaySync() {
        if (!checkIfScreenCaptureClassExist()) {
            this.mListener.onClassNotFound();
            return;
        }
        j jVar = this.mScreenCaptureBridge;
        if (jVar != null) {
            VirtualDisplayWrapper virtualDisplayWrapper = jVar.e;
            if (virtualDisplayWrapper != null) {
                virtualDisplayWrapper.release();
                jVar.e = null;
            }
            VirtualDisplayManagerProxy.getInstance().stopVirtualDisplaySync(jVar.a);
            this.mScreenCaptureBridge = null;
        }
    }

    public void updateVirtualDisplaySync(int i, int i2, boolean z) {
        if (!checkIfScreenCaptureClassExist()) {
            this.mListener.onClassNotFound();
            return;
        }
        j jVar = this.mScreenCaptureBridge;
        if (jVar == null) {
            LiteavLog.e(TAG, "Must start first!");
            return;
        }
        jVar.c = i;
        jVar.d = i2;
        LiteavLog.i("ScreenCaptureBridge", "updateVirtualDisplaySync:[wxh:" + i + "x" + i2 + "|restart:" + z + "]");
        VirtualDisplayWrapper virtualDisplayWrapper = jVar.e;
        if (virtualDisplayWrapper != null && !z) {
            virtualDisplayWrapper.resize(i, i2);
            return;
        }
        if (virtualDisplayWrapper != null) {
            virtualDisplayWrapper.release();
            jVar.e = null;
        }
        VirtualDisplayManagerProxy.getInstance().updateVirtualDisplaySizeSync(jVar.a, jVar.c, jVar.d, jVar.f);
    }
}
