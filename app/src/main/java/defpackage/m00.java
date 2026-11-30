package defpackage;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class m00 implements Runnable {
    public final /* synthetic */ CameraDevice a;

    public /* synthetic */ m00(CameraDevice cameraDevice) {
        this.a = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.close();
    }
}
