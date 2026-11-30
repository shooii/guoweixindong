package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$e extends if2 implements if2$d {
    public static final if2$e a = new if2$e();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        if (!xf2Var.D0()) {
            he2.a("TODO");
            return;
        }
        xf2Var.N0();
        vd2 vd2Var = new vd2();
        while (!xf2Var.b1()) {
            vd2Var.add(xf2Var.J1());
            xf2Var.P2();
        }
        oe2_a.g = vd2Var;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        if (!(obj instanceof Map)) {
            he2.a("TODO");
        } else {
            oe2_a.g = new vd2(((Map) obj).keySet());
            oe2_a.h = true;
        }
    }
}
