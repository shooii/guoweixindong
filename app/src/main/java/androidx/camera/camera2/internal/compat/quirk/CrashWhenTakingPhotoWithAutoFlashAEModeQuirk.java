package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CrashWhenTakingPhotoWithAutoFlashAEModeQuirk implements tz3 {
    public static final List a = Arrays.asList("SM-A3000", "SM-A3009", "SM-A300F", "SM-A300FU", "SM-A300G", "SM-A300H", "SM-A300M", "SM-A300X", "SM-A300XU", "SM-A300XZ", "SM-A300Y", "SM-A300YZ", "SM-J510FN", "5059X");

    public static boolean d() {
        return a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
