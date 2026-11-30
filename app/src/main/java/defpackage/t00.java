package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class t00 {
    public static CameraCaptureSession$CaptureCallback a(List list) {
        return new t00$a(list);
    }

    public static CameraCaptureSession$CaptureCallback b(CameraCaptureSession$CaptureCallback... cameraCaptureSession$CaptureCallbackArr) {
        return a(Arrays.asList(cameraCaptureSession$CaptureCallbackArr));
    }

    public static CameraCaptureSession$CaptureCallback c() {
        return new t00$b();
    }
}
