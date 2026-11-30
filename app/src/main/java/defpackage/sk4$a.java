package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sk4$a {
    public /* synthetic */ sk4$a(ts0 ts0Var) {
        this();
    }

    public final sk4 a(ViewGroup viewGroup, qt1 qt1Var) {
        viewGroup.getClass();
        qt1Var.getClass();
        uk4 uk4VarY0 = qt1Var.y0();
        uk4VarY0.getClass();
        return b(viewGroup, uk4VarY0);
    }

    public final sk4 b(ViewGroup viewGroup, uk4 uk4Var) {
        viewGroup.getClass();
        uk4Var.getClass();
        Object tag = viewGroup.getTag(m14.b);
        if (tag instanceof sk4) {
            return (sk4) tag;
        }
        sk4 sk4VarA = uk4Var.a(viewGroup);
        sk4VarA.getClass();
        viewGroup.setTag(m14.b, sk4VarA);
        return sk4VarA;
    }

    public sk4$a() {
    }
}
