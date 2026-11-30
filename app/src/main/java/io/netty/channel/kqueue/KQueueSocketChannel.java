package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.channel.unix.IovArray;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KQueueSocketChannel extends AbstractKQueueStreamChannel implements SocketChannel {
    private final KQueueSocketChannelConfig config;

    public KQueueSocketChannel() {
        super((Channel) null, BsdSocket.newSocketStream(), false);
        this.config = new KQueueSocketChannelConfig(this);
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel
    public /* bridge */ /* synthetic */ ChannelConfig config() {
        return config();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel
    public boolean doConnect0(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (this.config.isTcpFastOpenConnect()) {
            ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = unsafe().outboundBuffer();
            channelOutboundBufferOutboundBuffer.addFlush();
            Object objCurrent = channelOutboundBufferOutboundBuffer.current();
            if (objCurrent instanceof ByteBuf) {
                ByteBuf byteBuf = (ByteBuf) objCurrent;
                if (byteBuf.isReadable()) {
                    IovArray iovArray = new IovArray(this.config.getAllocator().directBuffer());
                    try {
                        iovArray.add(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
                        int iConnectx = this.socket.connectx((InetSocketAddress) socketAddress2, (InetSocketAddress) socketAddress, iovArray, true);
                        writeFilter(true);
                        channelOutboundBufferOutboundBuffer.removeBytes(Math.abs(iConnectx));
                        return iConnectx > 0;
                    } finally {
                        iovArray.release();
                    }
                }
            }
        }
        return super.doConnect0(socketAddress, socketAddress2);
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueStreamChannel, io.netty.channel.kqueue.AbstractKQueueChannel, io.netty.channel.AbstractChannel
    public AbstractKQueueChannel$AbstractKQueueUnsafe newUnsafe() {
        return new KQueueSocketChannel$KQueueSocketChannelUnsafe(this, null);
    }

    @Override // io.netty.channel.AbstractChannel
    public ServerSocketChannel parent() {
        return (ServerSocketChannel) super.parent();
    }

    @Override // io.netty.channel.AbstractChannel
    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel
    /* JADX INFO: renamed from: config */
    public /* bridge */ /* synthetic */ KQueueChannelConfig mo165config() {
        return config();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel
    public /* bridge */ /* synthetic */ SocketChannelConfig config() {
        return config();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel
    public KQueueSocketChannelConfig config() {
        return this.config;
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public /* bridge */ /* synthetic */ SocketAddress localAddress() {
        return localAddress();
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueStreamChannel, io.netty.channel.kqueue.AbstractKQueueChannel, io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ AbstractChannel$AbstractUnsafe newUnsafe() {
        return newUnsafe();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ Channel parent() {
        return parent();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ SocketAddress remoteAddress() {
        return remoteAddress();
    }

    public KQueueSocketChannel(InternetProtocolFamily internetProtocolFamily) {
        super((Channel) null, BsdSocket.newSocketStream(internetProtocolFamily), false);
        this.config = new KQueueSocketChannelConfig(this);
    }

    public KQueueSocketChannel(int i) {
        super(new BsdSocket(i));
        this.config = new KQueueSocketChannelConfig(this);
    }

    public KQueueSocketChannel(Channel channel, BsdSocket bsdSocket, InetSocketAddress inetSocketAddress) {
        super(channel, bsdSocket, inetSocketAddress);
        this.config = new KQueueSocketChannelConfig(this);
    }
}
