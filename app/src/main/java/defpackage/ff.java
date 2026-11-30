package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ff {
    public static ff a(ps4 ps4Var, int i, Size size, l51 l51Var, List list, bi0 bi0Var, int i2, Range range, boolean z) {
        return new ui(ps4Var, i, size, l51Var, list, bi0Var, i2, range, z);
    }

    public abstract List b();

    public abstract l51 c();

    public abstract int d();

    public abstract bi0 e();

    public abstract int f();

    public abstract Size g();

    public abstract ps4 h();

    public abstract Range i();

    public abstract boolean j();

    public nn4 k(bi0 bi0Var) {
        return nn4.a(g()).g(f()).c(i()).b(c()).d(bi0Var).a();
    }
}
