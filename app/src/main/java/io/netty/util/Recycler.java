package io.netty.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class Recycler<T> {
    private static final boolean BATCH_FAST_TL_ONLY;
    private static final boolean BLOCKING_POOL;
    private static final int DEFAULT_INITIAL_MAX_CAPACITY_PER_THREAD = 4096;
    private static final int DEFAULT_MAX_CAPACITY_PER_THREAD;
    private static final int DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD;
    private static final Recycler$Handle<?> NOOP_HANDLE;
    private static final int RATIO;
    private static final InternalLogger logger;
    private final int chunkSize;
    private final int interval;
    private final int maxCapacityPerThread;
    private final FastThreadLocal<Recycler$LocalPool<T>> threadLocal;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) Recycler.class);
        logger = internalLoggerFactory;
        NOOP_HANDLE = new Recycler$1();
        int i = SystemPropertyUtil.getInt("io.netty.recycler.maxCapacityPerThread", SystemPropertyUtil.getInt("io.netty.recycler.maxCapacity", 4096));
        int i2 = i >= 0 ? i : 4096;
        DEFAULT_MAX_CAPACITY_PER_THREAD = i2;
        int i3 = SystemPropertyUtil.getInt("io.netty.recycler.chunkSize", 32);
        DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD = i3;
        int iMax = Math.max(0, SystemPropertyUtil.getInt("io.netty.recycler.ratio", 8));
        RATIO = iMax;
        boolean z = SystemPropertyUtil.getBoolean("io.netty.recycler.blocking", false);
        BLOCKING_POOL = z;
        boolean z2 = SystemPropertyUtil.getBoolean("io.netty.recycler.batchFastThreadLocalOnly", true);
        BATCH_FAST_TL_ONLY = z2;
        if (internalLoggerFactory.isDebugEnabled()) {
            if (i2 == 0) {
                internalLoggerFactory.debug("-Dio.netty.recycler.maxCapacityPerThread: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.ratio: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.chunkSize: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.blocking: disabled");
                internalLoggerFactory.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: disabled");
                return;
            }
            internalLoggerFactory.debug("-Dio.netty.recycler.maxCapacityPerThread: {}", Integer.valueOf(i2));
            internalLoggerFactory.debug("-Dio.netty.recycler.ratio: {}", Integer.valueOf(iMax));
            internalLoggerFactory.debug("-Dio.netty.recycler.chunkSize: {}", Integer.valueOf(i3));
            internalLoggerFactory.debug("-Dio.netty.recycler.blocking: {}", Boolean.valueOf(z));
            internalLoggerFactory.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: {}", Boolean.valueOf(z2));
        }
    }

    public Recycler(int i, int i2, int i3) {
        this.threadLocal = new Recycler$2(this);
        this.interval = Math.max(0, i2);
        if (i <= 0) {
            this.maxCapacityPerThread = 0;
            this.chunkSize = 0;
        } else {
            int iMax = Math.max(4, i);
            this.maxCapacityPerThread = iMax;
            this.chunkSize = Math.max(2, Math.min(i3, iMax >> 1));
        }
    }

    public static /* synthetic */ int access$000(Recycler recycler) {
        return recycler.maxCapacityPerThread;
    }

    public static /* synthetic */ int access$100(Recycler recycler) {
        return recycler.interval;
    }

    public static /* synthetic */ int access$200(Recycler recycler) {
        return recycler.chunkSize;
    }

    public static /* synthetic */ boolean access$600() {
        return BATCH_FAST_TL_ONLY;
    }

    public static /* synthetic */ boolean access$700() {
        return BLOCKING_POOL;
    }

    public final T get() {
        if (this.maxCapacityPerThread == 0) {
            return newObject(NOOP_HANDLE);
        }
        Recycler$LocalPool<T> recycler$LocalPool = this.threadLocal.get();
        Recycler$DefaultHandle<T> recycler$DefaultHandleClaim = recycler$LocalPool.claim();
        if (recycler$DefaultHandleClaim != null) {
            return recycler$DefaultHandleClaim.get();
        }
        Recycler$DefaultHandle<T> recycler$DefaultHandleNewHandle = recycler$LocalPool.newHandle();
        if (recycler$DefaultHandleNewHandle == null) {
            return newObject(NOOP_HANDLE);
        }
        T tNewObject = newObject(recycler$DefaultHandleNewHandle);
        recycler$DefaultHandleNewHandle.set(tNewObject);
        return tNewObject;
    }

    public abstract T newObject(Recycler$Handle<T> recycler$Handle);

    @Deprecated
    public final boolean recycle(T t, Recycler$Handle<T> recycler$Handle) {
        if (recycler$Handle == NOOP_HANDLE) {
            return false;
        }
        recycler$Handle.recycle(t);
        return true;
    }

    public final int threadLocalSize() {
        Recycler$LocalPool<T> ifExists = this.threadLocal.getIfExists();
        if (ifExists == null) {
            return 0;
        }
        return Recycler$LocalPool.access$300(ifExists).size() + Recycler$LocalPool.access$500(ifExists).size();
    }

    public Recycler(int i) {
        this(i, RATIO, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    @Deprecated
    public Recycler(int i, int i2) {
        this(i, RATIO, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    @Deprecated
    public Recycler(int i, int i2, int i3, int i4) {
        this(i, i3, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    @Deprecated
    public Recycler(int i, int i2, int i3, int i4, int i5) {
        this(i, i3, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    public Recycler() {
        this(DEFAULT_MAX_CAPACITY_PER_THREAD);
    }
}
