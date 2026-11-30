package io.netty.channel.epoll;

import defpackage.nv3;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.FileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EpollDomainSocketChannel$EpollDomainUnsafe extends AbstractEpollStreamChannel$EpollStreamUnsafe {
    final /* synthetic */ EpollDomainSocketChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EpollDomainSocketChannel$EpollDomainUnsafe(EpollDomainSocketChannel epollDomainSocketChannel) {
        super(epollDomainSocketChannel);
        this.this$0 = epollDomainSocketChannel;
    }

    private void epollInReadFd() {
        if (this.this$0.socket.isInputShutdown()) {
            clearEpollIn0();
            return;
        }
        EpollDomainSocketChannelConfig epollDomainSocketChannelConfigConfig = this.this$0.config();
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollDomainSocketChannelConfigConfig);
        epollInBefore();
        do {
            try {
                epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(this.this$0.socket.recvFd());
                int iLastBytesRead = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead();
                if (iLastBytesRead == -1) {
                    close(voidPromise());
                    epollInFinally(epollDomainSocketChannelConfigConfig);
                    return;
                } else {
                    if (iLastBytesRead == 0) {
                        break;
                    }
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                    this.readPending = false;
                    channelPipelinePipeline.fireChannelRead(new FileDescriptor(epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead()));
                }
            } catch (Throwable th) {
                try {
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
                    channelPipelinePipeline.fireChannelReadComplete();
                    channelPipelinePipeline.fireExceptionCaught(th);
                    return;
                } finally {
                    epollInFinally(epollDomainSocketChannelConfigConfig);
                }
            }
        } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
        epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        epollInFinally(epollDomainSocketChannelConfigConfig);
    }

    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public void epollInReady() {
        int i = EpollDomainSocketChannel$1.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode[this.this$0.config().getReadMode().ordinal()];
        if (i == 1) {
            super.epollInReady();
        } else if (i == 2) {
            epollInReadFd();
        } else {
            nv3.a();
        }
    }

    public /* synthetic */ EpollDomainSocketChannel$EpollDomainUnsafe(EpollDomainSocketChannel epollDomainSocketChannel, EpollDomainSocketChannel$1 epollDomainSocketChannel$1) {
        this(epollDomainSocketChannel);
    }
}
