package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mn6 extends qj2 {
    public final yz2 b;

    public mn6(yz2 yz2Var) {
        this.b = yz2Var;
    }

    @Override // defpackage.qj2
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        en enVar = (en) obj;
        Context contextB = this.b.b();
        se7 se7VarB = kf7.b(v06.d());
        return new nw6(this.b, enVar, (o27.b(contextB) || ly1.f().a(contextB) >= 204500000) ? new o27(contextB, enVar, se7VarB) : new i57(contextB, enVar, se7VarB), se7VarB);
    }
}
