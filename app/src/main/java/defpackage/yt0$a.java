package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yt0$a {
    public final sd1 a;
    public pn0$a d;
    public eq4$a f;
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public boolean e = true;

    public yt0$a(sd1 sd1Var, eq4$a eq4_a) {
        this.a = sd1Var;
        this.f = eq4_a;
    }

    public void a(pn0$a pn0_a) {
        if (pn0_a != this.d) {
            this.d = pn0_a;
            this.b.clear();
            this.c.clear();
        }
    }
}
