package defpackage;

import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.view.Surface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wu4$a extends lu4$c {
    public final CameraCaptureSession$StateCallback a;

    public wu4$a(List list) {
        this(l30.a(list));
    }

    @Override // defpackage.lu4$c
    public void q(lu4 lu4Var) {
        this.a.onActive(lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void r(lu4 lu4Var) {
        ua.a(this.a, lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void s(lu4 lu4Var) {
        this.a.onClosed(lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void t(lu4 lu4Var) {
        this.a.onConfigureFailed(lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void u(lu4 lu4Var) {
        this.a.onConfigured(lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void v(lu4 lu4Var) {
        this.a.onReady(lu4Var.k().d());
    }

    @Override // defpackage.lu4$c
    public void x(lu4 lu4Var, Surface surface) {
        sa.a(this.a, lu4Var.k().d(), surface);
    }

    public wu4$a(CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback) {
        this.a = cameraCaptureSession$StateCallback;
    }

    @Override // defpackage.lu4$c
    public void w(lu4 lu4Var) {
    }
}
