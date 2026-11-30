package defpackage;

import android.graphics.Rect;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wp1 extends ax3 {
    @Override // defpackage.ax3
    public float c(xi4 xi4Var, xi4 xi4Var2) {
        if (xi4Var.a <= 0 || xi4Var.b <= 0) {
            return 0.0f;
        }
        xi4 xi4VarD = xi4Var.d(xi4Var2);
        float fPow = (xi4VarD.a * 1.0f) / xi4Var.a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((xi4Var2.a * 1.0f) / xi4VarD.a) * ((xi4Var2.b * 1.0f) / xi4VarD.b);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // defpackage.ax3
    public Rect d(xi4 xi4Var, xi4 xi4Var2) {
        xi4 xi4VarD = xi4Var.d(xi4Var2);
        xi4Var.toString();
        Objects.toString(xi4VarD);
        Objects.toString(xi4Var2);
        int i = (xi4VarD.a - xi4Var2.a) / 2;
        int i2 = (xi4VarD.b - xi4Var2.b) / 2;
        return new Rect(-i, -i2, xi4VarD.a - i, xi4VarD.b - i2);
    }
}
