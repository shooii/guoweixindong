package defpackage;

import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$c extends if2 implements if2$d {
    public static final if2$c a = new if2$c();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        if (!xf2Var.D0()) {
            he2.a("TODO");
            return;
        }
        xf2Var.N0();
        vd2 vd2Var = new vd2();
        while (!xf2Var.b1()) {
            vd2Var.add(ie2.of("key", (Object) xf2Var.J1(), "value", xf2Var.w1()));
        }
        oe2_a.g = vd2Var;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj instanceof Map)) {
            he2.a("TODO");
            return;
        }
        Map map = (Map) obj;
        vd2 vd2Var = new vd2(map.size());
        for (Map$Entry map$Entry : map.entrySet()) {
            vd2Var.add(ie2.of("key", map$Entry.getKey(), "value", map$Entry.getValue()));
        }
        oe2_a.g = vd2Var;
        oe2_a.h = true;
    }
}
