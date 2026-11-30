package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qf2 extends pf2 {
    public final nf2 i;
    public final int j;

    public qf2(String str, nf2 nf2Var, oe2$b... oe2_bArr) {
        super(nf2Var, str, oe2_bArr);
        this.i = nf2Var;
        this.j = nf2Var.a;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (this.j < list.size()) {
                return list.get(this.j);
            }
            return null;
        }
        oe2$a oe2_a = new oe2$a(this, null, this.i, null, 0L);
        oe2_a.f = obj;
        this.i.c(oe2_a);
        return oe2_a.g;
    }

    @Override // defpackage.pf2, defpackage.oe2
    public Object d(xf2 xf2Var) {
        if (xf2Var.Z0()) {
            return null;
        }
        int iQ2 = xf2Var.Q2();
        if (xf2Var.A0() && this.j >= iQ2) {
            return null;
        }
        if (!xf2Var.A0() && xf2Var.O0()) {
            return null;
        }
        for (int i = 0; i < this.j && i < iQ2; i++) {
            xf2Var.P2();
            if (!xf2Var.A0() && xf2Var.O0()) {
                return null;
            }
        }
        return xf2Var.w1();
    }
}
