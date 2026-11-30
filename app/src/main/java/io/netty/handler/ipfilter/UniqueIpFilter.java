package io.netty.handler.ipfilter;

import io.netty.channel.ChannelHandler$Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ConcurrentSet;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@ChannelHandler$Sharable
public class UniqueIpFilter extends AbstractRemoteAddressFilter<InetSocketAddress> {
    private final Set<InetAddress> connected = new ConcurrentSet();

    public static /* synthetic */ Set access$000(UniqueIpFilter uniqueIpFilter) {
        return uniqueIpFilter.connected;
    }

    public boolean accept(ChannelHandlerContext channelHandlerContext, InetSocketAddress inetSocketAddress) throws Exception {
        InetAddress address = inetSocketAddress.getAddress();
        if (!this.connected.add(address)) {
            return false;
        }
        channelHandlerContext.channel().closeFuture().addListener(new UniqueIpFilter$1(this, address));
        return true;
    }

    @Override // io.netty.handler.ipfilter.AbstractRemoteAddressFilter
    public /* bridge */ /* synthetic */ boolean accept(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress) throws Exception {
        return accept(channelHandlerContext, (InetSocketAddress) socketAddress);
    }
}
