package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$b extends CameraDevice$StateCallback {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ l00 b;

    public l00$b(l00 l00Var, iy$a iy_a) {
        this.b = l00Var;
        this.a = iy_a;
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onClosed(CameraDevice cameraDevice) {
        this.b.Z("openCameraConfigAndClose camera closed");
        this.a.c(null);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onDisconnected(CameraDevice cameraDevice) {
        this.b.Z("openCameraConfigAndClose camera disconnected");
        this.a.c(null);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onError(CameraDevice cameraDevice, int i) {
        this.b.Z("openCameraConfigAndClose camera error " + i);
        this.a.c(null);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onOpened(CameraDevice cameraDevice) {
        this.b.Z("openCameraConfigAndClose camera opened");
        yl2 yl2VarQ = l00.Q(this.b, cameraDevice);
        Objects.requireNonNull(cameraDevice);
        yl2VarQ.a(new m00(cameraDevice), l00.M(this.b));
    }
}
