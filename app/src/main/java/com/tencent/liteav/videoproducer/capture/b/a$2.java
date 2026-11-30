package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$2 extends CameraCaptureSession$StateCallback {
    final /* synthetic */ a a;

    public a$2(a aVar) {
        this.a = aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        LiteavLog.e("Camera2Controller", "CameraCaptureSession onConfigureFailed!");
        a.a(this.a, false, cameraCaptureSession);
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        LiteavLog.i("Camera2Controller", "CameraCaptureSession onConfigured!");
        a.a(this.a, true, cameraCaptureSession);
    }
}
