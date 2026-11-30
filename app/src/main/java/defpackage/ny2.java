package defpackage;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ny2 {
    public final xz3 a;

    public ny2(xz3 xz3Var) {
        this.a = xz3Var;
    }

    public PointF a(ly2 ly2Var, int i) {
        return (i == 1 && this.a.a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - ly2Var.c(), ly2Var.d()) : new PointF(ly2Var.c(), ly2Var.d());
    }
}
