package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class qc1 implements Executor {
    public final /* synthetic */ mz1 a;

    public /* synthetic */ qc1(mz1 mz1Var) {
        this.a = mz1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.j(runnable);
    }
}
