package io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface Channel$Unsafe {
    void beginRead();

    void bind(SocketAddress socketAddress, ChannelPromise channelPromise);

    void close(ChannelPromise channelPromise);

    void closeForcibly();

    void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise);

    void deregister(ChannelPromise channelPromise);

    void disconnect(ChannelPromise channelPromise);

    void flush();

    SocketAddress localAddress();

    ChannelOutboundBuffer outboundBuffer();

    RecvByteBufAllocator$Handle recvBufAllocHandle();

    void register(EventLoop eventLoop, ChannelPromise channelPromise);

    SocketAddress remoteAddress();

    ChannelPromise voidPromise();

    void write(Object obj, ChannelPromise channelPromise);
}
