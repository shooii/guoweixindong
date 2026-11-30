package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PoolArena$HeapArena extends PoolArena<byte[]> {
    public PoolArena$HeapArena(PooledByteBufAllocator pooledByteBufAllocator, int i, int i2, int i3) {
        super(pooledByteBufAllocator, i, i2, i3, 0);
    }

    private static byte[] newByteArray(int i) {
        return PlatformDependent.allocateUninitializedArray(i);
    }

    @Override // io.netty.buffer.PoolArena
    public boolean isDirect() {
        return false;
    }

    /* JADX INFO: renamed from: memoryCopy, reason: avoid collision after fix types in other method */
    public void memoryCopy2(byte[] bArr, int i, PooledByteBuf<byte[]> pooledByteBuf, int i2) {
        if (i2 == 0) {
            return;
        }
        System.arraycopy(bArr, i, pooledByteBuf.memory, pooledByteBuf.offset, i2);
    }

    @Override // io.netty.buffer.PoolArena
    public PooledByteBuf<byte[]> newByteBuf(int i) {
        return PoolArena.access$000() ? PooledUnsafeHeapByteBuf.newUnsafeInstance(i) : PooledHeapByteBuf.newInstance(i);
    }

    @Override // io.netty.buffer.PoolArena
    public PoolChunk<byte[]> newChunk(int i, int i2, int i3, int i4) {
        return new PoolChunk<>(this, null, newByteArray(i4), i, i3, i4, i2);
    }

    @Override // io.netty.buffer.PoolArena
    public PoolChunk<byte[]> newUnpooledChunk(int i) {
        return new PoolChunk<>(this, null, newByteArray(i), i);
    }

    @Override // io.netty.buffer.PoolArena
    public /* bridge */ /* synthetic */ void memoryCopy(byte[] bArr, int i, PooledByteBuf<byte[]> pooledByteBuf, int i2) {
        memoryCopy2(bArr, i, pooledByteBuf, i2);
    }

    @Override // io.netty.buffer.PoolArena
    public void destroyChunk(PoolChunk<byte[]> poolChunk) {
    }
}
