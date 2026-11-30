package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ta5 {
    public final Executor a;
    public final AtomicInteger b;

    public ta5(Executor executor) {
        executor.getClass();
        this.a = executor;
        this.b = new AtomicInteger(0);
    }

    public final int a() {
        return this.b.get();
    }

    public final void b() {
        this.b.set(0);
        wn2.a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }
}
