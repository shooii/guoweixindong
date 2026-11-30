package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.dns.DnsResponse;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$DnsResponseHandler$1$1 extends ChannelInboundHandlerAdapter {
    final /* synthetic */ DnsNameResolver$DnsResponseHandler$1 this$2;
    final /* synthetic */ TcpDnsQueryContext val$tcpCtx;

    public DnsNameResolver$DnsResponseHandler$1$1(DnsNameResolver$DnsResponseHandler$1 dnsNameResolver$DnsResponseHandler$1, TcpDnsQueryContext tcpDnsQueryContext) {
        this.this$2 = dnsNameResolver$DnsResponseHandler$1;
        this.val$tcpCtx = tcpDnsQueryContext;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        Channel channel = channelHandlerContext.channel();
        DnsResponse dnsResponse = (DnsResponse) obj;
        int iId = dnsResponse.id();
        if (DnsNameResolver.access$000().isDebugEnabled()) {
            DnsNameResolver.access$000().debug("{} RECEIVED: TCP [{}: {}], {}", channel, Integer.valueOf(iId), channel.remoteAddress(), dnsResponse);
        }
        DnsNameResolver$DnsResponseHandler$1 dnsNameResolver$DnsResponseHandler$1 = this.this$2;
        DnsQueryContext dnsQueryContext = dnsNameResolver$DnsResponseHandler$1.this$1.this$0.queryContextManager.get(dnsNameResolver$DnsResponseHandler$1.val$res.sender(), iId);
        TcpDnsQueryContext tcpDnsQueryContext = this.val$tcpCtx;
        if (dnsQueryContext == tcpDnsQueryContext) {
            tcpDnsQueryContext.finish(new DnsNameResolver$AddressedEnvelopeAdapter((InetSocketAddress) channelHandlerContext.channel().remoteAddress(), (InetSocketAddress) channelHandlerContext.channel().localAddress(), dnsResponse));
            return;
        }
        dnsResponse.release();
        this.val$tcpCtx.tryFailure("Received TCP DNS response with unexpected ID", null, false);
        DnsNameResolver.access$000().debug("Received a DNS response with an unexpected ID: TCP [{}: {}]", channel, Integer.valueOf(iId));
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        if (this.val$tcpCtx.tryFailure("TCP fallback error", th, false) && DnsNameResolver.access$000().isDebugEnabled()) {
            DnsNameResolver.access$000().debug("{} Error during processing response: TCP [{}: {}]", channelHandlerContext.channel(), Integer.valueOf(this.this$2.val$queryId), channelHandlerContext.channel().remoteAddress(), th);
        }
    }
}
