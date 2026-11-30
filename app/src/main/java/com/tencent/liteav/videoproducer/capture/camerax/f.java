package com.tencent.liteav.videoproducer.capture.camerax;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class f implements Runnable {
    private final CameraXController$1 a;
    private final TotalCaptureResult b;

    private f(CameraXController$1 cameraXController$1, TotalCaptureResult totalCaptureResult) {
        this.a = cameraXController$1;
        this.b = totalCaptureResult;
    }

    public static Runnable a(CameraXController$1 cameraXController$1, TotalCaptureResult totalCaptureResult) {
        return new f(cameraXController$1, totalCaptureResult);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController$1.a(this.a, this.b);
    }
}
