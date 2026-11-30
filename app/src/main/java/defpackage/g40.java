package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g40 extends f40 {
    public g40(CameraDevice cameraDevice) {
        super((CameraDevice) hw3.g(cameraDevice), null);
    }

    @Override // defpackage.d40$a
    public void a(nf4 nf4Var) throws s20 {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) nf4Var.e();
        hw3.g(sessionConfiguration);
        try {
            this.a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw s20.toCameraAccessExceptionCompat(e);
        }
    }
}
