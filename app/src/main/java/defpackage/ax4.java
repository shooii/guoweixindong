package defpackage;

import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ax4 {
    public static int a(k75$b k75_b, int i) {
        int i2 = ax4$a.a[k75_b.ordinal()];
        if (i2 != 1) {
            return (i2 == 2 && c11.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i == 2 ? 5 : 2;
    }

    public static int b(k75$b k75_b, int i) {
        int i2 = ax4$a.a[k75_b.ordinal()];
        if (i2 != 1) {
            return (i2 == 2 && c11.b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i == 2 ? 5 : 1;
    }
}
