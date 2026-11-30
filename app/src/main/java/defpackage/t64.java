package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t64 {
    public static final t64$a b = new t64$a(null);
    public final Set a;

    public t64(Set set) {
        set.getClass();
        this.a = set;
    }

    public static final t64 b(lf4 lf4Var, w40 w40Var) {
        return b.a(lf4Var, w40Var);
    }

    public final Set a() {
        return this.a;
    }

    public String toString() {
        return "ResolvedFeatureGroup(features=" + this.a + ')';
    }
}
