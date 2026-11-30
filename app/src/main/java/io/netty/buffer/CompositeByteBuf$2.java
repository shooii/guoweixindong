package io.netty.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CompositeByteBuf$2 implements CompositeByteBuf$ByteWrapper<ByteBuffer> {
    @Override // io.netty.buffer.CompositeByteBuf$ByteWrapper
    public /* bridge */ /* synthetic */ boolean isEmpty(ByteBuffer byteBuffer) {
        return isEmpty2(byteBuffer);
    }

    @Override // io.netty.buffer.CompositeByteBuf$ByteWrapper
    public /* bridge */ /* synthetic */ ByteBuf wrap(ByteBuffer byteBuffer) {
        return wrap2(byteBuffer);
    }

    /* JADX INFO: renamed from: isEmpty, reason: avoid collision after fix types in other method */
    public boolean isEmpty2(ByteBuffer byteBuffer) {
        return !byteBuffer.hasRemaining();
    }

    /* JADX INFO: renamed from: wrap, reason: avoid collision after fix types in other method */
    public ByteBuf wrap2(ByteBuffer byteBuffer) {
        return Unpooled.wrappedBuffer(byteBuffer);
    }
}
