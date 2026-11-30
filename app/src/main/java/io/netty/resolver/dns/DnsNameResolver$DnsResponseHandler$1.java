package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.handler.codec.dns.DatagramDnsResponse;
import io.netty.handler.codec.dns.TcpDnsResponseDecoder;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$DnsResponseHandler$1 implements ChannelFutureListener {
    final /* synthetic */ DnsNameResolver$DnsResponseHandler this$1;
    final /* synthetic */ DnsQueryContext val$qCtx;
    final /* synthetic */ int val$queryId;
    final /* synthetic */ DatagramDnsResponse val$res;

    public DnsNameResolver$DnsResponseHandler$1(DnsNameResolver$DnsResponseHandler dnsNameResolver$DnsResponseHandler, int i, DnsQueryContext dnsQueryContext, DatagramDnsResponse datagramDnsResponse) {
        this.this$1 = dnsNameResolver$DnsResponseHandler;
        this.val$queryId = i;
        this.val$qCtx = dnsQueryContext;
        this.val$res = datagramDnsResponse;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (!channelFuture.isSuccess()) {
            if (DnsNameResolver.access$000().isDebugEnabled()) {
                DnsNameResolver.access$000().debug("Unable to fallback to TCP [{}]", Integer.valueOf(this.val$queryId), channelFuture.cause());
            }
            this.val$qCtx.finish(this.val$res);
            return;
        }
        Channel channel = channelFuture.channel();
        Promise promiseNewPromise = channel.eventLoop().newPromise();
        TcpDnsQueryContext tcpDnsQueryContext = new TcpDnsQueryContext(this.this$1.this$0, channel, (InetSocketAddress) channel.remoteAddress(), this.val$qCtx.question(), DnsNameResolver.access$1000(), promiseNewPromise);
        channel.pipeline().addLast(new TcpDnsResponseDecoder());
        channel.pipeline().addLast(new DnsNameResolver$DnsResponseHandler$1$1(this, tcpDnsQueryContext));
        promiseNewPromise.addListener(new DnsNameResolver$DnsResponseHandler$1$2(this, channel));
        tcpDnsQueryContext.query(true, channelFuture.channel().newPromise());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
