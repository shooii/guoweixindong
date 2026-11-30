package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.BrotliEncoderChannel;
import com.aayushatharva.brotli4j.encoder.Encoder$Parameters;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class BrotliEncoder$Writer implements WritableByteChannel {
    private final BrotliEncoderChannel brotliEncoderChannel;
    private final ChannelHandlerContext ctx;
    private boolean isClosed;
    private ByteBuf writableBuffer;

    private BrotliEncoder$Writer(Encoder$Parameters encoder$Parameters, ChannelHandlerContext channelHandlerContext) throws IOException {
        this.brotliEncoderChannel = new BrotliEncoderChannel(this, encoder$Parameters);
        this.ctx = channelHandlerContext;
    }

    public static /* synthetic */ void access$100(BrotliEncoder$Writer brotliEncoder$Writer, ByteBuf byteBuf, boolean z) throws Exception {
        brotliEncoder$Writer.encode(byteBuf, z);
    }

    public static /* synthetic */ ByteBuf access$200(BrotliEncoder$Writer brotliEncoder$Writer) {
        return brotliEncoder$Writer.writableBuffer;
    }

    private void allocate(boolean z) {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (z) {
            this.writableBuffer = channelHandlerContext.alloc().ioBuffer();
        } else {
            this.writableBuffer = channelHandlerContext.alloc().buffer();
        }
    }

    private void encode(ByteBuf byteBuf, boolean z) throws Exception {
        try {
            allocate(z);
            this.brotliEncoderChannel.write(byteBuf.nioBuffer());
            BrotliEncoder.access$300().invoke(this.brotliEncoderChannel, null);
        } catch (Exception e) {
            ReferenceCountUtil.release(byteBuf);
            throw e;
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.ctx.executor().execute(new BrotliEncoder$Writer$1(this, this.ctx.newPromise()));
    }

    public void finish(ChannelPromise channelPromise) throws IOException {
        if (this.isClosed) {
            return;
        }
        allocate(true);
        try {
            this.brotliEncoderChannel.close();
            this.isClosed = true;
            this.ctx.writeAndFlush(this.writableBuffer, channelPromise);
        } catch (Exception e) {
            channelPromise.setFailure(e);
            ReferenceCountUtil.release(this.writableBuffer);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.isClosed;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (isOpen()) {
            return this.writableBuffer.writeBytes(byteBuffer).readableBytes();
        }
        throw new ClosedChannelException();
    }

    public /* synthetic */ BrotliEncoder$Writer(Encoder$Parameters encoder$Parameters, ChannelHandlerContext channelHandlerContext, BrotliEncoder$1 brotliEncoder$1) throws IOException {
        this(encoder$Parameters, channelHandlerContext);
    }
}
