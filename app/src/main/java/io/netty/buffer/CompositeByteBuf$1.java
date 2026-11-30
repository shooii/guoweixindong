package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CompositeByteBuf$1 implements CompositeByteBuf$ByteWrapper<byte[]> {
    @Override // io.netty.buffer.CompositeByteBuf$ByteWrapper
    public /* bridge */ /* synthetic */ boolean isEmpty(byte[] bArr) {
        return isEmpty2(bArr);
    }

    @Override // io.netty.buffer.CompositeByteBuf$ByteWrapper
    public /* bridge */ /* synthetic */ ByteBuf wrap(byte[] bArr) {
        return wrap2(bArr);
    }

    /* JADX INFO: renamed from: isEmpty, reason: avoid collision after fix types in other method */
    public boolean isEmpty2(byte[] bArr) {
        return bArr.length == 0;
    }

    /* JADX INFO: renamed from: wrap, reason: avoid collision after fix types in other method */
    public ByteBuf wrap2(byte[] bArr) {
        return Unpooled.wrappedBuffer(bArr);
    }
}
