package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HashedWheelTimer$Worker implements Runnable {
    final /* synthetic */ HashedWheelTimer this$0;
    private long tick;
    private final Set<Timeout> unprocessedTimeouts;

    private HashedWheelTimer$Worker(HashedWheelTimer hashedWheelTimer) {
        this.this$0 = hashedWheelTimer;
        this.unprocessedTimeouts = new HashSet();
    }

    private void processCancelledTasks() {
        while (true) {
            HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout = (HashedWheelTimer$HashedWheelTimeout) HashedWheelTimer.access$1000(this.this$0).poll();
            if (hashedWheelTimer$HashedWheelTimeout == null) {
                return;
            }
            try {
                hashedWheelTimer$HashedWheelTimeout.remove();
            } catch (Throwable th) {
                if (HashedWheelTimer.logger.isWarnEnabled()) {
                    HashedWheelTimer.logger.warn("An exception was thrown while process a cancellation task", th);
                }
            }
        }
    }

    private void transferTimeoutsToBuckets() {
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout;
        for (int i = 0; i < 100000 && (hashedWheelTimer$HashedWheelTimeout = (HashedWheelTimer$HashedWheelTimeout) HashedWheelTimer.access$700(this.this$0).poll()) != null; i++) {
            if (hashedWheelTimer$HashedWheelTimeout.state() != 1) {
                long jAccess$800 = HashedWheelTimer$HashedWheelTimeout.access$800(hashedWheelTimer$HashedWheelTimeout) / HashedWheelTimer.access$900(this.this$0);
                hashedWheelTimer$HashedWheelTimeout.remainingRounds = (jAccess$800 - this.tick) / ((long) HashedWheelTimer.access$500(this.this$0).length);
                HashedWheelTimer.access$500(this.this$0)[(int) (Math.max(jAccess$800, this.tick) & ((long) HashedWheelTimer.access$400(this.this$0)))].addTimeout(hashedWheelTimer$HashedWheelTimeout);
            }
        }
    }

    private long waitForNextTick() {
        long jAccess$900 = HashedWheelTimer.access$900(this.this$0) * (this.tick + 1);
        while (true) {
            long jNanoTime = System.nanoTime() - HashedWheelTimer.access$200(this.this$0);
            long j = ((jAccess$900 - jNanoTime) + 999999) / 1000000;
            if (j <= 0) {
                if (jNanoTime == Long.MIN_VALUE) {
                    return -9223372036854775807L;
                }
                return jNanoTime;
            }
            if (PlatformDependent.isWindows()) {
                j = (j / 10) * 10;
                if (j == 0) {
                    j = 1;
                }
            }
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused) {
                if (HashedWheelTimer.access$600().get(this.this$0) == 2) {
                    return Long.MIN_VALUE;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        HashedWheelTimer.access$202(this.this$0, System.nanoTime());
        if (HashedWheelTimer.access$200(this.this$0) == 0) {
            HashedWheelTimer.access$202(this.this$0, 1L);
        }
        HashedWheelTimer.access$300(this.this$0).countDown();
        do {
            long jWaitForNextTick = waitForNextTick();
            if (jWaitForNextTick > 0) {
                int iAccess$400 = (int) (this.tick & ((long) HashedWheelTimer.access$400(this.this$0)));
                processCancelledTasks();
                HashedWheelTimer$HashedWheelBucket hashedWheelTimer$HashedWheelBucket = HashedWheelTimer.access$500(this.this$0)[iAccess$400];
                transferTimeoutsToBuckets();
                hashedWheelTimer$HashedWheelBucket.expireTimeouts(jWaitForNextTick);
                this.tick++;
            }
        } while (HashedWheelTimer.access$600().get(this.this$0) == 1);
        for (HashedWheelTimer$HashedWheelBucket hashedWheelTimer$HashedWheelBucket2 : HashedWheelTimer.access$500(this.this$0)) {
            hashedWheelTimer$HashedWheelBucket2.clearTimeouts(this.unprocessedTimeouts);
        }
        while (true) {
            HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout = (HashedWheelTimer$HashedWheelTimeout) HashedWheelTimer.access$700(this.this$0).poll();
            if (hashedWheelTimer$HashedWheelTimeout == null) {
                processCancelledTasks();
                return;
            } else if (!hashedWheelTimer$HashedWheelTimeout.isCancelled()) {
                this.unprocessedTimeouts.add(hashedWheelTimer$HashedWheelTimeout);
            }
        }
    }

    public Set<Timeout> unprocessedTimeouts() {
        return Collections.unmodifiableSet(this.unprocessedTimeouts);
    }

    public /* synthetic */ HashedWheelTimer$Worker(HashedWheelTimer hashedWheelTimer, HashedWheelTimer$1 hashedWheelTimer$1) {
        this(hashedWheelTimer);
    }
}
