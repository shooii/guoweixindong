package defpackage;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface w40 extends v40 {
    Set d();

    Set e();

    String g();

    Rect h();

    void j(Executor executor, u20 u20Var);

    List k(int i);

    Object l();

    default boolean n(t64 t64Var, lf4 lf4Var) {
        for (wy1 wy1Var : t64Var.a()) {
            if (!wy1Var.c(this, lf4Var)) {
                wn2.a("CameraInfoInternal", wy1Var + " is not supported.");
                return false;
            }
        }
        try {
            d75.c(this, lf4Var, false, t64Var);
            return true;
        } catch (IllegalArgumentException | q60$a e) {
            wn2.b("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e);
            return false;
        }
    }

    xz3 o();

    List p(int i);

    Set q();

    void r(u20 u20Var);

    default void x(r60 r60Var) {
        d75.b(r60Var);
    }

    default w40 b() {
        return this;
    }
}
