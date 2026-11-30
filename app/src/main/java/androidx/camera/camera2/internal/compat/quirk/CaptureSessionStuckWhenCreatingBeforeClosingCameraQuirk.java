package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import cn.jpush.android.service.WakedResultReceiver;
import defpackage.r30;
import defpackage.tz3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk implements tz3 {
    public static boolean d(r30 r30Var) {
        return e(r30Var);
    }

    public static boolean e(r30 r30Var) {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && r30Var.b().equals(WakedResultReceiver.CONTEXT_KEY);
    }
}
