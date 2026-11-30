package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bd4$a {
    public hc0 a;
    public Map b = new HashMap();

    public bd4$a a(lx3 lx3Var, bd4$b bd4_b) {
        this.b.put(lx3Var, bd4_b);
        return this;
    }

    public bd4 b() {
        if (this.a == null) {
            lj5.a("missing required property: clock");
            return null;
        }
        if (this.b.keySet().size() < lx3.values().length) {
            uk5.a("Not all priorities have been configured");
            return null;
        }
        Map map = this.b;
        this.b = new HashMap();
        return bd4.d(this.a, map);
    }

    public bd4$a c(hc0 hc0Var) {
        this.a = hc0Var;
        return this;
    }
}
