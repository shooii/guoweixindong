package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraManager$AvailabilityCallback;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e50 extends h50 {
    public e50(Context context) {
        super(context, null);
    }

    @Override // defpackage.d50$a
    public void b(Executor executor, CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback) {
        this.a.registerAvailabilityCallback(executor, cameraManager$AvailabilityCallback);
    }

    @Override // defpackage.d50$a
    public void g(CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback) {
        this.a.unregisterAvailabilityCallback(cameraManager$AvailabilityCallback);
    }
}
