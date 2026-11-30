package io.netty.channel.socket;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface SocketChannel extends DuplexChannel {
    /* JADX INFO: renamed from: config */
    SocketChannelConfig mo169config();

    InetSocketAddress localAddress();

    ServerSocketChannel parent();

    InetSocketAddress remoteAddress();
}
