package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TorchIsClosedAfterImageCapturingQuirk implements tz3 {
    public static final List a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi note 5", "redmi note 5 pro", "redmi 6 pro", "redmi note 6 pro");

    public static boolean d() {
        return a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
