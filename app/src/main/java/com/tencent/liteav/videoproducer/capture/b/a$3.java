package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager$AvailabilityCallback;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$3 extends CameraManager$AvailabilityCallback {
    final /* synthetic */ a a;

    public a$3(a aVar) {
        this.a = aVar;
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        super.onCameraAccessPrioritiesChanged();
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public final void onCameraAvailable(String str) {
        super.onCameraAvailable(str);
        LiteavLog.i("Camera2Controller", "onCameraAvailable: ".concat(String.valueOf(str)));
        if (!a.b(this.a) && a.a(a.c(this.a)).equals(str) && a.a(this.a).get()) {
            LiteavLog.w("Camera2Controller", "Current camera is available, it could be interrupted by system app.");
            a aVar = this.a;
            a.a(aVar, false, (CameraDevice) a.d(aVar).get());
            a.b(this.a, 1);
        }
    }

    @Override // android.hardware.camera2.CameraManager$AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        super.onCameraUnavailable(str);
        LiteavLog.i("Camera2Controller", "onCameraUnavailable: ".concat(String.valueOf(str)));
    }
}
