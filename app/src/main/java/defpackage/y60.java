package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class y60 implements Runnable {
    public final /* synthetic */ z60 a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ iy$a f;

    public /* synthetic */ y60(z60 z60Var, Executor executor, long j, int i, Context context, iy$a iy_a) {
        this.a = z60Var;
        this.b = executor;
        this.c = j;
        this.d = i;
        this.e = context;
        this.f = iy_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z60.e(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
