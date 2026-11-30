package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e64$a extends CameraCaptureSession$CaptureCallback {
    public final yl2 a = iy.a(new d64(this));
    public iy$a b;

    public static /* synthetic */ Object a(e64$a e64_a, iy$a iy_a) {
        e64_a.b = iy_a;
        return "RequestCompleteListener[" + e64_a + "]";
    }

    public final void b() {
        iy$a iy_a = this.b;
        if (iy_a != null) {
            iy_a.c(null);
            this.b = null;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        b();
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        b();
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
        b();
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
        b();
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        b();
    }
}
