package io.netty.channel.epoll;

import defpackage.ll2;
import io.netty.buffer.ByteBuf;
import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.SocketChannelConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class EpollSocketChannel extends AbstractEpollStreamChannel implements SocketChannel {
    private final EpollSocketChannelConfig config;
    private volatile Collection<InetAddress> tcpMd5SigAddresses;

    public EpollSocketChannel(Channel channel, LinuxSocket linuxSocket, InetSocketAddress inetSocketAddress) {
        super(channel, linuxSocket, inetSocketAddress);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
        if (channel instanceof EpollServerSocketChannel) {
            this.tcpMd5SigAddresses = ((EpollServerSocketChannel) channel).tcpMd5SigAddresses();
        }
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public /* bridge */ /* synthetic */ ChannelConfig config() {
        return config();
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public boolean doConnect0(SocketAddress socketAddress) throws Exception {
        if (Native.IS_SUPPORTING_TCP_FASTOPEN_CLIENT && this.config.isTcpFastOpenConnect()) {
            ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = unsafe().outboundBuffer();
            channelOutboundBufferOutboundBuffer.addFlush();
            Object objCurrent = channelOutboundBufferOutboundBuffer.current();
            if (objCurrent instanceof ByteBuf) {
                long jDoWriteOrSendBytes = doWriteOrSendBytes((ByteBuf) objCurrent, (InetSocketAddress) socketAddress, true);
                if (jDoWriteOrSendBytes > 0) {
                    channelOutboundBufferOutboundBuffer.removeBytes(jDoWriteOrSendBytes);
                    return true;
                }
            }
        }
        return super.doConnect0(socketAddress);
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel, io.netty.channel.epoll.AbstractEpollChannel, io.netty.channel.AbstractChannel
    public AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        return new EpollSocketChannel$EpollSocketChannelUnsafe(this, null);
    }

    @Override // io.netty.channel.AbstractChannel
    public ServerSocketChannel parent() {
        return (ServerSocketChannel) super.parent();
    }

    @Override // io.netty.channel.AbstractChannel
    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    public void setTcpMd5Sig(Map<InetAddress, byte[]> map) throws IOException {
        synchronized (this) {
            this.tcpMd5SigAddresses = TcpMd5Util.newTcpMd5Sigs(this, this.tcpMd5SigAddresses, map);
        }
    }

    public EpollTcpInfo tcpInfo(EpollTcpInfo epollTcpInfo) {
        try {
            this.socket.getTcpInfo(epollTcpInfo);
            return epollTcpInfo;
        } catch (IOException e) {
            ll2.a(e);
            return null;
        }
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    /* JADX INFO: renamed from: config */
    public /* bridge */ /* synthetic */ EpollChannelConfig mo155config() {
        return config();
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public /* bridge */ /* synthetic */ SocketChannelConfig config() {
        return config();
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public EpollSocketChannelConfig config() {
        return this.config;
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public /* bridge */ /* synthetic */ SocketAddress localAddress() {
        return localAddress();
    }

    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel, io.netty.channel.epoll.AbstractEpollChannel, io.netty.channel.AbstractChannel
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

    public EpollTcpInfo tcpInfo() {
        return tcpInfo(new EpollTcpInfo());
    }

    public EpollSocketChannel(InternetProtocolFamily internetProtocolFamily) {
        super(LinuxSocket.newSocketStream(internetProtocolFamily), false);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    public EpollSocketChannel(int i) {
        super(i);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    public EpollSocketChannel(LinuxSocket linuxSocket, boolean z) {
        super(linuxSocket, z);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }

    public EpollSocketChannel() {
        super(LinuxSocket.newSocketStream(), false);
        this.tcpMd5SigAddresses = Collections.EMPTY_LIST;
        this.config = new EpollSocketChannelConfig(this);
    }
}
