package defpackage;

import android.util.Pair;
import androidx.media3.exoplayer.n$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nv2 implements Runnable {
    public final /* synthetic */ n$a a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ ii2 c;

    public /* synthetic */ nv2(n$a n_a, Pair pair, ii2 ii2Var) {
        this.a = n_a;
        this.b = pair;
        this.c = ii2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n$a.F(this.a, this.b, this.c);
    }
}
