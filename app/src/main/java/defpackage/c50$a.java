package defpackage;

import android.hardware.Camera;
import android.hardware.Camera$PreviewCallback;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c50$a implements Camera$PreviewCallback {
    public xw3 a;
    public xi4 b;
    public final /* synthetic */ c50 c;

    public c50$a(c50 c50Var) {
        this.c = c50Var;
    }

    public void a(xw3 xw3Var) {
        this.a = xw3Var;
    }

    public void b(xi4 xi4Var) {
        this.b = xi4Var;
    }

    @Override // android.hardware.Camera$PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        xi4 xi4Var = this.b;
        xw3 xw3Var = this.a;
        if (xi4Var == null || xw3Var == null) {
            c50.b();
            if (xw3Var != null) {
                xw3Var.b(new Exception("No resolution available"));
                return;
            }
            return;
        }
        try {
            if (bArr == null) {
                throw new NullPointerException("No preview data received");
            }
            ck4 ck4Var = new ck4(bArr, xi4Var.a, xi4Var.b, camera.getParameters().getPreviewFormat(), this.c.f());
            if (c50.a(this.c).facing == 1) {
                ck4Var.e(true);
            }
            xw3Var.a(ck4Var);
        } catch (RuntimeException e) {
            Log.e(c50.b(), "Camera preview failed", e);
            xw3Var.b(e);
        }
    }
}
