package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf extends UnpooledUnsafeHeapByteBuf {
    public UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf(UnpooledByteBufAllocator unpooledByteBufAllocator, int i, int i2) {
        super(unpooledByteBufAllocator, i, i2);
    }

    @Override // io.netty.buffer.UnpooledUnsafeHeapByteBuf, io.netty.buffer.UnpooledHeapByteBuf
    public byte[] allocateArray(int i) {
        byte[] bArrAllocateArray = super.allocateArray(i);
        ((UnpooledByteBufAllocator) alloc()).incrementHeap(bArrAllocateArray.length);
        return bArrAllocateArray;
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void freeArray(byte[] bArr) {
        int length = bArr.length;
        super.freeArray(bArr);
        ((UnpooledByteBufAllocator) alloc()).decrementHeap(length);
    }
}
