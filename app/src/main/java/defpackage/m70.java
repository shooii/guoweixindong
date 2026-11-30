package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m70 extends u20 {
    public final CameraCaptureSession$CaptureCallback a;

    public m70(CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        if (cameraCaptureSession$CaptureCallback != null) {
            this.a = cameraCaptureSession$CaptureCallback;
        } else {
            lj5.a("captureCallback is null");
            throw null;
        }
    }

    public static m70 e(CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return new m70(cameraCaptureSession$CaptureCallback);
    }

    public CameraCaptureSession$CaptureCallback f() {
        return this.a;
    }
}
