package com.tencent.liteav.videoproducer.capture.camerax;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CameraXController$1 extends CameraCaptureSession$CaptureCallback {
    final /* synthetic */ CameraXController a;

    public CameraXController$1(CameraXController cameraXController) {
        this.a = cameraXController;
    }

    public static /* synthetic */ void a(CameraXController$1 cameraXController$1, TotalCaptureResult totalCaptureResult) {
        CameraXController.a(cameraXController$1.a, totalCaptureResult);
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        CameraXController.a(this.a).a(f.a(this, totalCaptureResult));
    }
}
