package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import defpackage.r30;
import defpackage.tz3;
import defpackage.xm4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CamcorderProfileResolutionQuirk implements tz3 {
    public final xm4 a;
    public List b = null;

    public CamcorderProfileResolutionQuirk(r30 r30Var) {
        this.a = r30Var.e();
    }

    public static boolean d(r30 r30Var) {
        Integer num = (Integer) r30Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
