package io.netty.buffer;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.ThreadExecutorMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PooledByteBufAllocator$PoolThreadLocalCache extends FastThreadLocal<PoolThreadCache> {
    final /* synthetic */ PooledByteBufAllocator this$0;
    private final boolean useCacheForAllThreads;

    public PooledByteBufAllocator$PoolThreadLocalCache(PooledByteBufAllocator pooledByteBufAllocator, boolean z) {
        this.this$0 = pooledByteBufAllocator;
        this.useCacheForAllThreads = z;
    }

    private <T> PoolArena<T> leastUsedArena(PoolArena<T>[] poolArenaArr) {
        if (poolArenaArr == null || poolArenaArr.length == 0) {
            return null;
        }
        PoolArena<T> poolArena = poolArenaArr[0];
        if (poolArena.numThreadCaches.get() == 0) {
            return poolArena;
        }
        for (int i = 1; i < poolArenaArr.length; i++) {
            PoolArena<T> poolArena2 = poolArenaArr[i];
            if (poolArena2.numThreadCaches.get() < poolArena.numThreadCaches.get()) {
                poolArena = poolArena2;
            }
        }
        return poolArena;
    }

    public synchronized PoolThreadCache initialValue() {
        PoolArena poolArenaLeastUsedArena = leastUsedArena(PooledByteBufAllocator.access$000(this.this$0));
        PoolArena poolArenaLeastUsedArena2 = leastUsedArena(PooledByteBufAllocator.access$100(this.this$0));
        Thread threadCurrentThread = Thread.currentThread();
        EventExecutor eventExecutorCurrentExecutor = ThreadExecutorMap.currentExecutor();
        if (!this.useCacheForAllThreads && !(threadCurrentThread instanceof FastThreadLocalThread) && eventExecutorCurrentExecutor == null) {
            return new PoolThreadCache(poolArenaLeastUsedArena, poolArenaLeastUsedArena2, 0, 0, 0, 0);
        }
        PoolThreadCache poolThreadCache = new PoolThreadCache(poolArenaLeastUsedArena, poolArenaLeastUsedArena2, PooledByteBufAllocator.access$200(this.this$0), PooledByteBufAllocator.access$300(this.this$0), PooledByteBufAllocator.DEFAULT_MAX_CACHED_BUFFER_CAPACITY, PooledByteBufAllocator.access$400());
        if (PooledByteBufAllocator.access$500() > 0 && eventExecutorCurrentExecutor != null) {
            eventExecutorCurrentExecutor.scheduleAtFixedRate(PooledByteBufAllocator.access$600(this.this$0), PooledByteBufAllocator.access$500(), PooledByteBufAllocator.access$500(), TimeUnit.MILLISECONDS);
        }
        return poolThreadCache;
    }

    public /* bridge */ /* synthetic */ void onRemoval(Object obj) throws Exception {
        onRemoval((PoolThreadCache) obj);
    }

    public void onRemoval(PoolThreadCache poolThreadCache) {
        poolThreadCache.free(false);
    }

    /* JADX INFO: renamed from: initialValue, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m85initialValue() throws Exception {
        return initialValue();
    }
}
