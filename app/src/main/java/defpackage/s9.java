package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Key;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s9 implements mi5$b {
    public final r30 a;
    public final Range b;
    public iy$a d;
    public boolean f;
    public float c = 1.0f;
    public float e = 1.0f;

    public s9(r30 r30Var) {
        this.f = false;
        this.a = r30Var;
        this.b = (Range) r30Var.a(r9.a());
        this.f = r30Var.i();
    }

    @Override // defpackage.mi5$b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f = request == null ? null : (Float) request.get(q9.a());
            if (f == null) {
                return;
            }
            if (this.e == f.floatValue()) {
                this.d.c(null);
                this.d = null;
            }
        }
    }

    @Override // defpackage.mi5$b
    public float b() {
        return ((Float) this.b.getLower()).floatValue();
    }

    @Override // defpackage.mi5$b
    public void c(k20$a k20_a) {
        CaptureRequest$Key captureRequest$KeyA = q9.a();
        Float fValueOf = Float.valueOf(this.c);
        bi0$c bi0_c = bi0$c.REQUIRED;
        k20_a.g(captureRequest$KeyA, fValueOf, bi0_c);
        if (this.f) {
            i80.a(k20_a, bi0_c);
        }
    }

    @Override // defpackage.mi5$b
    public void d(float f, iy$a iy_a) {
        this.c = f;
        iy$a iy_a2 = this.d;
        if (iy_a2 != null) {
            iy_a2.f(new z30$a("There is a new zoomRatio being set"));
        }
        this.e = this.c;
        this.d = iy_a;
    }

    @Override // defpackage.mi5$b
    public void e() {
        this.c = 1.0f;
        iy$a iy_a = this.d;
        if (iy_a != null) {
            iy_a.f(new z30$a("Camera is not active."));
            this.d = null;
        }
    }

    @Override // defpackage.mi5$b
    public float f() {
        return ((Float) this.b.getUpper()).floatValue();
    }

    @Override // defpackage.mi5$b
    public Rect g() {
        return (Rect) hw3.g((Rect) this.a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
