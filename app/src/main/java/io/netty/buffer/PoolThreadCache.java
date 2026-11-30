package io.netty.buffer;

import defpackage.nv3;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class PoolThreadCache {
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(PoolThreadCache.class);
    private int allocations;
    final PoolArena<ByteBuffer> directArena;
    private final int freeSweepAllocationThreshold;
    private final AtomicBoolean freed = new AtomicBoolean();
    final PoolArena<byte[]> heapArena;
    private final PoolThreadCache$MemoryRegionCache<ByteBuffer>[] normalDirectCaches;
    private final PoolThreadCache$MemoryRegionCache<byte[]>[] normalHeapCaches;
    private final PoolThreadCache$MemoryRegionCache<ByteBuffer>[] smallSubPageDirectCaches;
    private final PoolThreadCache$MemoryRegionCache<byte[]>[] smallSubPageHeapCaches;

    public PoolThreadCache(PoolArena<byte[]> poolArena, PoolArena<ByteBuffer> poolArena2, int i, int i2, int i3, int i4) {
        PoolThreadCache$MemoryRegionCache<ByteBuffer>[] poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches;
        PoolThreadCache$MemoryRegionCache<ByteBuffer>[] poolThreadCache$MemoryRegionCacheArrCreateNormalCaches;
        PoolThreadCache$MemoryRegionCache<byte[]>[] poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches2;
        PoolThreadCache$MemoryRegionCache<byte[]>[] poolThreadCache$MemoryRegionCacheArrCreateNormalCaches2;
        ObjectUtil.checkPositiveOrZero(i3, "maxCachedBufferCapacity");
        this.freeSweepAllocationThreshold = i4;
        this.heapArena = poolArena;
        this.directArena = poolArena2;
        if (poolArena2 != null) {
            poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches = createSubPageCaches(i, poolArena2.numSmallSubpagePools);
            this.smallSubPageDirectCaches = poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches;
            poolThreadCache$MemoryRegionCacheArrCreateNormalCaches = createNormalCaches(i2, i3, poolArena2);
            this.normalDirectCaches = poolThreadCache$MemoryRegionCacheArrCreateNormalCaches;
            poolArena2.numThreadCaches.getAndIncrement();
        } else {
            this.smallSubPageDirectCaches = null;
            this.normalDirectCaches = null;
            poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches = null;
            poolThreadCache$MemoryRegionCacheArrCreateNormalCaches = null;
        }
        if (poolArena != null) {
            poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches2 = createSubPageCaches(i, poolArena.numSmallSubpagePools);
            this.smallSubPageHeapCaches = poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches2;
            poolThreadCache$MemoryRegionCacheArrCreateNormalCaches2 = createNormalCaches(i2, i3, poolArena);
            this.normalHeapCaches = poolThreadCache$MemoryRegionCacheArrCreateNormalCaches2;
            poolArena.numThreadCaches.getAndIncrement();
        } else {
            this.smallSubPageHeapCaches = null;
            this.normalHeapCaches = null;
            poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches2 = null;
            poolThreadCache$MemoryRegionCacheArrCreateNormalCaches2 = null;
        }
        if (!(poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches == null && poolThreadCache$MemoryRegionCacheArrCreateNormalCaches == null && poolThreadCache$MemoryRegionCacheArrCreateSubPageCaches2 == null && poolThreadCache$MemoryRegionCacheArrCreateNormalCaches2 == null) && i4 < 1) {
            ym5.a("freeSweepAllocationThreshold: ", i4, " (expected: > 0)");
            throw null;
        }
    }

    private boolean allocate(PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache, PooledByteBuf pooledByteBuf, int i) {
        if (poolThreadCache$MemoryRegionCache == null) {
            return false;
        }
        boolean zAllocate = poolThreadCache$MemoryRegionCache.allocate(pooledByteBuf, i, this);
        int i2 = this.allocations + 1;
        this.allocations = i2;
        if (i2 >= this.freeSweepAllocationThreshold) {
            this.allocations = 0;
            trim();
        }
        return zAllocate;
    }

    private PoolThreadCache$MemoryRegionCache<?> cache(PoolArena<?> poolArena, int i, PoolArena$SizeClass poolArena$SizeClass) {
        int i2 = PoolThreadCache$1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[poolArena$SizeClass.ordinal()];
        if (i2 == 1) {
            return cacheForNormal(poolArena, i);
        }
        if (i2 == 2) {
            return cacheForSmall(poolArena, i);
        }
        nv3.a();
        return null;
    }

    private PoolThreadCache$MemoryRegionCache<?> cacheForNormal(PoolArena<?> poolArena, int i) {
        int i2 = i - poolArena.numSmallSubpagePools;
        return poolArena.isDirect() ? cache(this.normalDirectCaches, i2) : cache(this.normalHeapCaches, i2);
    }

    private PoolThreadCache$MemoryRegionCache<?> cacheForSmall(PoolArena<?> poolArena, int i) {
        return poolArena.isDirect() ? cache(this.smallSubPageDirectCaches, i) : cache(this.smallSubPageHeapCaches, i);
    }

    private static void checkCacheMayLeak(PoolThreadCache$MemoryRegionCache<?>[] poolThreadCache$MemoryRegionCacheArr, String str) {
        for (PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache : poolThreadCache$MemoryRegionCacheArr) {
            if (!PoolThreadCache$MemoryRegionCache.access$000(poolThreadCache$MemoryRegionCache).isEmpty()) {
                logger.debug("{} memory may leak.", str);
                return;
            }
        }
    }

    private static <T> PoolThreadCache$MemoryRegionCache<T>[] createNormalCaches(int i, int i2, PoolArena<T> poolArena) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        int iMin = Math.min(poolArena.chunkSize, i2);
        ArrayList arrayList = new ArrayList();
        for (int i3 = poolArena.numSmallSubpagePools; i3 < poolArena.nSizes && poolArena.sizeIdx2size(i3) <= iMin; i3++) {
            arrayList.add(new PoolThreadCache$NormalMemoryRegionCache(i));
        }
        return (PoolThreadCache$MemoryRegionCache[]) arrayList.toArray(new PoolThreadCache$MemoryRegionCache[0]);
    }

    private static <T> PoolThreadCache$MemoryRegionCache<T>[] createSubPageCaches(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        PoolThreadCache$MemoryRegionCache<T>[] poolThreadCache$MemoryRegionCacheArr = new PoolThreadCache$MemoryRegionCache[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            poolThreadCache$MemoryRegionCacheArr[i3] = new PoolThreadCache$SubPageMemoryRegionCache(i);
        }
        return poolThreadCache$MemoryRegionCacheArr;
    }

    public static int log2(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public boolean add(PoolArena<?> poolArena, PoolChunk poolChunk, ByteBuffer byteBuffer, long j, int i, PoolArena$SizeClass poolArena$SizeClass) {
        PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCacheCache = cache(poolArena, poolArena.size2SizeIdx(i), poolArena$SizeClass);
        if (poolThreadCache$MemoryRegionCacheCache == null || this.freed.get()) {
            return false;
        }
        return poolThreadCache$MemoryRegionCacheCache.add(poolChunk, byteBuffer, j, i);
    }

    public boolean allocateNormal(PoolArena<?> poolArena, PooledByteBuf<?> pooledByteBuf, int i, int i2) {
        return allocate(cacheForNormal(poolArena, i2), pooledByteBuf, i);
    }

    public boolean allocateSmall(PoolArena<?> poolArena, PooledByteBuf<?> pooledByteBuf, int i, int i2) {
        return allocate(cacheForSmall(poolArena, i2), pooledByteBuf, i);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            free(true);
        }
    }

    public void free(boolean z) {
        boolean zCompareAndSet = this.freed.compareAndSet(false, true);
        PoolThreadCache$MemoryRegionCache<ByteBuffer>[] poolThreadCache$MemoryRegionCacheArr = this.smallSubPageDirectCaches;
        if (!zCompareAndSet) {
            checkCacheMayLeak(poolThreadCache$MemoryRegionCacheArr, "SmallSubPageDirectCaches");
            checkCacheMayLeak(this.normalDirectCaches, "NormalDirectCaches");
            checkCacheMayLeak(this.smallSubPageHeapCaches, "SmallSubPageHeapCaches");
            checkCacheMayLeak(this.normalHeapCaches, "NormalHeapCaches");
            return;
        }
        int iFree = free(poolThreadCache$MemoryRegionCacheArr, z) + free(this.normalDirectCaches, z) + free((PoolThreadCache$MemoryRegionCache<?>[]) this.smallSubPageHeapCaches, z) + free((PoolThreadCache$MemoryRegionCache<?>[]) this.normalHeapCaches, z);
        if (iFree > 0) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Freed {} thread-local buffer(s) from thread: {}", Integer.valueOf(iFree), Thread.currentThread().getName());
            }
        }
        PoolArena<ByteBuffer> poolArena = this.directArena;
        if (poolArena != null) {
            poolArena.numThreadCaches.getAndDecrement();
        }
        PoolArena<byte[]> poolArena2 = this.heapArena;
        if (poolArena2 != null) {
            poolArena2.numThreadCaches.getAndDecrement();
        }
    }

    public void trim() {
        trim(this.smallSubPageDirectCaches);
        trim(this.normalDirectCaches);
        trim((PoolThreadCache$MemoryRegionCache<?>[]) this.smallSubPageHeapCaches);
        trim((PoolThreadCache$MemoryRegionCache<?>[]) this.normalHeapCaches);
    }

    private static void trim(PoolThreadCache$MemoryRegionCache<?>[] poolThreadCache$MemoryRegionCacheArr) {
        if (poolThreadCache$MemoryRegionCacheArr == null) {
            return;
        }
        for (PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache : poolThreadCache$MemoryRegionCacheArr) {
            trim(poolThreadCache$MemoryRegionCache);
        }
    }

    private static void trim(PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache) {
        if (poolThreadCache$MemoryRegionCache == null) {
            return;
        }
        poolThreadCache$MemoryRegionCache.trim();
    }

    private static <T> PoolThreadCache$MemoryRegionCache<T> cache(PoolThreadCache$MemoryRegionCache<T>[] poolThreadCache$MemoryRegionCacheArr, int i) {
        if (poolThreadCache$MemoryRegionCacheArr == null || i > poolThreadCache$MemoryRegionCacheArr.length - 1) {
            return null;
        }
        return poolThreadCache$MemoryRegionCacheArr[i];
    }

    private static int free(PoolThreadCache$MemoryRegionCache<?>[] poolThreadCache$MemoryRegionCacheArr, boolean z) {
        if (poolThreadCache$MemoryRegionCacheArr == null) {
            return 0;
        }
        int iFree = 0;
        for (PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache : poolThreadCache$MemoryRegionCacheArr) {
            iFree += free(poolThreadCache$MemoryRegionCache, z);
        }
        return iFree;
    }

    private static int free(PoolThreadCache$MemoryRegionCache<?> poolThreadCache$MemoryRegionCache, boolean z) {
        if (poolThreadCache$MemoryRegionCache == null) {
            return 0;
        }
        return poolThreadCache$MemoryRegionCache.free(z);
    }
}
