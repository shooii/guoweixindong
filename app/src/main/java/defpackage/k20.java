package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.hardware.camera2.CaptureRequest$Key;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k20 extends g80 {
    public static final bi0$a P = bi0$a.a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final bi0$a Q = bi0$a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final bi0$a R = bi0$a.a("camera2.cameraDevice.stateCallback", CameraDevice$StateCallback.class);
    public static final bi0$a S = bi0$a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession$StateCallback.class);
    public static final bi0$a T = bi0$a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession$CaptureCallback.class);
    public static final bi0$a U = bi0$a.a("camera2.captureRequest.tag", Object.class);
    public static final bi0$a V = bi0$a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    public k20(bi0 bi0Var) {
        super(bi0Var);
    }

    public static bi0$a e0(CaptureRequest$Key captureRequest$Key) {
        return bi0$a.b("camera2.captureRequest.option." + captureRequest$Key.getName(), Object.class, captureRequest$Key);
    }

    public g80 f0() {
        return g80$a.e(m()).d();
    }

    public int g0(int i) {
        return ((Integer) m().b(P, Integer.valueOf(i))).intValue();
    }

    public CameraDevice$StateCallback h0(CameraDevice$StateCallback cameraDevice$StateCallback) {
        return (CameraDevice$StateCallback) m().b(R, cameraDevice$StateCallback);
    }

    public String i0(String str) {
        return (String) m().b(V, str);
    }

    public CameraCaptureSession$CaptureCallback j0(CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return (CameraCaptureSession$CaptureCallback) m().b(T, cameraCaptureSession$CaptureCallback);
    }

    public CameraCaptureSession$StateCallback k0(CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback) {
        return (CameraCaptureSession$StateCallback) m().b(S, cameraCaptureSession$StateCallback);
    }

    public long l0(long j) {
        return ((Long) m().b(Q, Long.valueOf(j))).longValue();
    }
}
