package com.tencent.liteav.videoproducer.capture.b;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$4 extends CameraCaptureSession$CaptureCallback {
    final /* synthetic */ a a;

    public a$4(a aVar) {
        this.a = aVar;
    }

    public static /* synthetic */ void a(a$4 a_4, TotalCaptureResult totalCaptureResult, CaptureRequest captureRequest) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        a.c(a_4.a, num != null ? num.intValue() : 0);
        if (a.e(a_4.a) && a.f(a_4.a)) {
            Face[] faceArr = (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES);
            ArrayList arrayList = new ArrayList();
            for (Face face : faceArr) {
                arrayList.add(face.getBounds());
            }
            com.tencent.liteav.videoproducer.capture.c cVarI = a.i(a_4.a);
            Rect rectG = a.g(a_4.a);
            a aVar = a_4.a;
            cVarI.a(arrayList, rectG, a.a(aVar, a.h(aVar)));
        }
        if (!a(captureRequest)) {
            a.j(a_4.a);
            return;
        }
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (num2 == null) {
            LiteavLog.e("Camera2Controller", "handleCaptureCompleted get afState fail");
            a_4.a(captureRequest, false);
        } else if (4 == num2.intValue() || 5 == num2.intValue()) {
            a_4.a(captureRequest, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        a.m(this.a).a(c.a(this, totalCaptureResult, captureRequest));
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        LiteavLog.e("Camera2Controller", "onCaptureFailed failure reason:" + captureFailure.getReason());
        a.m(this.a).a(d.a(this, captureRequest));
    }

    @Override // android.hardware.camera2.CameraCaptureSession$CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
    }

    private void a(CaptureRequest captureRequest, boolean z) {
        if (a.b(this.a)) {
            return;
        }
        a.j(this.a);
        try {
            a.k(this.a).set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            a.k(this.a).set(CaptureRequest.CONTROL_AE_MODE, 1);
            a.k(this.a).set(CaptureRequest.CONTROL_AF_MODE, 3);
            a.l(this.a);
            if (captureRequest.getTag() instanceof a) {
                a.a((a) captureRequest.getTag(), z);
            }
        } catch (Throwable th) {
            LiteavLog.e("Camera2Controller", "mAfCaptureCallback exception:".concat(String.valueOf(th)));
        }
    }

    public static /* synthetic */ void a(a$4 a_4, CaptureRequest captureRequest) {
        if (!a(captureRequest)) {
            a.j(a_4.a);
        } else {
            a_4.a(captureRequest, false);
        }
    }

    private static boolean a(CaptureRequest captureRequest) {
        return (captureRequest.getTag() instanceof a) && !((a) captureRequest.getTag()).a;
    }
}
