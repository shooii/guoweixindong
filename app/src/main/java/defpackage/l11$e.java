package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l11$e extends dt1 {
    public final /* synthetic */ dt1 a;
    public final /* synthetic */ l11 b;

    public l11$e(l11 l11Var, dt1 dt1Var) {
        this.b = l11Var;
        this.a = dt1Var;
    }

    @Override // defpackage.dt1
    public View d(int i) {
        return this.a.e() ? this.a.d(i) : this.b.U1(i);
    }

    @Override // defpackage.dt1
    public boolean e() {
        return this.a.e() || this.b.V1();
    }
}
