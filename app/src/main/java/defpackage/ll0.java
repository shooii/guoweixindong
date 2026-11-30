package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ll0 implements mi5$b {
    public final r30 a;
    public iy$a c;
    public Rect b = null;
    public Rect d = null;

    public ll0(r30 r30Var) {
        this.a = r30Var;
    }

    public static Rect h(Rect rect, float f) {
        float fWidth = rect.width() / f;
        float fHeight = rect.height() / f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // defpackage.mi5$b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.c.c(null);
            this.c = null;
            this.d = null;
        }
    }

    @Override // defpackage.mi5$b
    public float b() {
        return 1.0f;
    }

    @Override // defpackage.mi5$b
    public void c(k20$a k20_a) {
        Rect rect = this.b;
        if (rect != null) {
            k20_a.g(CaptureRequest.SCALER_CROP_REGION, rect, bi0$c.REQUIRED);
        }
    }

    @Override // defpackage.mi5$b
    public void d(float f, iy$a iy_a) {
        this.b = h(i(), f);
        iy$a iy_a2 = this.c;
        if (iy_a2 != null) {
            iy_a2.f(new z30$a("There is a new zoomRatio being set"));
        }
        this.d = this.b;
        this.c = iy_a;
    }

    @Override // defpackage.mi5$b
    public void e() {
        this.d = null;
        this.b = null;
        iy$a iy_a = this.c;
        if (iy_a != null) {
            iy_a.f(new z30$a("Camera is not active."));
            this.c = null;
        }
    }

    @Override // defpackage.mi5$b
    public float f() {
        Float f = (Float) this.a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f == null) {
            return 1.0f;
        }
        return f.floatValue() < b() ? b() : f.floatValue();
    }

    @Override // defpackage.mi5$b
    public Rect g() {
        Rect rect = this.b;
        return rect != null ? rect : i();
    }

    public final Rect i() {
        return (Rect) hw3.g((Rect) this.a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
