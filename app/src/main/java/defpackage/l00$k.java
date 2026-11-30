package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l00$k {
    public static l00$k a(String str, Class cls, mf4 mf4Var, j75 j75Var, Size size, nn4 nn4Var, List list) {
        return new zi(str, cls, mf4Var, j75Var, size, nn4Var, list);
    }

    public static l00$k b(c75 c75Var, boolean z) {
        return a(l00.i0(c75Var), c75Var.getClass(), z ? c75Var.z() : c75Var.x(), c75Var.l(), c75Var.h(), c75Var.g(), l00.e0(c75Var));
    }

    public abstract List c();

    public abstract mf4 d();

    public abstract nn4 e();

    public abstract Size f();

    public abstract j75 g();

    public abstract String h();

    public abstract Class i();
}
