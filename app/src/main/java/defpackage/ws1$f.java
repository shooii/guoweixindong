package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ws1$f extends dt1 {
    public final /* synthetic */ ws1 a;

    public ws1$f(ws1 ws1Var) {
        this.a = ws1Var;
    }

    @Override // defpackage.dt1
    public View d(int i) {
        View view = this.a.I;
        if (view != null) {
            return view.findViewById(i);
        }
        pz1.a("Fragment ", this.a, " does not have a view");
        return null;
    }

    @Override // defpackage.dt1
    public boolean e() {
        return this.a.I != null;
    }
}
