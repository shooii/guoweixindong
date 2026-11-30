package io.netty.handler.pcap;

import defpackage.gx3;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.NetUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PcapWriteHandler extends ChannelDuplexHandler implements Closeable {
    private final boolean captureZeroByte;
    private PcapWriteHandler$ChannelType channelType;
    private InetSocketAddress handlerAddr;
    private InetSocketAddress initiatorAddr;
    private boolean isServerPipeline;
    private final InternalLogger logger;
    private final OutputStream outputStream;
    private PcapWriter pCapWriter;
    private int receiveSegmentNumber;
    private int sendSegmentNumber;
    private final boolean sharedOutputStream;
    private final AtomicReference<State> state;
    private final boolean writePcapGlobalHeader;

    private PcapWriteHandler(PcapWriteHandler$Builder pcapWriteHandler$Builder, OutputStream outputStream) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1;
        this.receiveSegmentNumber = 1;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = outputStream;
        this.captureZeroByte = PcapWriteHandler$Builder.access$000(pcapWriteHandler$Builder);
        this.sharedOutputStream = PcapWriteHandler$Builder.access$100(pcapWriteHandler$Builder);
        this.writePcapGlobalHeader = PcapWriteHandler$Builder.access$200(pcapWriteHandler$Builder);
        this.channelType = PcapWriteHandler$Builder.access$300(pcapWriteHandler$Builder);
        this.handlerAddr = PcapWriteHandler$Builder.access$400(pcapWriteHandler$Builder);
        this.initiatorAddr = PcapWriteHandler$Builder.access$500(pcapWriteHandler$Builder);
        this.isServerPipeline = PcapWriteHandler$Builder.access$600(pcapWriteHandler$Builder);
    }

    public static PcapWriteHandler$Builder builder() {
        return new PcapWriteHandler$Builder(null);
    }

    private void completeTCPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer2 = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer3 = byteBufAllocator.buffer();
        try {
            try {
                if (!(inetSocketAddress.getAddress() instanceof Inet4Address) || !(inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                    if ((inetSocketAddress.getAddress() instanceof Inet6Address) && (inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                        IPPacket.writeTCPv6(byteBufBuffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                        EthernetPacket.writeIPv6(byteBufBuffer2, byteBufBuffer);
                    } else {
                        this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                    }
                }
                IPPacket.writeTCPv4(byteBufBuffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(byteBufBuffer2, byteBufBuffer);
                this.pCapWriter.writePacket(byteBufBuffer3, byteBufBuffer2);
            } catch (IOException e) {
                this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e);
                channelHandlerContext.fireExceptionCaught(e);
            }
        } finally {
            byteBufBuffer.release();
            byteBufBuffer2.release();
            byteBufBuffer3.release();
        }
    }

    private void completeUDPWrite(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ByteBuf byteBuf, ByteBufAllocator byteBufAllocator, ChannelHandlerContext channelHandlerContext) {
        ByteBuf byteBufBuffer = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer2 = byteBufAllocator.buffer();
        ByteBuf byteBufBuffer3 = byteBufAllocator.buffer();
        try {
            try {
                if (!(inetSocketAddress.getAddress() instanceof Inet4Address) || !(inetSocketAddress2.getAddress() instanceof Inet4Address)) {
                    if ((inetSocketAddress.getAddress() instanceof Inet6Address) && (inetSocketAddress2.getAddress() instanceof Inet6Address)) {
                        IPPacket.writeUDPv6(byteBufBuffer, byteBuf, inetSocketAddress.getAddress().getAddress(), inetSocketAddress2.getAddress().getAddress());
                        EthernetPacket.writeIPv6(byteBufBuffer2, byteBufBuffer);
                    } else {
                        this.logger.error("Source and Destination IP Address versions are not same. Source Address: {}, Destination Address: {}", inetSocketAddress.getAddress(), inetSocketAddress2.getAddress());
                    }
                }
                IPPacket.writeUDPv4(byteBufBuffer, byteBuf, NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress.getAddress()), NetUtil.ipv4AddressToInt((Inet4Address) inetSocketAddress2.getAddress()));
                EthernetPacket.writeIPv4(byteBufBuffer2, byteBufBuffer);
                this.pCapWriter.writePacket(byteBufBuffer3, byteBufBuffer2);
            } catch (IOException e) {
                this.logger.error("Caught Exception While Writing Packet into Pcap", (Throwable) e);
                channelHandlerContext.fireExceptionCaught(e);
            }
        } finally {
            byteBufBuffer.release();
            byteBufBuffer2.release();
            byteBufBuffer3.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r8v3 */
    private void handleTCP(ChannelHandlerContext channelHandlerContext, Object obj, boolean z) throws Throwable {
        ?? r8;
        InetSocketAddress inetSocketAddress;
        InetSocketAddress inetSocketAddress2;
        ReferenceCounted referenceCounted;
        ?? r7;
        InetSocketAddress inetSocketAddress3;
        InetSocketAddress inetSocketAddress4;
        InetSocketAddress inetSocketAddress5;
        if (!(obj instanceof ByteBuf)) {
            this.logger.debug("Discarding Pcap Write for TCP Object: {}", obj);
            return;
        }
        ByteBuf byteBuf = (ByteBuf) obj;
        if (byteBuf.readableBytes() == 0 && !this.captureZeroByte) {
            this.logger.debug("Discarding Zero Byte TCP Packet. isWriteOperation {}", Boolean.valueOf(z));
            return;
        }
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        ByteBuf byteBufDuplicate = byteBuf.duplicate();
        ReferenceCounted referenceCountedBuffer = byteBufAllocatorAlloc.buffer();
        int i = byteBufDuplicate.readableBytes();
        boolean z2 = this.isServerPipeline;
        try {
            try {
                try {
                    try {
                        if (z) {
                            if (z2) {
                                inetSocketAddress4 = this.handlerAddr;
                                inetSocketAddress5 = this.initiatorAddr;
                            } else {
                                inetSocketAddress4 = this.initiatorAddr;
                                inetSocketAddress5 = this.handlerAddr;
                            }
                            int i2 = this.sendSegmentNumber;
                            int i3 = this.receiveSegmentNumber;
                            int port = inetSocketAddress4.getPort();
                            int port2 = inetSocketAddress5.getPort();
                            TCPPacket$TCPFlag tCPPacket$TCPFlag = TCPPacket$TCPFlag.ACK;
                            TCPPacket.writePacket(referenceCountedBuffer, byteBufDuplicate, i2, i3, port, port2, tCPPacket$TCPFlag);
                            completeTCPWrite(inetSocketAddress4, inetSocketAddress5, referenceCountedBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                            InetSocketAddress inetSocketAddress6 = inetSocketAddress4;
                            InetSocketAddress inetSocketAddress7 = inetSocketAddress5;
                            logTCP(true, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress6, inetSocketAddress7, false);
                            int i4 = this.sendSegmentNumber + i;
                            this.sendSegmentNumber = i4;
                            TCPPacket.writePacket(referenceCountedBuffer, null, this.receiveSegmentNumber, i4, inetSocketAddress7.getPort(), inetSocketAddress6.getPort(), tCPPacket$TCPFlag);
                            completeTCPWrite(inetSocketAddress7, inetSocketAddress6, referenceCountedBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                            referenceCounted = referenceCountedBuffer;
                            r7 = 1;
                            inetSocketAddress3 = inetSocketAddress7;
                            logTCP(true, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress3, inetSocketAddress6, true);
                        } else {
                            if (z2) {
                                inetSocketAddress = this.initiatorAddr;
                                inetSocketAddress2 = this.handlerAddr;
                            } else {
                                inetSocketAddress = this.handlerAddr;
                                inetSocketAddress2 = this.initiatorAddr;
                            }
                            int i5 = this.receiveSegmentNumber;
                            int i6 = this.sendSegmentNumber;
                            int port3 = inetSocketAddress.getPort();
                            int port4 = inetSocketAddress2.getPort();
                            TCPPacket$TCPFlag tCPPacket$TCPFlag2 = TCPPacket$TCPFlag.ACK;
                            TCPPacket.writePacket(referenceCountedBuffer, byteBufDuplicate, i5, i6, port3, port4, tCPPacket$TCPFlag2);
                            completeTCPWrite(inetSocketAddress, inetSocketAddress2, referenceCountedBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                            InetSocketAddress inetSocketAddress8 = inetSocketAddress;
                            InetSocketAddress inetSocketAddress9 = inetSocketAddress2;
                            logTCP(false, i, this.receiveSegmentNumber, this.sendSegmentNumber, inetSocketAddress8, inetSocketAddress9, false);
                            int i7 = this.receiveSegmentNumber + i;
                            this.receiveSegmentNumber = i7;
                            TCPPacket.writePacket(referenceCountedBuffer, null, this.sendSegmentNumber, i7, inetSocketAddress9.getPort(), inetSocketAddress8.getPort(), tCPPacket$TCPFlag2);
                            completeTCPWrite(inetSocketAddress9, inetSocketAddress8, referenceCountedBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                            referenceCounted = referenceCountedBuffer;
                            r7 = 1;
                            inetSocketAddress3 = inetSocketAddress9;
                            logTCP(false, i, this.sendSegmentNumber, this.receiveSegmentNumber, inetSocketAddress3, inetSocketAddress8, true);
                        }
                        referenceCounted.release();
                    } catch (Throwable th) {
                        th = th;
                        r8 = inetSocketAddress3;
                        r8.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r8.release();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r8 = referenceCountedBuffer;
                r8.release();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r8 = r7;
            r8.release();
            throw th;
        }
    }

    private void handleUDP(ChannelHandlerContext channelHandlerContext, Object obj) {
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
        try {
            if (obj instanceof DatagramPacket) {
                if (((ByteBuf) ((DatagramPacket) obj).content()).readableBytes() == 0 && !this.captureZeroByte) {
                    this.logger.debug("Discarding Zero Byte UDP Packet");
                    return;
                }
                DatagramPacket datagramPacketDuplicate = ((DatagramPacket) obj).duplicate();
                InetSocketAddress inetSocketAddress = (InetSocketAddress) datagramPacketDuplicate.sender();
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) datagramPacketDuplicate.recipient();
                if (inetSocketAddress == null) {
                    inetSocketAddress = (InetSocketAddress) channelHandlerContext.channel().localAddress();
                }
                InetSocketAddress inetSocketAddress3 = inetSocketAddress;
                this.logger.debug("Writing UDP Data of {} Bytes, Src Addr {}, Dst Addr {}", Integer.valueOf(((ByteBuf) datagramPacketDuplicate.content()).readableBytes()), inetSocketAddress3, inetSocketAddress2);
                UDPPacket.writePacket(byteBufBuffer, (ByteBuf) datagramPacketDuplicate.content(), inetSocketAddress3.getPort(), inetSocketAddress2.getPort());
                completeUDPWrite(inetSocketAddress3, inetSocketAddress2, byteBufBuffer, channelHandlerContext.alloc(), channelHandlerContext);
            } else if (!(obj instanceof ByteBuf) || ((channelHandlerContext.channel() instanceof DatagramChannel) && !channelHandlerContext.channel().isConnected())) {
                this.logger.debug("Discarding Pcap Write for UDP Object: {}", obj);
            } else {
                if (((ByteBuf) obj).readableBytes() == 0 && !this.captureZeroByte) {
                    this.logger.debug("Discarding Zero Byte UDP Packet");
                    return;
                }
                ByteBuf byteBufDuplicate = ((ByteBuf) obj).duplicate();
                this.logger.debug("Writing UDP Data of {} Bytes, Src Addr {}, Dst Addr {}", Integer.valueOf(byteBufDuplicate.readableBytes()), this.initiatorAddr, this.handlerAddr);
                UDPPacket.writePacket(byteBufBuffer, byteBufDuplicate, this.initiatorAddr.getPort(), this.handlerAddr.getPort());
                completeUDPWrite(this.initiatorAddr, this.handlerAddr, byteBufBuffer, channelHandlerContext.alloc(), channelHandlerContext);
            }
        } finally {
            byteBufBuffer.release();
        }
    }

    private void initializeIfNecessary(ChannelHandlerContext channelHandlerContext) throws Exception {
        PcapWriteHandler pcapWriteHandler;
        ByteBuf byteBuf;
        if (this.state.get() != State.INIT) {
            return;
        }
        this.pCapWriter = new PcapWriter(this);
        if (this.channelType == null) {
            if (channelHandlerContext.channel() instanceof SocketChannel) {
                this.channelType = PcapWriteHandler$ChannelType.TCP;
                if (channelHandlerContext.channel().parent() instanceof ServerSocketChannel) {
                    this.isServerPipeline = true;
                    this.initiatorAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                    this.handlerAddr = (InetSocketAddress) channelHandlerContext.channel().localAddress();
                } else {
                    this.isServerPipeline = false;
                    this.initiatorAddr = (InetSocketAddress) channelHandlerContext.channel().localAddress();
                    this.handlerAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                }
            } else if (channelHandlerContext.channel() instanceof DatagramChannel) {
                this.channelType = PcapWriteHandler$ChannelType.UDP;
                if (channelHandlerContext.channel().isConnected()) {
                    this.initiatorAddr = (InetSocketAddress) channelHandlerContext.channel().localAddress();
                    this.handlerAddr = (InetSocketAddress) channelHandlerContext.channel().remoteAddress();
                }
            }
        }
        if (this.channelType == PcapWriteHandler$ChannelType.TCP) {
            this.logger.debug("Initiating Fake TCP 3-Way Handshake");
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
            try {
                int port = this.initiatorAddr.getPort();
                int port2 = this.handlerAddr.getPort();
                TCPPacket$TCPFlag tCPPacket$TCPFlag = TCPPacket$TCPFlag.SYN;
                TCPPacket.writePacket(byteBufBuffer, null, 0, 0, port, port2, tCPPacket$TCPFlag);
                byteBuf = byteBufBuffer;
                try {
                    completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    int port3 = this.handlerAddr.getPort();
                    int port4 = this.initiatorAddr.getPort();
                    TCPPacket$TCPFlag tCPPacket$TCPFlag2 = TCPPacket$TCPFlag.ACK;
                    TCPPacket.writePacket(byteBuf, null, 0, 1, port3, port4, tCPPacket$TCPFlag, tCPPacket$TCPFlag2);
                    completeTCPWrite(this.handlerAddr, this.initiatorAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    byteBufBuffer = byteBuf;
                    TCPPacket.writePacket(byteBufBuffer, null, 1, 1, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), tCPPacket$TCPFlag2);
                    byteBuf = byteBufBuffer;
                    pcapWriteHandler = this;
                    pcapWriteHandler.completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext);
                    byteBuf.release();
                    pcapWriteHandler.logger.debug("Finished Fake TCP 3-Way Handshake");
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    byteBuf.release();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteBuf = byteBufBuffer;
            }
        } else {
            pcapWriteHandler = this;
        }
        pcapWriteHandler.state.set(State.WRITING);
    }

    private void logDiscard() {
        this.logger.warn("Discarding pcap write because channel type is unknown. The channel this handler is registered on is not a SocketChannel or DatagramChannel, so the inference does not work. Please call forceTcpChannel or forceUdpChannel before registering the handler.");
    }

    private void logTCP(boolean z, int i, int i2, int i3, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z2) {
        if (this.logger.isDebugEnabled()) {
            InternalLogger internalLogger = this.logger;
            if (z2) {
                internalLogger.debug("Writing TCP ACK, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3), inetSocketAddress2, inetSocketAddress);
            } else {
                internalLogger.debug("Writing TCP Data of {} Bytes, isWriteOperation {}, Segment Number {}, Ack Number {}, Src Addr {}, Dst Addr {}", Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3), inetSocketAddress, inetSocketAddress2);
            }
        }
    }

    public static void writeGlobalHeader(OutputStream outputStream) throws IOException {
        PcapHeaders.writeGlobalHeader(outputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        initializeIfNecessary(channelHandlerContext);
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelActive(channelHandlerContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            PcapWriteHandler$ChannelType pcapWriteHandler$ChannelType = this.channelType;
            if (pcapWriteHandler$ChannelType == PcapWriteHandler$ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, false);
            } else if (pcapWriteHandler$ChannelType == PcapWriteHandler$ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj);
            } else {
                logDiscard();
            }
        }
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelRead(channelHandlerContext, obj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.state.get() == State.CLOSED) {
            this.logger.debug("PcapWriterHandler is already closed");
            return;
        }
        markClosed();
        this.pCapWriter.close();
        this.logger.debug("PcapWriterHandler is now closed");
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        PcapWriteHandler pcapWriteHandler;
        ChannelHandlerContext channelHandlerContext2;
        ByteBuf byteBuf;
        if (this.channelType == PcapWriteHandler$ChannelType.TCP) {
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer();
            try {
                TCPPacket.writePacket(byteBufBuffer, null, this.sendSegmentNumber, this.receiveSegmentNumber, this.initiatorAddr.getPort(), this.handlerAddr.getPort(), TCPPacket$TCPFlag.RST, TCPPacket$TCPFlag.ACK);
                channelHandlerContext2 = channelHandlerContext;
                byteBuf = byteBufBuffer;
                pcapWriteHandler = this;
                try {
                    pcapWriteHandler.completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBuf, channelHandlerContext.alloc(), channelHandlerContext2);
                    byteBuf.release();
                    pcapWriteHandler.logger.debug("Sent Fake TCP RST to close connection");
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    byteBuf.release();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                byteBuf = byteBufBuffer;
            }
        } else {
            pcapWriteHandler = this;
            channelHandlerContext2 = channelHandlerContext;
        }
        pcapWriteHandler.close();
        channelHandlerContext2.fireExceptionCaught(th);
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.netty.channel.ChannelHandlerAdapter, io.netty.handler.pcap.PcapWriteHandler] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        ?? r2;
        ChannelHandlerContext channelHandlerContext2;
        if (this.channelType == PcapWriteHandler$ChannelType.TCP) {
            this.logger.debug("Starting Fake TCP FIN+ACK Flow to close connection");
            ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
            ByteBuf byteBufBuffer = byteBufAllocatorAlloc.buffer();
            try {
                int i = this.sendSegmentNumber;
                int i2 = this.receiveSegmentNumber;
                int port = this.initiatorAddr.getPort();
                int port2 = this.handlerAddr.getPort();
                TCPPacket$TCPFlag tCPPacket$TCPFlag = TCPPacket$TCPFlag.FIN;
                TCPPacket$TCPFlag tCPPacket$TCPFlag2 = TCPPacket$TCPFlag.ACK;
                ByteBuf byteBuf = byteBufBuffer;
                try {
                    TCPPacket.writePacket(byteBuf, null, i, i2, port, port2, tCPPacket$TCPFlag, tCPPacket$TCPFlag2);
                    PcapWriteHandler pcapWriteHandler = this;
                    pcapWriteHandler.completeTCPWrite(this.initiatorAddr, this.handlerAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                    TCPPacket.writePacket(byteBufBuffer, null, pcapWriteHandler.receiveSegmentNumber, pcapWriteHandler.sendSegmentNumber, pcapWriteHandler.handlerAddr.getPort(), pcapWriteHandler.initiatorAddr.getPort(), tCPPacket$TCPFlag, tCPPacket$TCPFlag2);
                    pcapWriteHandler.completeTCPWrite(pcapWriteHandler.handlerAddr, pcapWriteHandler.initiatorAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext);
                    byteBuf = byteBufBuffer;
                    TCPPacket.writePacket(byteBuf, null, pcapWriteHandler.sendSegmentNumber + 1, pcapWriteHandler.receiveSegmentNumber + 1, pcapWriteHandler.initiatorAddr.getPort(), pcapWriteHandler.handlerAddr.getPort(), tCPPacket$TCPFlag2);
                    channelHandlerContext2 = channelHandlerContext;
                    pcapWriteHandler.completeTCPWrite(pcapWriteHandler.initiatorAddr, pcapWriteHandler.handlerAddr, byteBufBuffer, byteBufAllocatorAlloc, channelHandlerContext2);
                    byteBufBuffer.release();
                    pcapWriteHandler.logger.debug("Finished Fake TCP FIN+ACK Flow to close connection");
                    r2 = pcapWriteHandler;
                } catch (Throwable th) {
                    th = th;
                    byteBufBuffer = byteBuf;
                    Throwable th2 = th;
                    byteBufBuffer.release();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            r2 = this;
            channelHandlerContext2 = channelHandlerContext;
        }
        r2.close();
        super/*io.netty.channel.ChannelHandlerAdapter*/.handlerRemoved(channelHandlerContext2);
    }

    public boolean isWriting() {
        return this.state.get() == State.WRITING;
    }

    public void markClosed() {
        State state = this.state.get();
        State state2 = State.CLOSED;
        if (state != state2) {
            this.state.set(state2);
        }
    }

    public OutputStream outputStream() {
        return this.outputStream;
    }

    public PcapWriter pCapWriter() {
        return this.pCapWriter;
    }

    public void pause() {
        if (gx3.a(this.state, State.WRITING, State.PAUSED)) {
            return;
        }
        ik5.a("State must be 'STARTED' to pause but current state is: ", this.state);
    }

    public void resume() {
        if (gx3.a(this.state, State.PAUSED, State.WRITING)) {
            return;
        }
        ik5.a("State must be 'PAUSED' to resume but current state is: ", this.state);
    }

    public boolean sharedOutputStream() {
        return this.sharedOutputStream;
    }

    public State state() {
        return this.state.get();
    }

    public String toString() {
        return "PcapWriteHandler{captureZeroByte=" + this.captureZeroByte + ", writePcapGlobalHeader=" + this.writePcapGlobalHeader + ", sharedOutputStream=" + this.sharedOutputStream + ", sendSegmentNumber=" + this.sendSegmentNumber + ", receiveSegmentNumber=" + this.receiveSegmentNumber + ", channelType=" + this.channelType + ", initiatorAddr=" + this.initiatorAddr + ", handlerAddr=" + this.handlerAddr + ", isServerPipeline=" + this.isServerPipeline + ", state=" + this.state + '}';
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (this.state.get() == State.INIT) {
            initializeIfNecessary(channelHandlerContext);
        }
        if (this.state.get() == State.WRITING) {
            PcapWriteHandler$ChannelType pcapWriteHandler$ChannelType = this.channelType;
            if (pcapWriteHandler$ChannelType == PcapWriteHandler$ChannelType.TCP) {
                handleTCP(channelHandlerContext, obj, true);
            } else if (pcapWriteHandler$ChannelType == PcapWriteHandler$ChannelType.UDP) {
                handleUDP(channelHandlerContext, obj);
            } else {
                logDiscard();
            }
        }
        super.write(channelHandlerContext, obj, channelPromise);
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream) {
        this(outputStream, false, true);
    }

    @Deprecated
    public PcapWriteHandler(OutputStream outputStream, boolean z, boolean z2) {
        this.logger = InternalLoggerFactory.getInstance((Class<?>) PcapWriteHandler.class);
        this.sendSegmentNumber = 1;
        this.receiveSegmentNumber = 1;
        this.state = new AtomicReference<>(State.INIT);
        this.outputStream = (OutputStream) ObjectUtil.checkNotNull(outputStream, "OutputStream");
        this.captureZeroByte = z;
        this.writePcapGlobalHeader = z2;
        this.sharedOutputStream = false;
    }

    public /* synthetic */ PcapWriteHandler(PcapWriteHandler$Builder pcapWriteHandler$Builder, OutputStream outputStream, PcapWriteHandler$1 pcapWriteHandler$1) {
        this(pcapWriteHandler$Builder, outputStream);
    }
}
