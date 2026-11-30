package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e15 {
    public final boolean a;

    public e15() {
        this.a = c11.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public o70 a(o70 o70Var) {
        o70$a o70_a = new o70$a();
        o70_a.t(o70Var.k());
        Iterator it = o70Var.i().iterator();
        while (it.hasNext()) {
            o70_a.f((zw0) it.next());
        }
        o70_a.e(o70Var.g());
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.FLASH_MODE, 0);
        o70_a.e(k20_a.c());
        return o70_a.h();
    }

    public boolean b(List list, boolean z) {
        if (!this.a || !z) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
