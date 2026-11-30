package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import defpackage.tz3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ExtraSupportedOutputSizeQuirk implements tz3 {
    public static boolean f() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean g() {
        return f();
    }

    public Size[] d(int i) {
        return (i == 34 && f()) ? e() : new Size[0];
    }

    public final Size[] e() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }
}
