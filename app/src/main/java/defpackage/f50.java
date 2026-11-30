package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f50 extends e50 {
    public f50(Context context) {
        super(context);
    }

    @Override // defpackage.d50$a
    public CameraCharacteristics c(String str) throws s20 {
        try {
            return this.a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw s20.toCameraAccessExceptionCompat(e);
        }
    }

    @Override // defpackage.d50$a
    public void e(String str, Executor executor, CameraDevice$StateCallback cameraDevice$StateCallback) throws s20 {
        try {
            this.a.openCamera(str, executor, cameraDevice$StateCallback);
        } catch (CameraAccessException e) {
            throw s20.toCameraAccessExceptionCompat(e);
        }
    }
}
