package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e64 {
    public final boolean a;
    public final List b = Collections.synchronizedList(new ArrayList());

    public e64(boolean z) {
        this.a = z;
    }

    public static /* synthetic */ void a(e64 e64Var, e64$a e64_a, yl2 yl2Var) {
        e64Var.getClass();
        Objects.toString(e64_a);
        e64Var.toString();
        e64Var.b.remove(yl2Var);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    public final CameraCaptureSession$CaptureCallback c() {
        e64$a e64_a = new e64$a();
        yl2 yl2Var = e64_a.a;
        this.b.add(yl2Var);
        toString();
        yl2Var.a(new b64(this, e64_a, yl2Var), b70.a());
        return e64_a;
    }

    public CameraCaptureSession$CaptureCallback d(CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return f() ? t00.b(c(), cameraCaptureSession$CaptureCallback) : cameraCaptureSession$CaptureCallback;
    }

    public yl2 e() {
        return this.b.isEmpty() ? vw1.p(null) : vw1.s(vw1.x(vw1.w(new ArrayList(this.b)), new c64(), b70.a()));
    }

    public boolean f() {
        return this.a;
    }

    public void g() {
        LinkedList linkedList = new LinkedList(this.b);
        while (!linkedList.isEmpty()) {
            yl2 yl2Var = (yl2) linkedList.poll();
            Objects.requireNonNull(yl2Var);
            yl2Var.cancel(true);
        }
    }
}
