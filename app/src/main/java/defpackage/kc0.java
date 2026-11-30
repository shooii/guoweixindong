package defpackage;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class kc0 {
    public static boolean a(xz3 xz3Var) {
        return xz3Var.a(LegacyCameraOutputConfigNullPointerQuirk.class) || xz3Var.a(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
    }
}
