package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PoolArena$DirectArena extends PoolArena<ByteBuffer> {
    public PoolArena$DirectArena(PooledByteBufAllocator pooledByteBufAllocator, int i, int i2, int i3, int i4) {
        super(pooledByteBufAllocator, i, i2, i3, i4);
    }

    private static ByteBuffer allocateDirect(int i) {
        return PlatformDependent.useDirectBufferNoCleaner() ? PlatformDependent.allocateDirectNoCleaner(i) : ByteBuffer.allocateDirect(i);
    }

    @Override // io.netty.buffer.PoolArena
    public void destroyChunk(PoolChunk<ByteBuffer> poolChunk) {
        if (PlatformDependent.useDirectBufferNoCleaner()) {
            PlatformDependent.freeDirectNoCleaner((ByteBuffer) poolChunk.base);
        } else {
            PlatformDependent.freeDirectBuffer((ByteBuffer) poolChunk.base);
        }
    }

    @Override // io.netty.buffer.PoolArena
    public boolean isDirect() {
        return true;
    }

    /* JADX INFO: renamed from: memoryCopy, reason: avoid collision after fix types in other method */
    public void memoryCopy2(ByteBuffer byteBuffer, int i, PooledByteBuf<ByteBuffer> pooledByteBuf, int i2) {
        if (i2 == 0) {
            return;
        }
        if (PoolArena.access$000()) {
            PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) i), PlatformDependent.directBufferAddress(pooledByteBuf.memory) + ((long) pooledByteBuf.offset), i2);
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        ByteBuffer byteBufferInternalNioBuffer = pooledByteBuf.internalNioBuffer();
        byteBufferDuplicate.position(i).limit(i + i2);
        byteBufferInternalNioBuffer.position(pooledByteBuf.offset);
        byteBufferInternalNioBuffer.put(byteBufferDuplicate);
    }

    @Override // io.netty.buffer.PoolArena
    public PooledByteBuf<ByteBuffer> newByteBuf(int i) {
        return PoolArena.access$000() ? PooledUnsafeDirectByteBuf.newInstance(i) : PooledDirectByteBuf.newInstance(i);
    }

    @Override // io.netty.buffer.PoolArena
    public PoolChunk<ByteBuffer> newChunk(int i, int i2, int i3, int i4) {
        int i5 = ((PoolArena) this).directMemoryCacheAlignment;
        if (i5 == 0) {
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i4);
            return new PoolChunk<>(this, byteBufferAllocateDirect, byteBufferAllocateDirect, i, i3, i4, i2);
        }
        ByteBuffer byteBufferAllocateDirect2 = allocateDirect(i4 + i5);
        return new PoolChunk<>(this, byteBufferAllocateDirect2, PlatformDependent.alignDirectBuffer(byteBufferAllocateDirect2, ((PoolArena) this).directMemoryCacheAlignment), i, i3, i4, i2);
    }

    @Override // io.netty.buffer.PoolArena
    public PoolChunk<ByteBuffer> newUnpooledChunk(int i) {
        int i2 = ((PoolArena) this).directMemoryCacheAlignment;
        if (i2 == 0) {
            ByteBuffer byteBufferAllocateDirect = allocateDirect(i);
            return new PoolChunk<>(this, byteBufferAllocateDirect, byteBufferAllocateDirect, i);
        }
        ByteBuffer byteBufferAllocateDirect2 = allocateDirect(i2 + i);
        return new PoolChunk<>(this, byteBufferAllocateDirect2, PlatformDependent.alignDirectBuffer(byteBufferAllocateDirect2, ((PoolArena) this).directMemoryCacheAlignment), i);
    }

    @Override // io.netty.buffer.PoolArena
    public /* bridge */ /* synthetic */ void memoryCopy(ByteBuffer byteBuffer, int i, PooledByteBuf<ByteBuffer> pooledByteBuf, int i2) {
        memoryCopy2(byteBuffer, i, pooledByteBuf, i2);
    }
}
