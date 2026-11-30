package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class as2$a implements yr2$b {
    public final Map a = new HashMap();
    public yr2$a b;

    @Override // defpackage.yr2$b
    public yr2 a(sr2 sr2Var, i54 i54Var) {
        yr2$a gsVar = this.b;
        if (gsVar == null) {
            gsVar = new gs();
        }
        return new as2(sr2Var, i54Var, new hk4(), Collections.unmodifiableMap(this.a), gsVar);
    }

    @Override // defpackage.yr2$b
    public yr2$b b(Class cls, yr2$c yr2_c) {
        Map map = this.a;
        if (yr2_c == null) {
            map.remove(cls);
            return this;
        }
        map.put(cls, yr2_c);
        return this;
    }
}
