package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueStreamChannel$KQueueStreamUnsafe extends AbstractKQueueChannel$AbstractKQueueUnsafe {
    final /* synthetic */ AbstractKQueueStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractKQueueStreamChannel$KQueueStreamUnsafe(AbstractKQueueStreamChannel abstractKQueueStreamChannel) {
        super(abstractKQueueStreamChannel);
        this.this$0 = abstractKQueueStreamChannel;
    }

    private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z, KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        if (byteBuf != null) {
            if (byteBuf.isReadable()) {
                this.readPending = false;
                channelPipeline.fireChannelRead(byteBuf);
            } else {
                byteBuf.release();
            }
        }
        if (failConnectPromise(th)) {
            return;
        }
        kQueueRecvByteAllocatorHandle.readComplete();
        channelPipeline.fireChannelReadComplete();
        channelPipeline.fireExceptionCaught(th);
        if (z || (th instanceof OutOfMemoryError) || (th instanceof IOException)) {
            shutdownInput(false);
        }
    }

    @Override // io.netty.channel.AbstractChannel$AbstractUnsafe
    public Executor prepareToClose() {
        return super.prepareToClose();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe
    public void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        Throwable th;
        boolean z;
        boolean z2;
        KQueueChannelConfig kQueueChannelConfigMo165config = this.this$0.mo165config();
        if (this.this$0.shouldBreakReadReady(kQueueChannelConfigMo165config)) {
            clearReadFilter0();
            return;
        }
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = kQueueChannelConfigMo165config.getAllocator();
        kQueueRecvByteAllocatorHandle.reset(kQueueChannelConfigMo165config);
        readReadyBefore();
        while (true) {
            ByteBuf byteBuf = null;
            try {
                ByteBuf byteBufAllocate = kQueueRecvByteAllocatorHandle.allocate(allocator);
                try {
                    kQueueRecvByteAllocatorHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                    if (kQueueRecvByteAllocatorHandle.lastBytesRead() > 0) {
                        kQueueRecvByteAllocatorHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(byteBufAllocate);
                        if (!this.this$0.shouldBreakReadReady(kQueueChannelConfigMo165config) && kQueueRecvByteAllocatorHandle.continueReading()) {
                        }
                        z2 = false;
                        break;
                    }
                    byteBufAllocate.release();
                    z2 = kQueueRecvByteAllocatorHandle.lastBytesRead() < 0;
                    if (!z2) {
                        break;
                    }
                    try {
                        this.readPending = false;
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        z = z2;
                        try {
                            handleReadException(channelPipelinePipeline, byteBuf, th, z, kQueueRecvByteAllocatorHandle);
                            return;
                        } finally {
                            readReadyFinally(kQueueChannelConfigMo165config);
                        }
                    }
                } catch (Throwable th3) {
                    z = false;
                    byteBuf = byteBufAllocate;
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
        kQueueRecvByteAllocatorHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        if (z2) {
            shutdownInput(false);
        }
        readReadyFinally(kQueueChannelConfigMo165config);
    }
}
