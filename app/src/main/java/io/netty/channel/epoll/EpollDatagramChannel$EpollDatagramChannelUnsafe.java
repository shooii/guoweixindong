package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.Errors$NativeIoException;
import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EpollDatagramChannel$EpollDatagramChannelUnsafe extends AbstractEpollChannel$AbstractEpollUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ EpollDatagramChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpollDatagramChannel$EpollDatagramChannelUnsafe(EpollDatagramChannel epollDatagramChannel) {
        super(epollDatagramChannel);
        this.this$0 = epollDatagramChannel;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public void epollInReady() {
        int iWritableBytes;
        boolean zAccess$500;
        EpollDatagramChannelConfig epollDatagramChannelConfigConfig = this.this$0.config();
        if (this.this$0.shouldBreakEpollInReady(epollDatagramChannelConfigConfig)) {
            clearEpollIn0();
            return;
        }
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = epollDatagramChannelConfigConfig.getAllocator();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollDatagramChannelConfigConfig);
        epollInBefore();
        try {
            boolean zIsConnected = this.this$0.isConnected();
            do {
                int maxDatagramPayloadSize = this.this$0.config().getMaxDatagramPayloadSize();
                ByteBuf byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
                if (Native.IS_SUPPORTING_RECVMMSG) {
                    iWritableBytes = maxDatagramPayloadSize == 0 ? 1 : byteBufAllocate.writableBytes() / maxDatagramPayloadSize;
                } else {
                    iWritableBytes = 0;
                }
                if (iWritableBytes > 1) {
                    EpollDatagramChannel epollDatagramChannel = this.this$0;
                    zAccess$500 = EpollDatagramChannel.access$500(epollDatagramChannel, epollRecvByteAllocatorHandleRecvBufAllocHandle, EpollDatagramChannel.access$200(epollDatagramChannel), byteBufAllocate, maxDatagramPayloadSize, iWritableBytes);
                } else if (zIsConnected) {
                    try {
                        if (epollDatagramChannelConfigConfig.isUdpGro()) {
                            EpollDatagramChannel epollDatagramChannel2 = this.this$0;
                            zAccess$500 = EpollDatagramChannel.access$300(epollDatagramChannel2, epollRecvByteAllocatorHandleRecvBufAllocHandle, EpollDatagramChannel.access$200(epollDatagramChannel2), byteBufAllocate);
                        } else {
                            zAccess$500 = EpollDatagramChannel.access$400(this.this$0, epollRecvByteAllocatorHandleRecvBufAllocHandle, byteBufAllocate, maxDatagramPayloadSize);
                        }
                    } catch (Errors$NativeIoException e) {
                        if (!zIsConnected) {
                            throw e;
                        }
                        throw EpollDatagramChannel.access$600(this.this$0, e);
                    }
                } else {
                    EpollDatagramChannel epollDatagramChannel3 = this.this$0;
                    zAccess$500 = EpollDatagramChannel.access$300(epollDatagramChannel3, epollRecvByteAllocatorHandleRecvBufAllocHandle, EpollDatagramChannel.access$200(epollDatagramChannel3), byteBufAllocate);
                }
                if (!zAccess$500) {
                    break;
                } else {
                    this.readPending = false;
                }
            } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading(UncheckedBooleanSupplier.TRUE_SUPPLIER));
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
            if (th != null) {
                channelPipelinePipeline.fireExceptionCaught(th);
            }
        } finally {
            epollInFinally(epollDatagramChannelConfigConfig);
        }
    }
}
