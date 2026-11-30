package com.tencent.liteav.videoproducer.capture;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Process;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videoproducer.capture.camerax.CameraXController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public abstract class CameraControllerInterface {
    public static final int CAMERA_ERROR_DEVICE = 4;
    public static final int CAMERA_ERROR_DISABLED = 2;
    public static final int CAMERA_ERROR_EMPTY = 5;
    public static final int CAMERA_ERROR_OCCUPIED = 1;
    public static final int CAMERA_ERROR_SERVER_DIED = 3;
    public static final int CAMERA_ERROR_UNKNOWN = 0;
    public static final int CAMERA_FACE_AE_STRATEGY_ALWAYS_ON = 1;
    public static final int CAMERA_FACE_AE_STRATEGY_BACK_ONLY = 3;
    public static final int CAMERA_FACE_AE_STRATEGY_FRONT_ONLY = 2;
    public static final int CAMERA_FACE_AE_STRATEGY_OFF = 0;
    private static final String TAG = "CameraControllerInterface";

    public static CameraControllerInterface createCameraController(int i, Handler handler) {
        CameraControllerInterface cameraXController;
        CameraControllerInterface aVar;
        CameraControllerInterface$a cameraControllerInterface$aA = CameraControllerInterface$a.a(i);
        int i2 = CameraControllerInterface$1.a[cameraControllerInterface$aA.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                aVar = new com.tencent.liteav.videoproducer.capture.a.a();
            } else {
                handler.getClass();
                cameraXController = new com.tencent.liteav.videoproducer.capture.b.a(new b(handler));
            }
            LiteavLog.i(TAG, "createCameraController, CameraAPIType:" + cameraControllerInterface$aA + ", return camera controller: " + aVar);
            return aVar;
        }
        handler.getClass();
        cameraXController = new CameraXController(new a(handler));
        aVar = cameraXController;
        LiteavLog.i(TAG, "createCameraController, CameraAPIType:" + cameraControllerInterface$aA + ", return camera controller: " + aVar);
        return aVar;
    }

    public static boolean hasCameraPermission() {
        Context applicationContext = ContextUtils.getApplicationContext();
        return applicationContext == null || LiteavSystemInfo.getSystemOSVersionInt() < 23 || applicationContext.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0;
    }

    public abstract void enableCameraDynamicFps(boolean z);

    public abstract void enableFaceDetection(boolean z);

    public abstract void enableTapToFocus(boolean z);

    public abstract FaceRect getCameraFaceRect();

    public abstract l getCameraSystemRotation();

    public abstract int getCameraSystemRotationValue();

    public abstract int getCurrentCameraISO();

    public abstract float getExposureCompensationStep();

    public abstract int getMaxZoom();

    public abstract Size getPreviewSize();

    public abstract boolean isCameraAutoFocusFaceModeSupported();

    public abstract boolean isCameraFocusPositionInPreviewSupported();

    public abstract boolean isCurrentPreviewSizeAspectRatioMatch(int i, int i2, boolean z);

    public abstract boolean isTorchSupported();

    public abstract boolean isZoomSupported();

    public abstract void setCameraRotationCorrectionValue(int i);

    public abstract void setCameraStabilizationMode(int i);

    public abstract void setExposureCompensation(int i);

    public abstract void setExposureCompensationNormalization(float f);

    public abstract void setFaceAEStrategy(int i);

    public abstract void setResolutionStrategy(int i);

    public abstract void setZoom(float f);

    public abstract void startAutoFocusAtPosition(int i, int i2);

    public abstract boolean startCapture(CameraCaptureParams cameraCaptureParams, SurfaceTexture surfaceTexture, CameraEventCallback cameraEventCallback);

    public abstract void stopCapture();

    public abstract void turnOnTorch(boolean z);
}
