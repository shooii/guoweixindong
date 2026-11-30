package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p80$b extends CameraCaptureSession$CaptureCallback {
    public final /* synthetic */ p80 a;

    public p80$b(p80 p80Var) {
        this.a = p80Var;
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        synchronized (this.a.a) {
            try {
                mf4 mf4Var = this.a.f;
                if (mf4Var == null) {
                    return;
                }
                o70 o70VarK = mf4Var.k();
                wn2.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                p80 p80Var = this.a;
                p80Var.a(Collections.singletonList(p80.n(p80Var).a(o70VarK)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
