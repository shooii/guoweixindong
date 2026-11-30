package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l40$a extends CameraDevice$StateCallback {
    public final List a = new ArrayList();

    public l40$a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraDevice$StateCallback cameraDevice$StateCallback = (CameraDevice$StateCallback) it.next();
            if (!(cameraDevice$StateCallback instanceof l40$b)) {
                this.a.add(cameraDevice$StateCallback);
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onClosed(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraDevice$StateCallback) it.next()).onClosed(cameraDevice);
        }
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onDisconnected(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraDevice$StateCallback) it.next()).onDisconnected(cameraDevice);
        }
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onError(CameraDevice cameraDevice, int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraDevice$StateCallback) it.next()).onError(cameraDevice, i);
        }
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public void onOpened(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CameraDevice$StateCallback) it.next()).onOpened(cameraDevice);
        }
    }
}
