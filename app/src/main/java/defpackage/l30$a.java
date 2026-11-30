package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l30$a extends CameraCaptureSession$StateCallback {
    public final List a = new ArrayList();

    public l30$a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback = (CameraCaptureSession$StateCallback) it.next();
            if (!(cameraCaptureSession$StateCallback instanceof l30$b)) {
                this.a.add(cameraCaptureSession$StateCallback);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession$StateCallback) it.next()).onActive(cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ua.a((CameraCaptureSession$StateCallback) it.next(), cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession$StateCallback) it.next()).onClosed(cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession$StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession$StateCallback) it.next()).onConfigured(cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession$StateCallback) it.next()).onReady(cameraCaptureSession);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            sa.a((CameraCaptureSession$StateCallback) it.next(), cameraCaptureSession, surface);
        }
    }
}
