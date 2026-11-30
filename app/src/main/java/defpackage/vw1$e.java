package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vw1$e implements Runnable {
    public final Future a;
    public final kw1 b;

    public vw1$e(Future future, kw1 kw1Var) {
        this.a = future;
        this.b = kw1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.onSuccess(vw1.l(this.a));
        } catch (Error | RuntimeException e) {
            this.b.a(e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            kw1 kw1Var = this.b;
            if (cause == null) {
                kw1Var.a(e2);
            } else {
                kw1Var.a(cause);
            }
        }
    }

    public String toString() {
        return vw1$e.class.getSimpleName() + "," + this.b;
    }
}
