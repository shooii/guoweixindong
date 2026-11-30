package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lz1$b implements Callable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ lz1 b;

    public lz1$b(lz1 lz1Var, Runnable runnable) {
        this.b = lz1Var;
        this.a = runnable;
    }

    public Void a() {
        this.a.run();
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return a();
    }
}
