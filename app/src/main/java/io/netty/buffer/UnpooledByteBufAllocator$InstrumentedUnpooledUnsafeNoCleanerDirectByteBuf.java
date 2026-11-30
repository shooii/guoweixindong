package io.netty.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeNoCleanerDirectByteBuf {
    public UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf(UnpooledByteBufAllocator unpooledByteBufAllocator, int i, int i2) {
        super(unpooledByteBufAllocator, i, i2);
    }

    @Override // io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf, io.netty.buffer.UnpooledDirectByteBuf
    public ByteBuffer allocateDirect(int i) {
        ByteBuffer byteBufferAllocateDirect = super.allocateDirect(i);
        ((UnpooledByteBufAllocator) alloc()).incrementDirect(byteBufferAllocateDirect.capacity());
        return byteBufferAllocateDirect;
    }

    @Override // io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf, io.netty.buffer.UnpooledDirectByteBuf
    public void freeDirect(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        super.freeDirect(byteBuffer);
        ((UnpooledByteBufAllocator) alloc()).decrementDirect(iCapacity);
    }

    @Override // io.netty.buffer.UnpooledUnsafeNoCleanerDirectByteBuf
    public ByteBuffer reallocateDirect(ByteBuffer byteBuffer, int i) {
        int iCapacity = byteBuffer.capacity();
        ByteBuffer byteBufferReallocateDirect = super.reallocateDirect(byteBuffer, i);
        ((UnpooledByteBufAllocator) alloc()).incrementDirect(byteBufferReallocateDirect.capacity() - iCapacity);
        return byteBufferReallocateDirect;
    }
}
