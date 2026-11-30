package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.unix.DatagramSocketAddress;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.Errors$NativeIoException;
import io.netty.util.UncheckedBooleanSupplier;
import java.net.InetSocketAddress;
import java.net.PortUnreachableException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KQueueDatagramChannel$KQueueDatagramChannelUnsafe extends AbstractKQueueChannel$AbstractKQueueUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ KQueueDatagramChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KQueueDatagramChannel$KQueueDatagramChannelUnsafe(KQueueDatagramChannel kQueueDatagramChannel) {
        super(kQueueDatagramChannel);
        this.this$0 = kQueueDatagramChannel;
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe
    public void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        ByteBuf byteBufAllocate;
        DatagramPacket datagramPacket;
        DatagramSocketAddress datagramSocketAddressRecvFrom;
        KQueueDatagramChannelConfig kQueueDatagramChannelConfigConfig = this.this$0.config();
        if (this.this$0.shouldBreakReadReady(kQueueDatagramChannelConfigConfig)) {
            clearReadFilter0();
            return;
        }
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        ByteBufAllocator allocator = kQueueDatagramChannelConfigConfig.getAllocator();
        kQueueRecvByteAllocatorHandle.reset(kQueueDatagramChannelConfigConfig);
        readReadyBefore();
        Throwable th = null;
        try {
            boolean zIsConnected = this.this$0.isConnected();
            do {
                byteBufAllocate = kQueueRecvByteAllocatorHandle.allocate(allocator);
                try {
                    kQueueRecvByteAllocatorHandle.attemptedBytesRead(byteBufAllocate.writableBytes());
                    if (zIsConnected) {
                        try {
                            kQueueRecvByteAllocatorHandle.lastBytesRead(this.this$0.doReadBytes(byteBufAllocate));
                            if (kQueueRecvByteAllocatorHandle.lastBytesRead() <= 0) {
                                byteBufAllocate.release();
                                break;
                            }
                            datagramPacket = new DatagramPacket(byteBufAllocate, (InetSocketAddress) localAddress(), (InetSocketAddress) remoteAddress());
                            kQueueRecvByteAllocatorHandle.incMessagesRead(1);
                            this.readPending = false;
                            channelPipelinePipeline.fireChannelRead(datagramPacket);
                        } catch (Errors$NativeIoException e) {
                            if (e.expectedErr() != Errors.ERROR_ECONNREFUSED_NEGATIVE) {
                                throw e;
                            }
                            PortUnreachableException portUnreachableException = new PortUnreachableException(e.getMessage());
                            portUnreachableException.initCause(e);
                            throw portUnreachableException;
                        }
                    } else {
                        if (byteBufAllocate.hasMemoryAddress()) {
                            datagramSocketAddressRecvFrom = this.this$0.socket.recvFromAddress(byteBufAllocate.memoryAddress(), byteBufAllocate.writerIndex(), byteBufAllocate.capacity());
                        } else {
                            ByteBuffer byteBufferInternalNioBuffer = byteBufAllocate.internalNioBuffer(byteBufAllocate.writerIndex(), byteBufAllocate.writableBytes());
                            datagramSocketAddressRecvFrom = this.this$0.socket.recvFrom(byteBufferInternalNioBuffer, byteBufferInternalNioBuffer.position(), byteBufferInternalNioBuffer.limit());
                        }
                        if (datagramSocketAddressRecvFrom == null) {
                            kQueueRecvByteAllocatorHandle.lastBytesRead(-1);
                            byteBufAllocate.release();
                            break;
                        }
                        InetSocketAddress inetSocketAddressLocalAddress = datagramSocketAddressRecvFrom.localAddress();
                        if (inetSocketAddressLocalAddress == null) {
                            inetSocketAddressLocalAddress = (InetSocketAddress) localAddress();
                        }
                        kQueueRecvByteAllocatorHandle.lastBytesRead(datagramSocketAddressRecvFrom.receivedAmount());
                        byteBufAllocate.writerIndex(byteBufAllocate.writerIndex() + kQueueRecvByteAllocatorHandle.lastBytesRead());
                        datagramPacket = new DatagramPacket(byteBufAllocate, inetSocketAddressLocalAddress, datagramSocketAddressRecvFrom);
                        kQueueRecvByteAllocatorHandle.incMessagesRead(1);
                        this.readPending = false;
                        channelPipelinePipeline.fireChannelRead(datagramPacket);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    if (byteBufAllocate != null) {
                        try {
                            byteBufAllocate.release();
                        } finally {
                            readReadyFinally(kQueueDatagramChannelConfigConfig);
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
