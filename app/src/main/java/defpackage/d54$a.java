package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d54$a implements d54 {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ wj0 b;

    public d54$a(Executor executor, wj0 wj0Var) {
        this.a = executor;
        this.b = wj0Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }

    @Override // defpackage.d54
    public void release() {
        this.b.accept(this.a);
    }
}
