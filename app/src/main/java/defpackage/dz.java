package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class dz implements Runnable {
    public final /* synthetic */ mz a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ u20 c;

    public /* synthetic */ dz(mz mzVar, Executor executor, u20 u20Var) {
        this.a = mzVar;
        this.b = executor;
        this.c = u20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mz.y(this.a, this.b, this.c);
    }
}
