package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ww1 extends ez1 {
    public static void a(yl2 yl2Var, jw1 jw1Var, Executor executor) {
        fw3.n(jw1Var);
        yl2Var.a(new ww1$a(yl2Var, jw1Var), executor);
    }

    public static Object b(Future future) {
        fw3.w(future.isDone(), "Future was expected to be done: %s", future);
        return x55.a(future);
    }
}
