package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j30 extends k30 {
    public j30(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // defpackage.i30$a
    public int b(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.captureBurstRequests(list, executor, cameraCaptureSession$CaptureCallback);
    }

    @Override // defpackage.i30$a
    public int c(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.setRepeatingBurstRequests(list, executor, cameraCaptureSession$CaptureCallback);
    }

    @Override // defpackage.i30$a
    public int d(CaptureRequest captureRequest, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.setSingleRepeatingRequest(captureRequest, executor, cameraCaptureSession$CaptureCallback);
    }
}
