package defpackage;

import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l40 {
    public static CameraDevice$StateCallback a(List list) {
        if (list.isEmpty()) {
            return b();
        }
        return list.size() == 1 ? (CameraDevice$StateCallback) list.get(0) : new l40$a(list);
    }

    public static CameraDevice$StateCallback b() {
        return new l40$b();
    }
}
