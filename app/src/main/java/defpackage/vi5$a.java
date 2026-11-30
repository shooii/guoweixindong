package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi5$a extends CameraCaptureSession$StateCallback {
    public final /* synthetic */ vi5$b a;
    public final /* synthetic */ vi5 b;

    public vi5$a(vi5 vi5Var, vi5$b vi5_b) {
        this.b = vi5Var;
        this.a = vi5_b;
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface inputSurface = cameraCaptureSession.getInputSurface();
        if (inputSurface != null) {
            this.a.d(y72.a(inputSurface, 1));
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
    }
}
