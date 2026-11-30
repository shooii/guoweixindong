package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mg6 extends tv5 {
    public final /* synthetic */ xn g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg6(xn xnVar, int i, Bundle bundle) {
        super(xnVar, i, null);
        this.g = xnVar;
    }

    @Override // defpackage.tv5
    public final void f(hi0 hi0Var) {
        if (this.g.p() && xn.c0(this.g)) {
            xn.Y(this.g, 16);
        } else {
            this.g.p.a(hi0Var);
            this.g.H(hi0Var);
        }
    }

    @Override // defpackage.tv5
    public final boolean g() {
        this.g.p.a(hi0.e);
        return true;
    }
}
