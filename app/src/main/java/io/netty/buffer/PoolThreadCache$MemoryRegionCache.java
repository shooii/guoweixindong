package io.netty.buffer;

import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class PoolThreadCache$MemoryRegionCache<T> {
    private static final ObjectPool<PoolThreadCache$MemoryRegionCache$Entry> RECYCLER = ObjectPool.newPool(new PoolThreadCache$MemoryRegionCache$1());
    private int allocations;
    private final Queue<PoolThreadCache$MemoryRegionCache$Entry<T>> queue;
    private final int size;
    private final PoolArena$SizeClass sizeClass;

    public PoolThreadCache$MemoryRegionCache(int i, PoolArena$SizeClass poolArena$SizeClass) {
        int iSafeFindNextPositivePowerOfTwo = MathUtil.safeFindNextPositivePowerOfTwo(i);
        this.size = iSafeFindNextPositivePowerOfTwo;
        this.queue = PlatformDependent.newFixedMpscQueue(iSafeFindNextPositivePowerOfTwo);
        this.sizeClass = poolArena$SizeClass;
    }

    public static /* synthetic */ Queue access$000(PoolThreadCache$MemoryRegionCache poolThreadCache$MemoryRegionCache) {
        return poolThreadCache$MemoryRegionCache.queue;
    }

    private int free(int i, boolean z) {
        int i2 = 0;
        while (i2 < i) {
            PoolThreadCache$MemoryRegionCache$Entry<T> poolThreadCache$MemoryRegionCache$EntryPoll = this.queue.poll();
            if (poolThreadCache$MemoryRegionCache$EntryPoll == null) {
                break;
            }
            freeEntry(poolThreadCache$MemoryRegionCache$EntryPoll, z);
            i2++;
        }
        return i2;
    }

    private void freeEntry(PoolThreadCache$MemoryRegionCache$Entry poolThreadCache$MemoryRegionCache$Entry, boolean z) {
        PoolChunk<T> poolChunk = poolThreadCache$MemoryRegionCache$Entry.chunk;
        long j = poolThreadCache$MemoryRegionCache$Entry.handle;
        ByteBuffer byteBuffer = poolThreadCache$MemoryRegionCache$Entry.nioBuffer;
        int i = poolThreadCache$MemoryRegionCache$Entry.normCapacity;
        if (!z) {
            poolThreadCache$MemoryRegionCache$Entry.recycle();
        }
        poolChunk.arena.freeChunk(poolChunk, j, i, this.sizeClass, byteBuffer, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static PoolThreadCache$MemoryRegionCache$Entry newEntry(PoolChunk<?> poolChunk, ByteBuffer byteBuffer, long j, int i) {
        PoolThreadCache$MemoryRegionCache$Entry poolThreadCache$MemoryRegionCache$Entry = (PoolThreadCache$MemoryRegionCache$Entry) RECYCLER.get();
        poolThreadCache$MemoryRegionCache$Entry.chunk = poolChunk;
        poolThreadCache$MemoryRegionCache$Entry.nioBuffer = byteBuffer;
        poolThreadCache$MemoryRegionCache$Entry.handle = j;
        poolThreadCache$MemoryRegionCache$Entry.normCapacity = i;
        return poolThreadCache$MemoryRegionCache$Entry;
    }

    public final boolean add(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, int i) {
        PoolThreadCache$MemoryRegionCache$Entry<T> poolThreadCache$MemoryRegionCache$EntryNewEntry = newEntry(poolChunk, byteBuffer, j, i);
        boolean zOffer = this.queue.offer(poolThreadCache$MemoryRegionCache$EntryNewEntry);
        if (!zOffer) {
            poolThreadCache$MemoryRegionCache$EntryNewEntry.recycle();
        }
        return zOffer;
    }

    public final boolean allocate(PooledByteBuf<T> pooledByteBuf, int i, PoolThreadCache poolThreadCache) {
        PoolThreadCache$MemoryRegionCache$Entry<T> poolThreadCache$MemoryRegionCache$EntryPoll = this.queue.poll();
        if (poolThreadCache$MemoryRegionCache$EntryPoll == null) {
            return false;
        }
        initBuf(poolThreadCache$MemoryRegionCache$EntryPoll.chunk, poolThreadCache$MemoryRegionCache$EntryPoll.nioBuffer, poolThreadCache$MemoryRegionCache$EntryPoll.handle, pooledByteBuf, i, poolThreadCache);
        poolThreadCache$MemoryRegionCache$EntryPoll.recycle();
        this.allocations++;
        return true;
    }

    public abstract void initBuf(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, PooledByteBuf<T> pooledByteBuf, int i, PoolThreadCache poolThreadCache);

    public final void trim() {
        int i = this.size - this.allocations;
        this.allocations = 0;
        if (i > 0) {
            free(i, false);
        }
    }

    public final int free(boolean z) {
        return free(Integer.MAX_VALUE, z);
    }
}
