package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class xy6 implements Executor {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ e70 b;
    public final /* synthetic */ f70 c;
    public final /* synthetic */ mw4 d;

    public /* synthetic */ xy6(Executor executor, e70 e70Var, f70 f70Var, mw4 mw4Var) {
        this.a = executor;
        this.b = e70Var;
        this.c = f70Var;
        this.d = mw4Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RuntimeException e) {
            if (this.b.a()) {
                this.c.a();
            } else {
                this.d.b(e);
            }
            throw e;
        }
    }
}
