package defpackage;

import android.hardware.camera2.CameraCaptureSession$StateCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l30 {
    public static CameraCaptureSession$StateCallback a(List list) {
        if (list.isEmpty()) {
            return b();
        }
        return list.size() == 1 ? (CameraCaptureSession$StateCallback) list.get(0) : new l30$a(list);
    }

    public static CameraCaptureSession$StateCallback b() {
        return new l30$b();
    }
}
