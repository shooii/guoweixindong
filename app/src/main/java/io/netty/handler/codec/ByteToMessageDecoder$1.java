package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteToMessageDecoder$1 implements ByteToMessageDecoder$Cumulator {
    @Override // io.netty.handler.codec.ByteToMessageDecoder$Cumulator
    public ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        if (byteBuf == byteBuf2) {
            byteBuf2.release();
            return byteBuf;
        }
        if (!byteBuf.isReadable() && byteBuf2.isContiguous()) {
            byteBuf.release();
            return byteBuf2;
        }
        try {
            int i = byteBuf2.readableBytes();
            if (i <= byteBuf.maxWritableBytes() && (i <= byteBuf.maxFastWritableBytes() || byteBuf.refCnt() <= 1)) {
                if (!byteBuf.isReadOnly()) {
                    byteBuf.writeBytes(byteBuf2, byteBuf2.readerIndex(), i);
                    byteBuf2.readerIndex(byteBuf2.writerIndex());
                    return byteBuf;
                }
            }
            return ByteToMessageDecoder.expandCumulation(byteBufAllocator, byteBuf, byteBuf2);
        } finally {
            byteBuf2.release();
        }
    }
}
