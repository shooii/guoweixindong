package defpackage;

import android.hardware.camera2.CameraCaptureSession$StateCallback;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf4$a implements nf4$b {
    public final SessionConfiguration a;
    public final List b;

    public nf4$a(Object obj) {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
        this.a = sessionConfiguration;
        this.b = Collections.unmodifiableList(nf4.d(sessionConfiguration.getOutputConfigurations()));
    }

    @Override // defpackage.nf4$b
    public void a(l92 l92Var) {
        this.a.setInputConfiguration((InputConfiguration) l92Var.a());
    }

    @Override // defpackage.nf4$b
    public Object b() {
        return this.a;
    }

    @Override // defpackage.nf4$b
    public void c(CaptureRequest captureRequest) {
        this.a.setSessionParameters(captureRequest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof nf4$a) {
            return Objects.equals(this.a, ((nf4$a) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public nf4$a(int i, List list, Executor executor, CameraCaptureSession$StateCallback cameraCaptureSession$StateCallback) {
        this(new SessionConfiguration(i, nf4.c(list), executor, cameraCaptureSession$StateCallback));
    }
}
