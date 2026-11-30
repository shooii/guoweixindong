package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.DatagramChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$3 extends ChannelInitializer<DatagramChannel> {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ DnsNameResolver$DnsResponseHandler val$responseHandler;

    public DnsNameResolver$3(DnsNameResolver dnsNameResolver, DnsNameResolver$DnsResponseHandler dnsNameResolver$DnsResponseHandler) {
        this.this$0 = dnsNameResolver;
        this.val$responseHandler = dnsNameResolver$DnsResponseHandler;
    }

    public void initChannel(DatagramChannel datagramChannel) {
        datagramChannel.pipeline().addLast(DnsNameResolver.access$200(), DnsNameResolver.access$300(), this.val$responseHandler);
    }

    public /* bridge */ /* synthetic */ void initChannel(Channel channel) throws Exception {
        initChannel((DatagramChannel) channel);
    }
}
