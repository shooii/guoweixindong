package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lu4$b {
    public final Executor a;
    public final ScheduledExecutorService b;
    public final Handler c;
    public final t80 d;
    public final xz3 e;
    public final xz3 f;

    public lu4$b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, t80 t80Var, xz3 xz3Var, xz3 xz3Var2) {
        this.a = executor;
        this.b = scheduledExecutorService;
        this.c = handler;
        this.d = t80Var;
        this.e = xz3Var;
        this.f = xz3Var2;
    }

    public lu4$a a() {
        return new vu4(this.e, this.f, this.d, this.a, this.b, this.c);
    }
}
