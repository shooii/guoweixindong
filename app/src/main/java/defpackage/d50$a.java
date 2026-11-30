package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraManager$AvailabilityCallback;
import android.os.Build$VERSION;
import android.os.Handler;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface d50$a {
    static d50$a h(Context context, Handler handler) {
        return Build$VERSION.SDK_INT >= 30 ? new g50(context) : new f50(context);
    }

    CameraManager a();

    void b(Executor executor, CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback);

    CameraCharacteristics c(String str);

    Set d();

    void e(String str, Executor executor, CameraDevice$StateCallback cameraDevice$StateCallback);

    String[] f();

    void g(CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback);
}
