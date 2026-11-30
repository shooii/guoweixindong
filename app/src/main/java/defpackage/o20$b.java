package defpackage;

import android.hardware.camera2.CameraManager$AvailabilityCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o20$b extends CameraManager$AvailabilityCallback {
    public final /* synthetic */ o20 a;

    public o20$b(o20 o20Var) {
        this.a = o20Var;
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public void onCameraAccessPrioritiesChanged() {
        o20 o20Var = this.a;
        o20.m(o20Var, o20Var.a());
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public void onCameraAvailable(String str) {
        str.getClass();
        o20 o20Var = this.a;
        o20.m(o20Var, o20Var.a());
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public void onCameraUnavailable(String str) {
        str.getClass();
        o20 o20Var = this.a;
        o20.m(o20Var, o20Var.a());
    }
}
