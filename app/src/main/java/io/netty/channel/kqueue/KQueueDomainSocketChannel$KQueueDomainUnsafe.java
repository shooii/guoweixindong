package io.netty.channel.kqueue;

import defpackage.nv3;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.FileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KQueueDomainSocketChannel$KQueueDomainUnsafe extends AbstractKQueueStreamChannel$KQueueStreamUnsafe {
    final /* synthetic */ KQueueDomainSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private KQueueDomainSocketChannel$KQueueDomainUnsafe(KQueueDomainSocketChannel kQueueDomainSocketChannel) {
        super(kQueueDomainSocketChannel);
        this.this$0 = kQueueDomainSocketChannel;
    }

    private void readReadyFd() {
        if (this.this$0.socket.isInputShutdown()) {
            super.clearReadFilter0();
            return;
        }
        KQueueDomainSocketChannelConfig kQueueDomainSocketChannelConfigConfig = this.this$0.config();
        KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        kQueueRecvByteAllocatorHandleRecvBufAllocHandle.reset(kQueueDomainSocketChannelConfigConfig);
        readReadyBefore();
        do {
            try {
                int iRecvFd = this.this$0.socket.recvFd();
                if (iRecvFd == -1) {
                    kQueueRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(-1);
                    close(voidPromise());
                    readReadyFinally(kQueueDomainSocketChannelConfigConfig);
                    return;
                } else {
                    if (iRecvFd == 0) {
                        kQueueRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(0);
                        break;
                    }
                    kQueueRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(1);
                    kQueueRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                    this.readPending = false;
                    channelPipelinePipeline.fireChannelRead(new FileDescriptor(iRecvFd));
                }
            } catch (Throwable th) {
                try {
                    kQueueRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
                    channelPipelinePipeline.fireChannelReadComplete();
                    channelPipelinePipeline.fireExceptionCaught(th);
                    return;
                } finally {
                    readReadyFinally(kQueueDomainSocketChannelConfigConfig);
                }
            }
        } while (kQueueRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
        kQueueRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        readReadyFinally(kQueueDomainSocketChannelConfigConfig);
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe
    public void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        int i = KQueueDomainSocketChannel$1.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode[this.this$0.config().getReadMode().ordinal()];
        if (i == 1) {
            super.readReady(kQueueRecvByteAllocatorHandle);
        } else if (i == 2) {
            readReadyFd();
        } else {
            nv3.a();
        }
    }

    public /* synthetic */ KQueueDomainSocketChannel$KQueueDomainUnsafe(KQueueDomainSocketChannel kQueueDomainSocketChannel, KQueueDomainSocketChannel$1 kQueueDomainSocketChannel$1) {
        this(kQueueDomainSocketChannel);
    }
}
