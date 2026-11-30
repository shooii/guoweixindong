package defpackage;

import android.media.MediaCodec;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zt4 {
    public final boolean a;

    public zt4() {
        this.a = a11.b(SurfaceOrderQuirk.class) != null;
    }

    public static /* synthetic */ int a(zt4 zt4Var, mf4$f mf4_f, mf4$f mf4_f2) {
        zt4Var.getClass();
        return zt4Var.b(mf4_f.f()) - zt4Var.b(mf4_f2.f());
    }

    public final int b(zw0 zw0Var) {
        if (zw0Var.g() == MediaCodec.class) {
            return 2;
        }
        return (zw0Var.g() == ww3.class || zw0Var.g() == jn4.class) ? 0 : 1;
    }

    public void c(List list) {
        if (this.a) {
            Collections.sort(list, new yt4(this));
        }
    }
}
