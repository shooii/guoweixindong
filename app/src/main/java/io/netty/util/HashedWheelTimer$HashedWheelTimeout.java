package io.netty.util;

import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HashedWheelTimer$HashedWheelTimeout implements Timeout, Runnable {
    private static final AtomicIntegerFieldUpdater<HashedWheelTimer$HashedWheelTimeout> STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(HashedWheelTimer$HashedWheelTimeout.class, "state");
    private static final int ST_CANCELLED = 1;
    private static final int ST_EXPIRED = 2;
    private static final int ST_INIT = 0;
    HashedWheelTimer$HashedWheelBucket bucket;
    private final long deadline;
    HashedWheelTimer$HashedWheelTimeout next;
    HashedWheelTimer$HashedWheelTimeout prev;
    long remainingRounds;
    private volatile int state = 0;
    private final TimerTask task;
    private final HashedWheelTimer timer;

    public HashedWheelTimer$HashedWheelTimeout(HashedWheelTimer hashedWheelTimer, TimerTask timerTask, long j) {
        this.timer = hashedWheelTimer;
        this.task = timerTask;
        this.deadline = j;
    }

    public static /* synthetic */ HashedWheelTimer access$1300(HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout) {
        return hashedWheelTimer$HashedWheelTimeout.timer;
    }

    public static /* synthetic */ long access$800(HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout) {
        return hashedWheelTimer$HashedWheelTimeout.deadline;
    }

    @Override // io.netty.util.Timeout
    public boolean cancel() {
        if (!compareAndSetState(0, 1)) {
            return false;
        }
        HashedWheelTimer.access$1000(this.timer).add(this);
        return true;
    }

    public boolean compareAndSetState(int i, int i2) {
        return STATE_UPDATER.compareAndSet(this, i, i2);
    }

    public void expire() {
        if (compareAndSetState(0, 2)) {
            try {
                HashedWheelTimer.access$1200(this.timer).execute(this);
            } catch (Throwable th) {
                InternalLogger internalLogger = HashedWheelTimer.logger;
                if (internalLogger.isWarnEnabled()) {
                    internalLogger.warn("An exception was thrown while submit " + TimerTask.class.getSimpleName() + " for execution.", th);
                }
            }
        }
    }

    @Override // io.netty.util.Timeout
    public boolean isCancelled() {
        return state() == 1;
    }

    @Override // io.netty.util.Timeout
    public boolean isExpired() {
        return state() == 2;
    }

    public void remove() {
        HashedWheelTimer$HashedWheelBucket hashedWheelTimer$HashedWheelBucket = this.bucket;
        if (hashedWheelTimer$HashedWheelBucket != null) {
            hashedWheelTimer$HashedWheelBucket.remove(this);
        } else {
            HashedWheelTimer.access$1100(this.timer).decrementAndGet();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.task.run(this);
        } catch (Throwable th) {
            InternalLogger internalLogger = HashedWheelTimer.logger;
            if (internalLogger.isWarnEnabled()) {
                internalLogger.warn("An exception was thrown by " + TimerTask.class.getSimpleName() + '.', th);
            }
        }
    }

    public int state() {
        return this.state;
    }

    @Override // io.netty.util.Timeout
    public TimerTask task() {
        return this.task;
    }

    @Override // io.netty.util.Timeout
    public Timer timer() {
        return this.timer;
    }

    public String toString() {
        long jNanoTime = (this.deadline - System.nanoTime()) + HashedWheelTimer.access$200(this.timer);
        StringBuilder sb = new StringBuilder(192);
        sb.append(StringUtil.simpleClassName(this));
        sb.append("(deadline: ");
        if (jNanoTime > 0) {
            sb.append(jNanoTime);
            sb.append(" ns later");
        } else if (jNanoTime < 0) {
            sb.append(-jNanoTime);
            sb.append(" ns ago");
        } else {
            sb.append("now");
        }
        if (isCancelled()) {
            sb.append(", cancelled");
        }
        sb.append(", task: ");
        sb.append(task());
        sb.append(')');
        return sb.toString();
    }
}
