package io.netty.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PoolThreadCache$NormalMemoryRegionCache<T> extends PoolThreadCache$MemoryRegionCache<T> {
    public PoolThreadCache$NormalMemoryRegionCache(int i) {
        super(i, PoolArena$SizeClass.Normal);
    }

    @Override // io.netty.buffer.PoolThreadCache$MemoryRegionCache
    public void initBuf(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j, PooledByteBuf<T> pooledByteBuf, int i, PoolThreadCache poolThreadCache) {
        poolChunk.initBuf(pooledByteBuf, byteBuffer, j, i, poolThreadCache);
    }
}
