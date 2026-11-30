package io.netty.channel.nio;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractNioByteChannel$NioByteUnsafe extends AbstractNioChannel$AbstractNioUnsafe {
    final /* synthetic */ AbstractNioByteChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractNioByteChannel$NioByteUnsafe(AbstractNioByteChannel abstractNioByteChannel) {
        super(abstractNioByteChannel);
        this.this$0 = abstractNioByteChannel;
    }

    private void closeOnRead(ChannelPipeline channelPipeline) {
        boolean zIsInputShutdown0 = this.this$0.isInputShutdown0();
        AbstractNioByteChannel abstractNioByteChannel = this.this$0;
        if (zIsInputShutdown0) {
            if (AbstractNioByteChannel.access$100(abstractNioByteChannel)) {
                return;
            }
            AbstractNioByteChannel.access$102(this.this$0, true);
            channelPipeline.fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
            return;
        }
        if (!AbstractNioByteChannel.access$000(abstractNioByteChannel.config())) {
            close(voidPromise());
        } else {
            this.this$0.shutdownInput();
            channelPipeline.fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
        }
    }

    private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z, RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) {
        if (byteBuf != null) {
            if (byteBuf.isReadable()) {
                this.this$0.readPending = false;
                channelPipeline.fireChannelRead(byteBuf);
            } else {
                byteBuf.release();
            }
        }
        recvByteBufAllocator$Handle.readComplete();
        channelPipeline.fireChannelReadComplete();
        channelPipeline.fireExceptionCaught(th);
        if (z || (th instanceof OutOfMemoryError) || (th instanceof IOException)) {
            closeOnRead(channelPipeline);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:44:0x0095 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.channel.nio.AbstractNioChannel$NioUnsafe
    public final void read() {
        boolean z;
        Throwable th;
        boolean z2;
        boolean z3;
        boolean zIsAutoRead;
        ChannelConfig channelConfigConfig = this.this$0.config();
        boolean zShouldBreakReadReady = this.this$0.shouldBreakReadReady(channelConfigConfig);
        AbstractNioByteChannel abstractNioByteChannel = this.this$0;
        if (zShouldBreakReadReady) {
            abstractNioByteChannel.clearReadPending();
            return;
        }
        ChannelPipeline channelPipelinePipeline = abstractNioByteChannel.pipeline();
        ByteBufAllocator allocator = channelConfigConfig.getAllocator();
        RecvByteBufAllocator$Handle recvByteBufAllocator$HandleRecvBufAllocHandle = recvBufAllocHandle();
        recvByteBufAllocator$HandleRecvBufAllocHandle.reset(channelConfigConfig);
        do {
            z = false;
            try {
                ByteBuf byteBufAllocate = recvByteBufAllocator$HandleRecvBufAllocHandle.allocate(allocator);
                try {
                    recvByteBufAllocator$HandleRecvBufAllocHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                    if (recvByteBufAllocator$HandleRecvBufAllocHandle.lastBytesRead() <= 0) {
                        byteBufAllocate.release();
                        z2 = recvByteBufAllocator$HandleRecvBufAllocHandle.lastBytesRead() < 0;
                        if (z2) {
                            try {
                                this.this$0.readPending = false;
                            } catch (Throwable th2) {
                                th = th2;
                                byteBufAllocate = null;
                                try {
                                    handleReadException(channelPipelinePipeline, byteBufAllocate, th, z2, recvByteBufAllocator$HandleRecvBufAllocHandle);
                                    if (z3) {
                                        return;
                                    }
                                    if (zIsAutoRead) {
                                        return;
                                    } else {
                                        return;
                                    }
                                } finally {
                                    if (!this.this$0.readPending && !channelConfigConfig.isAutoRead()) {
                                        removeReadOp();
                                    }
                                }
                            }
                        }
                        z = z2;
                        break;
                    }
                    recvByteBufAllocator$HandleRecvBufAllocHandle.incMessagesRead(1);
                    this.this$0.readPending = false;
                    channelPipelinePipeline.fireChannelRead(byteBufAllocate);
                } catch (Throwable th3) {
                    th = th3;
                    z2 = false;
                    handleReadException(channelPipelinePipeline, byteBufAllocate, th, z2, recvByteBufAllocator$HandleRecvBufAllocHandle);
                    if (z3) {
                        if (zIsAutoRead) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th4) {
                th = th4;
                z2 = z;
            }
        } while (recvByteBufAllocator$HandleRecvBufAllocHandle.continueReading());
        recvByteBufAllocator$HandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        if (z) {
            closeOnRead(channelPipelinePipeline);
        }
        if (this.this$0.readPending || channelConfigConfig.isAutoRead()) {
            return;
        }
        removeReadOp();
    }
}
