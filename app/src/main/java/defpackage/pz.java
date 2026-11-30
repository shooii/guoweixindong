package defpackage;

import android.hardware.camera2.CameraDevice$CameraDeviceSetup;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pz implements i40 {
    public final CameraDevice$CameraDeviceSetup a;

    public pz(CameraManager cameraManager, String str) {
        this.a = cameraManager.getCameraDeviceSetup(str);
    }

    public static long b() {
        String property = System.getProperty("ro.build.date.utc");
        if (property == null) {
            return 0L;
        }
        try {
            return Long.parseLong(property) * 1000;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // defpackage.i40
    public i40$a a(SessionConfiguration sessionConfiguration) {
        return new i40$a(this.a.isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2, 2, b());
    }
}
