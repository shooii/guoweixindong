package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qy2$b implements j75 {
    public final bi0 O;

    public qy2$b() {
        g33 g33VarH0 = g33.h0();
        g33VarH0.I(j75.B, new p20());
        g33VarH0.I(w62.j, 34);
        e0(g33VarH0);
        this.O = g33VarH0;
    }

    @Override // defpackage.j75
    public k75$b S() {
        return k75$b.METERING_REPEATING;
    }

    public final void e0(g33 g33Var) {
        g33Var.I(gw4.y, qy2.class);
        g33Var.I(gw4.x, qy2.class.getCanonicalName() + "-" + UUID.randomUUID());
    }

    @Override // defpackage.p34
    public bi0 m() {
        return this.O;
    }
}
