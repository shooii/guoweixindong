package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class cd4 {
    public static final boolean a = b(true, "rx3.purge-enabled", true, true, new cd4$a());

    public static ScheduledExecutorService a(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(a);
        return scheduledThreadPoolExecutor;
    }

    public static boolean b(boolean z, String str, boolean z2, boolean z3, vv1 vv1Var) {
        if (!z) {
            return z3;
        }
        try {
            String str2 = (String) vv1Var.apply(str);
            return str2 == null ? z2 : "true".equals(str2);
        } catch (Throwable th) {
            da1.a(th);
            return z2;
        }
    }
}
