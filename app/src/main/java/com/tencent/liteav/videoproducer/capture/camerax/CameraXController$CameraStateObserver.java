package com.tencent.liteav.videoproducer.capture.camerax;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoproducer.capture.CameraControllerInterface$c;
import com.tencent.liteav.videoproducer.capture.CameraEventCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CameraXController$CameraStateObserver implements aj3 {
    final /* synthetic */ CameraXController this$0;

    private CameraXController$CameraStateObserver(CameraXController cameraXController) {
        this.this$0 = cameraXController;
    }

    public static /* synthetic */ void lambda$onChanged$0(CameraXController$CameraStateObserver cameraXController$CameraStateObserver, int i) {
        if (CameraXController.b(cameraXController$CameraStateObserver.this$0) != CameraControllerInterface$c.PREVIEWING) {
            LiteavLog.w("CameraXController", "camera occur error, but camera is not previewing.");
            return;
        }
        CameraEventCallback cameraEventCallbackC = CameraXController.c(cameraXController$CameraStateObserver.this$0);
        if (cameraEventCallbackC == null) {
            LiteavLog.w("CameraXController", "notify camera error ignored, callback is null, error:".concat(String.valueOf(i)));
        } else {
            cameraEventCallbackC.onCameraError(cameraXController$CameraStateObserver.this$0, i);
        }
    }

    public void onChanged(d60 d60Var) {
        if (d60Var == null) {
            return;
        }
        d60$b d60_bC = d60Var.c();
        if (d60_bC == null) {
            LiteavLog.i("CameraXController", "camera state changed, type:" + d60Var.d());
        } else {
            LiteavLog.e("CameraXController", "camera state changed, type:%s, errorCode:%d, errorType:%s, cause:%s", d60Var.d(), Integer.valueOf(d60_bC.d()), d60_bC.e(), d60_bC.c());
            CameraXController.a(this.this$0).a(g.a(this, CameraXController.a(d60_bC.d())));
        }
    }

    public /* synthetic */ CameraXController$CameraStateObserver(CameraXController cameraXController, CameraXController$1 cameraXController$1) {
        this(cameraXController);
    }

    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((d60) obj);
    }
}
