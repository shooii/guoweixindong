package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class t43 extends zc4$a implements q21 {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public t43(ThreadFactory threadFactory) {
        this.a = cd4.a(threadFactory);
    }

    @Override // defpackage.q21
    public void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }
}
