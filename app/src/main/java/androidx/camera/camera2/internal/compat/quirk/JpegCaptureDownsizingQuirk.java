package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import defpackage.r30;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {
    public static final Set a = new HashSet(Arrays.asList("redmi note 8 pro"));

    public static boolean d(r30 r30Var) {
        return a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) r30Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
