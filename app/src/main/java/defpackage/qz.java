package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qz implements k40 {
    public final CameraManager a;

    public qz(Context context) {
        this.a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // defpackage.k40
    public i40 a(String str) {
        return new pz(this.a, str);
    }
}
