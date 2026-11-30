package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RejectedExecutionHandlers {
    private static final RejectedExecutionHandler REJECT = new RejectedExecutionHandlers$1();

    private RejectedExecutionHandlers() {
    }

    public static RejectedExecutionHandler backoff(int i, long j, TimeUnit timeUnit) {
        ObjectUtil.checkPositive(i, "retries");
        return new RejectedExecutionHandlers$2(i, timeUnit.toNanos(j));
    }

    public static RejectedExecutionHandler reject() {
        return REJECT;
    }
}
