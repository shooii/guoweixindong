package okhttp3.internal.concurrent;

import java.util.concurrent.CountDownLatch;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class TaskQueue$AwaitIdleTask extends Task {
    private final CountDownLatch latch;

    public TaskQueue$AwaitIdleTask() {
        super(Util.okHttpName + " awaitIdle", false);
        this.latch = new CountDownLatch(1);
    }

    public final CountDownLatch getLatch() {
        return this.latch;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.latch.countDown();
        return -1L;
    }
}
