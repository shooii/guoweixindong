package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d40 {
    public final d40$a a;

    public d40(CameraDevice cameraDevice, Handler handler) {
        this.a = new g40(cameraDevice);
    }

    public static d40 b(CameraDevice cameraDevice, Handler handler) {
        return new d40(cameraDevice, handler);
    }

    public void a(nf4 nf4Var) {
        this.a.a(nf4Var);
    }
}
