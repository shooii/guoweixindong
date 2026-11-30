package defpackage;

import androidx.lifecycle.g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xk2$a implements sk2 {
    public final /* synthetic */ g a;
    public final /* synthetic */ xk2 b;

    public xk2$a(xk2 xk2Var, g gVar) {
        this.b = xk2Var;
        this.a = gVar;
    }

    @Override // defpackage.sk2
    public void onDestroy() {
        this.b.a.remove(this.a);
    }

    @Override // defpackage.sk2
    public void onStart() {
    }

    @Override // defpackage.sk2
    public void onStop() {
    }
}
