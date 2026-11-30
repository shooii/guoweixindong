package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest$Key;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l20 {
    public hd1 a;

    public l20(hd1 hd1Var) {
        this.a = hd1Var;
    }

    public l20 a(CaptureRequest$Key captureRequest$Key, Object obj) {
        this.a.a().W(k20.e0(captureRequest$Key), bi0$c.ALWAYS_OVERRIDE, obj);
        return this;
    }

    public l20 b(CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        this.a.a().I(k20.T, cameraCaptureSession$CaptureCallback);
        return this;
    }
}
