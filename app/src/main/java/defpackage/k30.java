package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k30 implements i30$a {
    public final CameraCaptureSession a;
    public final Object b;

    public k30(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.a = (CameraCaptureSession) hw3.g(cameraCaptureSession);
        this.b = obj;
    }

    @Override // defpackage.i30$a
    public CameraCaptureSession a() {
        return this.a;
    }
}
