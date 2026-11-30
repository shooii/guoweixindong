package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Builder;
import android.hardware.camera2.CaptureRequest$Key;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c20 {
    public static void a(o70 o70Var, CaptureRequest$Builder captureRequest$Builder) {
        Range rangeE = o70Var.e();
        if (!rangeE.equals(nn4.a)) {
            captureRequest$Builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeE);
        }
        wn2.a("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + rangeE);
    }

    public static void b(CaptureRequest$Builder captureRequest$Builder, bi0 bi0Var) {
        g80 g80VarD = g80$a.e(bi0Var).d();
        for (bi0$a bi0_a : g80VarD.c()) {
            CaptureRequest$Key captureRequest$Key = (CaptureRequest$Key) bi0_a.d();
            try {
                captureRequest$Builder.set(captureRequest$Key, g80VarD.d(bi0_a));
            } catch (IllegalArgumentException unused) {
                wn2.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + captureRequest$Key);
            }
        }
    }

    public static void c(CaptureRequest$Builder captureRequest$Builder, int i, zw4 zw4Var) {
        for (Map$Entry map$Entry : zw4Var.a(i).entrySet()) {
            captureRequest$Builder.set((CaptureRequest$Key) map$Entry.getKey(), map$Entry.getValue());
        }
    }

    public static void d(o70 o70Var, CaptureRequest$Builder captureRequest$Builder) {
        Integer numH = h(o70Var);
        if (numH != null) {
            captureRequest$Builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, numH);
        }
        wn2.a("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + numH);
    }

    public static CaptureRequest e(o70 o70Var, CameraDevice cameraDevice, Map map, boolean z, zw4 zw4Var) throws CameraAccessException {
        CaptureRequest$Builder captureRequest$BuilderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listG = g(o70Var.i(), map);
        if (listG.isEmpty()) {
            return null;
        }
        f30 f30VarD = o70Var.d();
        if (o70Var.k() == 5 && f30VarD != null && (f30VarD.f() instanceof TotalCaptureResult)) {
            wn2.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            captureRequest$BuilderCreateCaptureRequest = c20$a.a(cameraDevice, (TotalCaptureResult) f30VarD.f());
        } else {
            wn2.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (o70Var.k() == 5) {
                captureRequest$BuilderCreateCaptureRequest = cameraDevice.createCaptureRequest(z ? 1 : 2);
            } else {
                captureRequest$BuilderCreateCaptureRequest = cameraDevice.createCaptureRequest(o70Var.k());
            }
        }
        c(captureRequest$BuilderCreateCaptureRequest, o70Var.k(), zw4Var);
        a(o70Var, captureRequest$BuilderCreateCaptureRequest);
        d(o70Var, captureRequest$BuilderCreateCaptureRequest);
        bi0 bi0VarG = o70Var.g();
        bi0$a bi0_a = o70.i;
        if (bi0VarG.e(bi0_a)) {
            captureRequest$BuilderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) o70Var.g().d(bi0_a));
        }
        bi0 bi0VarG2 = o70Var.g();
        bi0$a bi0_a2 = o70.j;
        if (bi0VarG2.e(bi0_a2)) {
            captureRequest$BuilderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) o70Var.g().d(bi0_a2)).byteValue()));
        }
        b(captureRequest$BuilderCreateCaptureRequest, o70Var.g());
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            captureRequest$BuilderCreateCaptureRequest.addTarget((Surface) it.next());
        }
        captureRequest$BuilderCreateCaptureRequest.setTag(o70Var.j());
        return captureRequest$BuilderCreateCaptureRequest.build();
    }

    public static CaptureRequest f(o70 o70Var, CameraDevice cameraDevice, zw4 zw4Var) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        wn2.a("Camera2CaptureRequestBuilder", "template type = " + o70Var.k());
        CaptureRequest$Builder captureRequest$BuilderCreateCaptureRequest = cameraDevice.createCaptureRequest(o70Var.k());
        c(captureRequest$BuilderCreateCaptureRequest, o70Var.k(), zw4Var);
        a(o70Var, captureRequest$BuilderCreateCaptureRequest);
        b(captureRequest$BuilderCreateCaptureRequest, o70Var.g());
        return captureRequest$BuilderCreateCaptureRequest.build();
    }

    public static List g(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((zw0) it.next());
            if (surface == null) {
                xm5.a("DeferrableSurface not in configuredSurfaceMap");
                return null;
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    public static Integer h(o70 o70Var) {
        if (o70Var.h() == 1 || o70Var.l() == 1) {
            return 0;
        }
        if (o70Var.h() == 2) {
            return 2;
        }
        return o70Var.l() == 2 ? 1 : null;
    }
}
