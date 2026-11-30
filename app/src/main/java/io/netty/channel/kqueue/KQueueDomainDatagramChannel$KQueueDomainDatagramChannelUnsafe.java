package io.netty.channel.kqueue;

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
public final class KQueueDomainDatagramChannel$KQueueDomainDatagramChannelUnsafe extends AbstractKQueueChannel$AbstractKQueueUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ KQueueDomainDatagramChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KQueueDomainDatagramChannel$KQueueDomainDatagramChannelUnsafe(KQueueDomainDatagramChannel kQueueDomainDatagramChannel) {
        super(kQueueDomainDatagramChannel);
        this.this$0 = kQueueDomainDatagramChannel;
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe
    public void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        ByteBuf byteBufAllocate;
        DomainDatagramSocketAddress domainDatagramSocketAddressRecvFromDomainSocket;
        DomainDatagramPacket domainDatagramPacket;
        KQueueDomainDatagramChannelConfig kQueueDomainDatagramChannelConfigConfig = this.this$0.config();
        if (this.this$0.shouldBreakReadReady(kQueueDomainDatagramChannelConfigConfig)) {
            clearReadFilter0();
            return;
        }
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = kQueueDomainDatagramChannelConfigConfig.getAllocator();
        kQueueRecvByteAllocatorHandle.reset(kQueueDomainDatagramChannelConfigConfig);
        readReadyBefore();
        Throwable th = null;
        try {
            boolean zIsConnected = this.this$0.isConnected();
            do {
                byteBufAllocate = kQueueRecvByteAllocatorHandle.allocate(allocator);
                try {
                    kQueueRecvByteAllocatorHandle.attemptedBytesRead(byteBufAllocate.writableBytes());
                    if (zIsConnected) {
                        kQueueRecvByteAllocatorHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                        if (kQueueRecvByteAllocatorHandle.lastBytesRead() <= 0) {
                            byteBufAllocate.release();
                            break;
                        }
                        domainDatagramPacket = new DomainDatagramPacket(byteBufAllocate, (DomainSocketAddress) localAddress(), (DomainSocketAddress) remoteAddress());
                        kQueueRecvByteAllocatorHandle.incMessagesRead(1);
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
                            kQueueRecvByteAllocatorHandle.lastBytesRead(-1);
                            byteBufAllocate.release();
                            break;
                        }
                        DomainSocketAddress domainSocketAddressLocalAddress = domainDatagramSocketAddressRecvFromDomainSocket.localAddress();
                        if (domainSocketAddressLocalAddress == null) {
                            domainSocketAddressLocalAddress = (DomainSocketAddress) localAddress();
                        }
                        kQueueRecvByteAllocatorHandle.lastBytesRead(domainDatagramSocketAddressRecvFromDomainSocket.receivedAmount());
                        byteBufAllocate.writerIndex(byteBufAllocate.writerIndex() + kQueueRecvByteAllocatorHandle.lastBytesRead());
                        domainDatagramPacket = new DomainDatagramPacket(byteBufAllocate, domainSocketAddressLocalAddress, domainDatagramSocketAddressRecvFromDomainSocket);
                        kQueueRecvByteAllocatorHandle.incMessagesRead(1);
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
                            readReadyFinally(kQueueDomainDatagramChannelConfigConfig);
                        }
                    }
                }
            } while (kQueueRecvByteAllocatorHandle.continueReading(UncheckedBooleanSupplier.TRUE_SUPPLIER));
        } catch (Throwable th3) {
            th = th3;
            byteBufAllocate = null;
        }
        kQueueRecvByteAllocatorHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
        if (th != null) {
            channelPipelinePipeline.fireExceptionCaught(th);
        }
    }
}
