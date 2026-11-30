package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraCharacteristics$Key;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n30 implements r30$a {
    public final CameraCharacteristics a;

    public n30(CameraCharacteristics cameraCharacteristics) {
        this.a = cameraCharacteristics;
    }

    @Override // defpackage.r30$a
    public CameraCharacteristics a() {
        return this.a;
    }

    @Override // defpackage.r30$a
    public Object b(CameraCharacteristics$Key cameraCharacteristics$Key) {
        return this.a.get(cameraCharacteristics$Key);
    }
}
