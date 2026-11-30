package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class sa {
    public static void a(CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback, CameraCaptureSession cameraCaptureSession, Surface surface) {
        cameraCaptureSession$StateCallback.onSurfacePrepared(cameraCaptureSession, surface);
    }
}
