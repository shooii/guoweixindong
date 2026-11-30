package com.tencent.liteav.videoproducer.capture.camerax;

import com.tencent.liteav.videoproducer.capture.CameraCaptureParams;
import defpackage.yl2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final CameraXController a;
    private final yl2 b;
    private final CameraCaptureParams c;

    private b(CameraXController cameraXController, yl2 yl2Var, CameraCaptureParams cameraCaptureParams) {
        this.a = cameraXController;
        this.b = yl2Var;
        this.c = cameraCaptureParams;
    }

    public static Runnable a(CameraXController cameraXController, yl2 yl2Var, CameraCaptureParams cameraCaptureParams) {
        return new b(cameraXController, yl2Var, cameraCaptureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController.a(this.a, this.b, this.c);
    }
}
