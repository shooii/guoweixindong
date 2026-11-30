package okio;

import defpackage.ts0;
import defpackage.y55;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AsyncTimeout$Companion {
    public /* synthetic */ AsyncTimeout$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ boolean access$cancelScheduledTimeout(AsyncTimeout$Companion asyncTimeout$Companion, AsyncTimeout asyncTimeout) {
        return asyncTimeout$Companion.cancelScheduledTimeout(asyncTimeout);
    }

    public static final /* synthetic */ void access$scheduleTimeout(AsyncTimeout$Companion asyncTimeout$Companion, AsyncTimeout asyncTimeout, long j, boolean z) {
        asyncTimeout$Companion.scheduleTimeout(asyncTimeout, j, z);
    }

    private final boolean cancelScheduledTimeout(AsyncTimeout asyncTimeout) {
        ReentrantLock lock = AsyncTimeout.Companion.getLock();
        lock.lock();
        try {
            if (!AsyncTimeout.access$getInQueue$p(asyncTimeout)) {
                return false;
            }
            AsyncTimeout.access$setInQueue$p(asyncTimeout, false);
            for (AsyncTimeout asyncTimeoutAccess$getHead$cp = AsyncTimeout.access$getHead$cp(); asyncTimeoutAccess$getHead$cp != null; asyncTimeoutAccess$getHead$cp = AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp)) {
                if (AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp) == asyncTimeout) {
                    AsyncTimeout.access$setNext$p(asyncTimeoutAccess$getHead$cp, AsyncTimeout.access$getNext$p(asyncTimeout));
                    AsyncTimeout.access$setNext$p(asyncTimeout, null);
                    return false;
                }
            }
            return true;
        } finally {
            lock.unlock();
        }
    }

    private final void scheduleTimeout(AsyncTimeout asyncTimeout, long j, boolean z) {
        ReentrantLock lock = AsyncTimeout.Companion.getLock();
        lock.lock();
        try {
            if (AsyncTimeout.access$getInQueue$p(asyncTimeout)) {
                throw new IllegalStateException("Unbalanced enter/exit");
            }
            AsyncTimeout.access$setInQueue$p(asyncTimeout, true);
            if (AsyncTimeout.access$getHead$cp() == null) {
                AsyncTimeout.access$setHead$cp(new AsyncTimeout());
                new AsyncTimeout$Watchdog().start();
            }
            long jNanoTime = System.nanoTime();
            if (j != 0 && z) {
                AsyncTimeout.access$setTimeoutAt$p(asyncTimeout, Math.min(j, asyncTimeout.deadlineNanoTime() - jNanoTime) + jNanoTime);
            } else if (j != 0) {
                AsyncTimeout.access$setTimeoutAt$p(asyncTimeout, j + jNanoTime);
            } else {
                if (!z) {
                    throw new AssertionError();
                }
                AsyncTimeout.access$setTimeoutAt$p(asyncTimeout, asyncTimeout.deadlineNanoTime());
            }
            long jAccess$remainingNanos = AsyncTimeout.access$remainingNanos(asyncTimeout, jNanoTime);
            AsyncTimeout asyncTimeoutAccess$getHead$cp = AsyncTimeout.access$getHead$cp();
            asyncTimeoutAccess$getHead$cp.getClass();
            while (AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp) != null) {
                AsyncTimeout asyncTimeoutAccess$getNext$p = AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp);
                asyncTimeoutAccess$getNext$p.getClass();
                if (jAccess$remainingNanos < AsyncTimeout.access$remainingNanos(asyncTimeoutAccess$getNext$p, jNanoTime)) {
                    break;
                }
                asyncTimeoutAccess$getHead$cp = AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp);
                asyncTimeoutAccess$getHead$cp.getClass();
            }
            AsyncTimeout.access$setNext$p(asyncTimeout, AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp));
            AsyncTimeout.access$setNext$p(asyncTimeoutAccess$getHead$cp, asyncTimeout);
            if (asyncTimeoutAccess$getHead$cp == AsyncTimeout.access$getHead$cp()) {
                AsyncTimeout.Companion.getCondition().signal();
            }
            y55 y55Var = y55.a;
            lock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final AsyncTimeout awaitTimeout$okio() throws InterruptedException {
        AsyncTimeout asyncTimeoutAccess$getHead$cp = AsyncTimeout.access$getHead$cp();
        asyncTimeoutAccess$getHead$cp.getClass();
        AsyncTimeout asyncTimeoutAccess$getNext$p = AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp);
        if (asyncTimeoutAccess$getNext$p == null) {
            long jNanoTime = System.nanoTime();
            getCondition().await(AsyncTimeout.access$getIDLE_TIMEOUT_MILLIS$cp(), TimeUnit.MILLISECONDS);
            AsyncTimeout asyncTimeoutAccess$getHead$cp2 = AsyncTimeout.access$getHead$cp();
            asyncTimeoutAccess$getHead$cp2.getClass();
            if (AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getHead$cp2) != null || System.nanoTime() - jNanoTime < AsyncTimeout.access$getIDLE_TIMEOUT_NANOS$cp()) {
                return null;
            }
            return AsyncTimeout.access$getHead$cp();
        }
        long jAccess$remainingNanos = AsyncTimeout.access$remainingNanos(asyncTimeoutAccess$getNext$p, System.nanoTime());
        if (jAccess$remainingNanos > 0) {
            getCondition().await(jAccess$remainingNanos, TimeUnit.NANOSECONDS);
            return null;
        }
        AsyncTimeout asyncTimeoutAccess$getHead$cp3 = AsyncTimeout.access$getHead$cp();
        asyncTimeoutAccess$getHead$cp3.getClass();
        AsyncTimeout.access$setNext$p(asyncTimeoutAccess$getHead$cp3, AsyncTimeout.access$getNext$p(asyncTimeoutAccess$getNext$p));
        AsyncTimeout.access$setNext$p(asyncTimeoutAccess$getNext$p, null);
        return asyncTimeoutAccess$getNext$p;
    }

    public final Condition getCondition() {
        return AsyncTimeout.access$getCondition$cp();
    }

    public final ReentrantLock getLock() {
        return AsyncTimeout.access$getLock$cp();
    }

    private AsyncTimeout$Companion() {
    }
}
