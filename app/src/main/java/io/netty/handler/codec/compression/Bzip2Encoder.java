package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.concurrent.EventExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Bzip2Encoder extends MessageToByteEncoder<ByteBuf> {
    private Bzip2BlockCompressor blockCompressor;
    private volatile ChannelHandlerContext ctx;
    private Bzip2Encoder$State currentState;
    private volatile boolean finished;
    private final int streamBlockSize;
    private int streamCRC;
    private final Bzip2BitWriter writer;

    public Bzip2Encoder(int i) {
        this.currentState = Bzip2Encoder$State.INIT;
        this.writer = new Bzip2BitWriter();
        if (i < 1 || i > 9) {
            ym5.a("blockSizeMultiplier: ", i, " (expected: 1-9)");
            throw null;
        }
        this.streamBlockSize = i * 100000;
    }

    public static /* synthetic */ ChannelHandlerContext access$000(Bzip2Encoder bzip2Encoder) {
        return bzip2Encoder.ctx();
    }

    public static /* synthetic */ ChannelFuture access$100(Bzip2Encoder bzip2Encoder, ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        return bzip2Encoder.finishEncode(channelHandlerContext, channelPromise);
    }

    private void closeBlock(ByteBuf byteBuf) {
        Bzip2BlockCompressor bzip2BlockCompressor = this.blockCompressor;
        if (bzip2BlockCompressor.isEmpty()) {
            return;
        }
        bzip2BlockCompressor.close(byteBuf);
        int iCrc = bzip2BlockCompressor.crc();
        int i = this.streamCRC;
        this.streamCRC = iCrc ^ ((i >>> 31) | (i << 1));
    }

    private ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        uk5.a("not added to a pipeline");
        return null;
    }

    private ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (this.finished) {
            channelPromise.setSuccess();
            return channelPromise;
        }
        this.finished = true;
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
        closeBlock(byteBufBuffer);
        int i = this.streamCRC;
        Bzip2BitWriter bzip2BitWriter = this.writer;
        try {
            bzip2BitWriter.writeBits(byteBufBuffer, 24, 1536581L);
            bzip2BitWriter.writeBits(byteBufBuffer, 24, 3690640L);
            bzip2BitWriter.writeInt(byteBufBuffer, i);
            bzip2BitWriter.flush(byteBufBuffer);
            return channelHandlerContext.writeAndFlush(byteBufBuffer, channelPromise);
        } finally {
            this.blockCompressor = null;
        }
    }

    public ChannelFuture close(ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContextCtx = ctx();
        EventExecutor eventExecutorExecutor = channelHandlerContextCtx.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            return finishEncode(channelHandlerContextCtx, channelPromise);
        }
        eventExecutorExecutor.execute(new Bzip2Encoder$1(this, channelPromise));
        return channelPromise;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0008 A[SYNTHETIC] */
    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        Bzip2BlockCompressor bzip2BlockCompressor;
        if (this.finished) {
            byteBuf2.writeBytes(byteBuf);
            return;
        }
        while (true) {
            int i = Bzip2Encoder$2.$SwitchMap$io$netty$handler$codec$compression$Bzip2Encoder$State[this.currentState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            mq5.a();
                            return;
                        }
                    }
                    closeBlock(byteBuf2);
                    this.currentState = Bzip2Encoder$State.INIT_BLOCK;
                }
                if (!byteBuf.isReadable()) {
                    return;
                }
                bzip2BlockCompressor = this.blockCompressor;
                byteBuf.skipBytes(bzip2BlockCompressor.write(byteBuf, byteBuf.readerIndex(), Math.min(byteBuf.readableBytes(), bzip2BlockCompressor.availableSize())));
                if (!bzip2BlockCompressor.isFull()) {
                    this.currentState = Bzip2Encoder$State.CLOSE_BLOCK;
                    closeBlock(byteBuf2);
                    this.currentState = Bzip2Encoder$State.INIT_BLOCK;
                } else if (byteBuf.isReadable()) {
                    return;
                }
            } else {
                byteBuf2.ensureWritable(4);
                byteBuf2.writeMedium(4348520);
                byteBuf2.writeByte((this.streamBlockSize / 100000) + 48);
                this.currentState = Bzip2Encoder$State.INIT_BLOCK;
            }
            this.blockCompressor = new Bzip2BlockCompressor(this.writer, this.streamBlockSize);
            this.currentState = Bzip2Encoder$State.WRITE_DATA;
            if (!byteBuf.isReadable()) {
                return;
            }
            bzip2BlockCompressor = this.blockCompressor;
            byteBuf.skipBytes(bzip2BlockCompressor.write(byteBuf, byteBuf.readerIndex(), Math.min(byteBuf.readableBytes(), bzip2BlockCompressor.availableSize())));
            if (!bzip2BlockCompressor.isFull()) {
                this.currentState = Bzip2Encoder$State.CLOSE_BLOCK;
                closeBlock(byteBuf2);
                this.currentState = Bzip2Encoder$State.INIT_BLOCK;
            } else if (byteBuf.isReadable()) {
                return;
            }
        }
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public boolean isClosed() {
        return this.finished;
    }

    public ChannelFuture close() {
        return close(ctx().newPromise());
    }

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        EncoderUtil.closeAfterFinishEncode(channelHandlerContext, finishEncode(channelHandlerContext, channelHandlerContext.newPromise()), channelPromise);
    }

    public Bzip2Encoder() {
        this(9);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        encode2(channelHandlerContext, byteBuf, byteBuf2);
    }
}
