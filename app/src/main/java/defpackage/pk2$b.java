package defpackage;

import androidx.lifecycle.g$a;
import androidx.lifecycle.m;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pk2$b implements tk2 {
    public final pk2 a;
    public final uk2 b;

    public pk2$b(uk2 uk2Var, pk2 pk2Var) {
        this.b = uk2Var;
        this.a = pk2Var;
    }

    public uk2 a() {
        return this.b;
    }

    @m(g$a.ON_DESTROY)
    public void onDestroy(uk2 uk2Var) {
        this.a.o(uk2Var);
    }

    @m(g$a.ON_START)
    public void onStart(uk2 uk2Var) {
        this.a.j(uk2Var);
    }

    @m(g$a.ON_STOP)
    public void onStop(uk2 uk2Var) {
        this.a.k(uk2Var);
    }
}
