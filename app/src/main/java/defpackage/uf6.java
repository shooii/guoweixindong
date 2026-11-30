package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uf6 {
    public static final uf6 c = new uf6();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final lh6 a = new ae6();

    public static uf6 a() {
        return c;
    }

    public final ih6 b(Class cls) {
        jc6.c(cls, "messageType");
        ih6 ih6Var = (ih6) this.b.get(cls);
        if (ih6Var != null) {
            return ih6Var;
        }
        ih6 ih6VarA = this.a.a(cls);
        jc6.c(cls, "messageType");
        ih6 ih6Var2 = (ih6) this.b.putIfAbsent(cls, ih6VarA);
        return ih6Var2 == null ? ih6VarA : ih6Var2;
    }
}
