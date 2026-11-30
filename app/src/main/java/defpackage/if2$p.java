package defpackage;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$p extends if2 implements if2$d {
    public static final if2$p a = new if2$p();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        c(oe2_a);
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (obj == null) {
            oe2_a.g = null;
            oe2_a.h = true;
        } else if (!(obj instanceof Map)) {
            he2.a("TODO");
        } else {
            oe2_a.g = new vd2((Collection<?>) ((Map) obj).values());
            oe2_a.h = true;
        }
    }
}
