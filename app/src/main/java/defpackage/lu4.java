package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface lu4 {
    void a();

    void c(int i);

    void close();

    void d();

    CameraDevice e();

    int f(CaptureRequest captureRequest, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);

    List g(CaptureRequest captureRequest);

    int i(List list, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);

    int j(List list, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback);

    i30 k();

    lu4$c n();

    void o();

    yl2 p();
}
