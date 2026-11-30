package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.decoder.DecoderJNI$Wrapper;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class BrotliDecoder extends ByteToMessageDecoder {
    private DecoderJNI$Wrapper decoder;
    private boolean destroyed;
    private final int inputBufferSize;

    static {
        try {
            Brotli.ensureAvailability();
        } catch (Throwable th) {
            throw new ExceptionInInitializerError(th);
        }
    }

    public BrotliDecoder(int i) {
        this.inputBufferSize = ObjectUtil.checkPositive(i, "inputBufferSize");
    }

    private BrotliDecoder$State decompress(ByteBuf byteBuf, List<Object> list, ByteBufAllocator byteBufAllocator) {
        while (true) {
            int i = BrotliDecoder$1.$SwitchMap$com$aayushatharva$brotli4j$decoder$DecoderJNI$Status[this.decoder.getStatus().ordinal()];
            if (i == 1) {
                return BrotliDecoder$State.DONE;
            }
            if (i == 2) {
                this.decoder.push(0);
            } else if (i == 3) {
                if (this.decoder.hasOutput()) {
                    list.add(pull(byteBufAllocator));
                }
                if (!byteBuf.isReadable()) {
                    return BrotliDecoder$State.NEEDS_MORE_INPUT;
                }
                ByteBuffer inputBuffer = this.decoder.getInputBuffer();
                inputBuffer.clear();
                this.decoder.push(readBytes(byteBuf, inputBuffer));
            } else {
                if (i != 4) {
                    return BrotliDecoder$State.ERROR;
                }
                list.add(pull(byteBufAllocator));
            }
        }
    }

    private void destroy() {
        if (this.destroyed) {
            return;
        }
        this.destroyed = true;
        this.decoder.destroy();
    }

    private ByteBuf pull(ByteBufAllocator byteBufAllocator) {
        ByteBuffer byteBufferPull = this.decoder.pull();
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(byteBufferPull.remaining());
        byteBufBuffer.writeBytes(byteBufferPull);
        return byteBufBuffer;
    }

    private static int readBytes(ByteBuf byteBuf, ByteBuffer byteBuffer) {
        int iMin = Math.min(byteBuf.readableBytes(), byteBuffer.remaining());
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.limit(iMin);
        byteBuf.readBytes(byteBufferSlice);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            destroy();
        } finally {
            super.channelInactive(channelHandlerContext);
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (this.destroyed) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (byteBuf.isReadable()) {
            try {
                BrotliDecoder$State brotliDecoder$StateDecompress = decompress(byteBuf, list, channelHandlerContext.alloc());
                if (brotliDecoder$StateDecompress == BrotliDecoder$State.DONE) {
                    destroy();
                } else if (brotliDecoder$StateDecompress == BrotliDecoder$State.ERROR) {
                    throw new DecompressionException("Brotli stream corrupted");
                }
            } catch (Exception e) {
                destroy();
                throw e;
            }
        }
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.decoder = new DecoderJNI$Wrapper(this.inputBufferSize);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            destroy();
        } finally {
            super.handlerRemoved0(channelHandlerContext);
        }
    }

    public BrotliDecoder() {
        this(8192);
    }
}
