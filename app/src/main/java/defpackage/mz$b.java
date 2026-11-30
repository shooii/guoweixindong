package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mz$b extends CameraCaptureSession$CaptureCallback {
    public final Set a = new HashSet();
    public final Executor b;

    public mz$b(Executor executor) {
        this.b = executor;
    }

    public static /* synthetic */ void a(mz$b mz_b, TotalCaptureResult totalCaptureResult) {
        mz_b.getClass();
        HashSet hashSet = new HashSet();
        for (mz$c mz_c : mz_b.a) {
            if (mz_c.a(totalCaptureResult)) {
                hashSet.add(mz_c);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        mz_b.a.removeAll(hashSet);
    }

    public void b(mz$c mz_c) {
        this.a.add(mz_c);
    }

    public void c(mz$c mz_c) {
        this.a.remove(mz_c);
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        this.b.execute(new nz(this, totalCaptureResult));
    }
}
