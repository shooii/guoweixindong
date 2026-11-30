package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class v60 implements Runnable {
    public final /* synthetic */ z60 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Executor c;
    public final /* synthetic */ int d;
    public final /* synthetic */ iy$a e;
    public final /* synthetic */ long f;

    public /* synthetic */ v60(z60 z60Var, Context context, Executor executor, int i, iy$a iy_a, long j) {
        this.a = z60Var;
        this.b = context;
        this.c = executor;
        this.d = i;
        this.e = iy_a;
        this.f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z60.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
