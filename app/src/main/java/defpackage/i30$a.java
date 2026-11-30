package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface i30$a {
    CameraCaptureSession a();

    int b(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);

    int c(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);

    int d(CaptureRequest captureRequest, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);
}
