package io.netty.util.internal;

import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.concurrent.FastThreadLocalThread;
import java.lang.ref.ReferenceQueue;
import java.security.AccessController;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ObjectCleaner {
    private static final int REFERENCE_QUEUE_POLL_TIMEOUT_MS = Math.max(500, SystemPropertyUtil.getInt("io.netty.util.internal.ObjectCleaner.refQueuePollTimeout", Http2CodecUtil.DEFAULT_MAX_QUEUED_CONTROL_FRAMES));
    static final String CLEANER_THREAD_NAME = ObjectCleaner.class.getSimpleName().concat("Thread");
    private static final Set<ObjectCleaner$AutomaticCleanerReference> LIVE_SET = new ConcurrentSet();
    private static final ReferenceQueue<Object> REFERENCE_QUEUE = new ReferenceQueue<>();
    private static final AtomicBoolean CLEANER_RUNNING = new AtomicBoolean(false);
    private static final Runnable CLEANER_TASK = new ObjectCleaner$1();

    private ObjectCleaner() {
    }

    public static /* synthetic */ Set access$000() {
        return LIVE_SET;
    }

    public static /* synthetic */ int access$100() {
        return REFERENCE_QUEUE_POLL_TIMEOUT_MS;
    }

    public static /* synthetic */ ReferenceQueue access$200() {
        return REFERENCE_QUEUE;
    }

    public static /* synthetic */ AtomicBoolean access$300() {
        return CLEANER_RUNNING;
    }

    public static int getLiveSetCount() {
        return LIVE_SET.size();
    }

    public static void register(Object obj, Runnable runnable) {
        LIVE_SET.add(new ObjectCleaner$AutomaticCleanerReference(obj, (Runnable) ObjectUtil.checkNotNull(runnable, "cleanupTask")));
        if (CLEANER_RUNNING.compareAndSet(false, true)) {
            FastThreadLocalThread fastThreadLocalThread = new FastThreadLocalThread(CLEANER_TASK);
            fastThreadLocalThread.setPriority(1);
            AccessController.doPrivileged(new ObjectCleaner$2(fastThreadLocalThread));
            fastThreadLocalThread.setName(CLEANER_THREAD_NAME);
            fastThreadLocalThread.setDaemon(true);
            fastThreadLocalThread.start();
        }
    }
}
