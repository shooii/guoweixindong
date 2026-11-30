package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class e62 implements Runnable {
    public final /* synthetic */ i62 a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ i62$e c;

    public /* synthetic */ e62(i62 i62Var, Executor executor, i62$e i62_e) {
        this.a = i62Var;
        this.b = executor;
        this.c = i62_e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i62.g0(this.a, this.b, this.c);
    }
}
