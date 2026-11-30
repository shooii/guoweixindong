package io.netty.channel.epoll;

import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractEpollServerChannel$EpollServerSocketUnsafe extends AbstractEpollChannel$AbstractEpollUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final byte[] acceptedAddress;
    final /* synthetic */ AbstractEpollServerChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollServerChannel$EpollServerSocketUnsafe(AbstractEpollServerChannel abstractEpollServerChannel) {
        super(abstractEpollServerChannel);
        this.this$0 = abstractEpollServerChannel;
        this.acceptedAddress = new byte[26];
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe, io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        channelPromise.setFailure(new UnsupportedOperationException());
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public void epollInReady() {
        EpollChannelConfig epollChannelConfigMo155config = this.this$0.mo155config();
        if (this.this$0.shouldBreakEpollInReady(epollChannelConfigMo155config)) {
            clearEpollIn0();
            return;
        }
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollChannelConfigMo155config);
        epollRecvByteAllocatorHandleRecvBufAllocHandle.attemptedBytesRead(1);
        epollInBefore();
        do {
            epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(this.this$0.socket.accept(this.acceptedAddress));
            if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() == -1) {
                break;
            }
            epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
            this.readPending = false;
            AbstractEpollServerChannel abstractEpollServerChannel = this.this$0;
            int iLastBytesRead = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead();
            byte[] bArr = this.acceptedAddress;
            channelPipelinePipeline.fireChannelRead(abstractEpollServerChannel.newChildChannel(iLastBytesRead, bArr, 1, bArr[0]));
        } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
        th = null;
        try {
            epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
            if (th != null) {
                channelPipelinePipeline.fireExceptionCaught(th);
            }
        } finally {
            epollInFinally(epollChannelConfigMo155config);
        }
    }
}
