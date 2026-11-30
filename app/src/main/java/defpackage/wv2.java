package defpackage;

import android.util.Pair;
import androidx.media3.exoplayer.n$a;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class wv2 implements Runnable {
    public final /* synthetic */ n$a a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ om2 c;
    public final /* synthetic */ gu2 d;
    public final /* synthetic */ IOException e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ wv2(n$a n_a, Pair pair, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        this.a = n_a;
        this.b = pair;
        this.c = om2Var;
        this.d = gu2Var;
        this.e = iOException;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n$a.s(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
