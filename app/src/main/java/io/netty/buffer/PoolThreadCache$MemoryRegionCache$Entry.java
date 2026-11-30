package io.netty.buffer;

import io.netty.util.internal.ObjectPool$Handle;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PoolThreadCache$MemoryRegionCache$Entry<T> {
    PoolChunk<T> chunk;
    long handle = -1;
    ByteBuffer nioBuffer;
    int normCapacity;
    final ObjectPool$Handle<PoolThreadCache$MemoryRegionCache$Entry<?>> recyclerHandle;

    public PoolThreadCache$MemoryRegionCache$Entry(ObjectPool$Handle<PoolThreadCache$MemoryRegionCache$Entry<?>> objectPool$Handle) {
        this.recyclerHandle = objectPool$Handle;
    }

    public void recycle() {
        this.chunk = null;
        this.nioBuffer = null;
        this.handle = -1L;
        this.recyclerHandle.recycle(this);
    }
}
