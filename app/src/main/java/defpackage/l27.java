package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l27 implements Runnable {
    public final /* synthetic */ kw4 a;
    public final /* synthetic */ v37 b;

    public l27(v37 v37Var, kw4 kw4Var) {
        this.b = v37Var;
        this.a = kw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kw4 kw4VarThen = v37.b(this.b).then(this.a.i());
            v37 v37Var = this.b;
            if (kw4VarThen == null) {
                v37Var.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = ow4.b;
            kw4VarThen.g(executor, v37Var);
            kw4VarThen.e(executor, this.b);
            kw4VarThen.a(executor, this.b);
        } catch (CancellationException unused) {
            this.b.onCanceled();
        } catch (l94 e) {
            boolean z = e.getCause() instanceof Exception;
            v37 v37Var2 = this.b;
            if (z) {
                v37Var2.onFailure((Exception) e.getCause());
            } else {
                v37Var2.onFailure(e);
            }
        } catch (Exception e2) {
            this.b.onFailure(e2);
        }
    }
}
