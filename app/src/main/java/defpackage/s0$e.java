package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s0$e {
    public static final s0$e d = new s0$e();
    public final Runnable a;
    public final Executor b;
    public s0$e c;

    public s0$e() {
        this.a = null;
        this.b = null;
    }

    public s0$e(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
