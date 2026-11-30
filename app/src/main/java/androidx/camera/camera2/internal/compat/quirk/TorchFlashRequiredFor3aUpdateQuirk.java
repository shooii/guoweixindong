package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import defpackage.mz;
import defpackage.r30;
import defpackage.tz3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements tz3 {
    public static final List b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");
    public final r30 a;

    public TorchFlashRequiredFor3aUpdateQuirk(r30 r30Var) {
        this.a = r30Var;
    }

    public static boolean d(r30 r30Var) {
        return e() && h(r30Var);
    }

    private static boolean e() {
        Iterator it = b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(r30 r30Var) {
        return mz.T(r30Var, 5) == 5;
    }

    public static boolean h(r30 r30Var) {
        return ((Integer) r30Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    public static boolean i(r30 r30Var) {
        return d(r30Var);
    }

    public boolean g() {
        return !f(this.a);
    }
}
