package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ww1$a implements Runnable {
    public final Future a;
    public final jw1 b;

    public ww1$a(Future future, jw1 jw1Var) {
        this.a = future;
        this.b = jw1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable thA;
        Object obj = this.a;
        if ((obj instanceof ja2) && (thA = ka2.a((ja2) obj)) != null) {
            this.b.a(thA);
            return;
        }
        try {
            this.b.onSuccess(ww1.b(this.a));
        } catch (ExecutionException e) {
            this.b.a(e.getCause());
        } catch (Throwable th) {
            this.b.a(th);
        }
    }

    public String toString() {
        return z03.b(this).h(this.b).toString();
    }
}
