package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o51$a {
    public static l51 a(r30 r30Var) {
        Long l = (Long) r30Var.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l != null) {
            return m51.b(l.longValue());
        }
        return null;
    }
}
