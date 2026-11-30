package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yp1 extends ax3 {
    public static float e(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // defpackage.ax3
    public float c(xi4 xi4Var, xi4 xi4Var2) {
        int i = xi4Var.a;
        if (i <= 0 || xi4Var.b <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i * 1.0f) / xi4Var2.a)) / e((xi4Var.b * 1.0f) / xi4Var2.b);
        float fE2 = e(((xi4Var.a * 1.0f) / xi4Var.b) / ((xi4Var2.a * 1.0f) / xi4Var2.b));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // defpackage.ax3
    public Rect d(xi4 xi4Var, xi4 xi4Var2) {
        return new Rect(0, 0, xi4Var2.a, xi4Var2.b);
    }
}
