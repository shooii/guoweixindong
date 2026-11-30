package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$1 extends CameraDevice$StateCallback {
    final /* synthetic */ a a;

    public a$1(a aVar) {
        this.a = aVar;
    }

    private static String a(CameraDevice cameraDevice) {
        if (cameraDevice == null) {
            return "null";
        }
        return "CameraDevice[id:" + cameraDevice.getId() + "]";
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        LiteavLog.i("Camera2Controller", "CameraDevice onClosed!" + a(cameraDevice));
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        LiteavLog.e("Camera2Controller", "CameraDevice onDisconnected!" + a(cameraDevice));
        a(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        LiteavLog.e("Camera2Controller", "CameraDevice onError!" + a(cameraDevice) + ", error:" + i);
        int i2 = 3;
        if (i == 3) {
            i2 = 2;
        } else if (i == 1) {
            i2 = 1;
        } else if (i != 5) {
            i2 = 4;
            if (i != 4) {
                i2 = 0;
            }
        }
        a(cameraDevice, i2);
    }

    @Override // android.hardware.camera2.CameraDevice$StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        LiteavLog.i("Camera2Controller", "CameraDevice onOpen!" + a(cameraDevice));
        a.a(this.a, true, cameraDevice);
    }

    private void a(CameraDevice cameraDevice, int i) {
        boolean z = a.a(this.a).get();
        a aVar = this.a;
        if (z) {
            a.b(aVar, i);
        } else {
            a.a(aVar, false, cameraDevice);
        }
    }
}
