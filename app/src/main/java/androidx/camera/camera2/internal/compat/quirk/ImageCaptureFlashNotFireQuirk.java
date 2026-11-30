package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import defpackage.r30;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {
    public static final List a = Arrays.asList("itel w6004");
    public static final List b = Arrays.asList("sm-j700f", "sm-j710f");

    public static boolean d(r30 r30Var) {
        List list = b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) r30Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || a.contains(str.toLowerCase(locale));
    }
}
