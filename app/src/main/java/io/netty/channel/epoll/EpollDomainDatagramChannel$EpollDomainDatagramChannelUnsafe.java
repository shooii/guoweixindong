package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.DomainDatagramPacket;
import io.netty.channel.unix.DomainDatagramSocketAddress;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.util.UncheckedBooleanSupplier;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EpollDomainDatagramChannel$EpollDomainDatagramChannelUnsafe extends AbstractEpollChannel$AbstractEpollUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ EpollDomainDatagramChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpollDomainDatagramChannel$EpollDomainDatagramChannelUnsafe(EpollDomainDatagramChannel epollDomainDatagramChannel) {
        super(epollDomainDatagramChannel);
        this.this$0 = epollDomainDatagramChannel;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe
    public void epollInReady() {
        ByteBuf byteBufAllocate;
        DomainDatagramSocketAddress domainDatagramSocketAddressRecvFromDomainSocket;
        DomainDatagramPacket domainDatagramPacket;
        EpollDomainDatagramChannelConfig epollDomainDatagramChannelConfigConfig = this.this$0.config();
        if (this.this$0.shouldBreakEpollInReady(epollDomainDatagramChannelConfigConfig)) {
            clearEpollIn0();
            return;
        }
        EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = epollDomainDatagramChannelConfigConfig.getAllocator();
        epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollDomainDatagramChannelConfigConfig);
        epollInBefore();
        Throwable th = null;
        try {
            boolean zIsConnected = this.this$0.isConnected();
            do {
                byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
                try {
                    epollRecvByteAllocatorHandleRecvBufAllocHandle.attemptedBytesRead(byteBufAllocate.writableBytes());
                    if (zIsConnected) {
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                        if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() <= 0) {
                            byteBufAllocate.release();
                            break;
                        }
                        domainDatagramPacket = new DomainDatagramPacket(byteBufAllocate, (DomainSocketAddress) localAddress(), (DomainSocketAddress) remoteAddress());
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(domainDatagramPacket);
                    } else {
                        if (byteBufAllocate.hasMemoryAddress()) {
                            domainDatagramSocketAddressRecvFromDomainSocket = this.this$0.socket.recvFromAddressDomainSocket(byteBufAllocate.memoryAddress(), byteBufAllocate.writerIndex(), byteBufAllocate.capacity());
                        } else {
                            ByteBuffer byteBufferInternalNioBuffer = byteBufAllocate.internalNioBuffer(byteBufAllocate.writerIndex(), byteBufAllocate.writableBytes());
                            domainDatagramSocketAddressRecvFromDomainSocket = this.this$0.socket.recvFromDomainSocket(byteBufferInternalNioBuffer, byteBufferInternalNioBuffer.position(), byteBufferInternalNioBuffer.limit());
                        }
                        if (domainDatagramSocketAddressRecvFromDomainSocket == null) {
                            epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(-1);
                            byteBufAllocate.release();
                            break;
                        }
                        DomainSocketAddress domainSocketAddressLocalAddress = domainDatagramSocketAddressRecvFromDomainSocket.localAddress();
                        if (domainSocketAddressLocalAddress == null) {
                            domainSocketAddressLocalAddress = (DomainSocketAddress) localAddress();
                        }
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(domainDatagramSocketAddressRecvFromDomainSocket.receivedAmount());
                        byteBufAllocate.writerIndex(byteBufAllocate.writerIndex() + epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead());
                        domainDatagramPacket = new DomainDatagramPacket(byteBufAllocate, domainSocketAddressLocalAddress, domainDatagramSocketAddressRecvFromDomainSocket);
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(domainDatagramPacket);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    if (byteBufAllocate != null) {
                        try {
                            byteBufAllocate.release();
                        } finally {
                            epollInFinally(epollDomainDatagramChannelConfigConfig);
                        }
                    }
                }
            } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading(UncheckedBooleanSupplier.TRUE_SUPPLIER));
        } catch (Throwable th3) {
            th = th3;
            byteBufAllocate = null;
        }
        epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        if (th != null) {
            channelPipelinePipeline.fireExceptionCaught(th);
        }
    }
}
