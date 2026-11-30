package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xg2 {
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    public m81 a(fi2 fi2Var, boolean z) {
        return (m81) b(z).get(fi2Var);
    }

    public final Map b(boolean z) {
        return z ? this.b : this.a;
    }

    public void c(fi2 fi2Var, m81 m81Var) {
        b(m81Var.p()).put(fi2Var, m81Var);
    }

    public void d(fi2 fi2Var, m81 m81Var) {
        Map mapB = b(m81Var.p());
        if (m81Var.equals(mapB.get(fi2Var))) {
            mapB.remove(fi2Var);
        }
    }
}
