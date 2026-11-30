package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteToMessageDecoder$2 implements ByteToMessageDecoder$Cumulator {
    @Override // io.netty.handler.codec.ByteToMessageDecoder$Cumulator
    public ByteBuf cumulate(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) throws Throwable {
        CompositeByteBuf compositeByteBuf;
        Throwable th;
        if (byteBuf == byteBuf2) {
            byteBuf2.release();
            return byteBuf;
        }
        if (!byteBuf.isReadable()) {
            byteBuf.release();
            return byteBuf2;
        }
        CompositeByteBuf compositeByteBufAddFlattenedComponents = null;
        try {
            if ((byteBuf instanceof CompositeByteBuf) && byteBuf.refCnt() == 1) {
                compositeByteBuf = (CompositeByteBuf) byteBuf;
                try {
                    if (compositeByteBuf.writerIndex() != compositeByteBuf.capacity()) {
                        compositeByteBuf.capacity(compositeByteBuf.writerIndex());
                    }
                    compositeByteBufAddFlattenedComponents = compositeByteBuf;
                } catch (Throwable th2) {
                    th = th2;
                    if (byteBuf2 != null) {
                        byteBuf2.release();
                        if (compositeByteBuf != null && compositeByteBuf != byteBuf) {
                            compositeByteBuf.release();
                        }
                    }
                    throw th;
                }
            } else {
                compositeByteBufAddFlattenedComponents = byteBufAllocator.compositeBuffer(Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE).addFlattenedComponents(true, byteBuf);
            }
            compositeByteBufAddFlattenedComponents.addFlattenedComponents(true, byteBuf2);
            return compositeByteBufAddFlattenedComponents;
        } catch (Throwable th3) {
            compositeByteBuf = compositeByteBufAddFlattenedComponents;
            th = th3;
        }
    }
}
