package defpackage;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xt4 {
    public static xt4 a(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4, Map map5, Map map6) {
        return new qk(size, map, size2, map2, size3, map3, map4, map5, map6);
    }

    public abstract Size b();

    public Size c(int i) {
        return (Size) h().get(Integer.valueOf(i));
    }

    public abstract Map d();

    public Size e(int i) {
        return (Size) h().get(Integer.valueOf(i));
    }

    public abstract Map f();

    public Size g(int i) {
        return (Size) h().get(Integer.valueOf(i));
    }

    public abstract Map h();

    public abstract Size i();

    public abstract Size j();

    public Size k(int i) {
        return (Size) l().get(Integer.valueOf(i));
    }

    public abstract Map l();

    public Size m(int i) {
        return (Size) n().get(Integer.valueOf(i));
    }

    public abstract Map n();

    public Size o(int i) {
        return (Size) p().get(Integer.valueOf(i));
    }

    public abstract Map p();
}
