package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i30 {
    public final i30$a a;

    public i30(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.a = new j30(cameraCaptureSession);
    }

    public static i30 e(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new i30(cameraCaptureSession, handler);
    }

    public int a(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.b(list, executor, cameraCaptureSession$CaptureCallback);
    }

    public int b(List list, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.c(list, executor, cameraCaptureSession$CaptureCallback);
    }

    public int c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return this.a.d(captureRequest, executor, cameraCaptureSession$CaptureCallback);
    }

    public CameraCaptureSession d() {
        return this.a.a();
    }
}
