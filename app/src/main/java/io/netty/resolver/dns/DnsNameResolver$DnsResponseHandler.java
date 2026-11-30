package io.netty.resolver.dns;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOption;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DatagramDnsResponse;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsNameResolver$DnsResponseHandler extends ChannelInboundHandlerAdapter {
    private final Promise<Channel> channelActivePromise;
    final /* synthetic */ DnsNameResolver this$0;

    public DnsNameResolver$DnsResponseHandler(DnsNameResolver dnsNameResolver, Promise<Channel> promise) {
        this.this$0 = dnsNameResolver;
        this.channelActivePromise = promise;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelActive(channelHandlerContext);
        this.channelActivePromise.trySuccess(channelHandlerContext.channel());
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        DatagramDnsResponse datagramDnsResponse = (DatagramDnsResponse) obj;
        int iId = datagramDnsResponse.id();
        if (DnsNameResolver.access$000().isDebugEnabled()) {
            DnsNameResolver.access$000().debug("{} RECEIVED: UDP [{}: {}], {}", this.this$0.ch, Integer.valueOf(iId), datagramDnsResponse.sender(), datagramDnsResponse);
        }
        DnsQueryContext dnsQueryContext = this.this$0.queryContextManager.get(datagramDnsResponse.sender(), iId);
        if (dnsQueryContext == null) {
            DnsNameResolver.access$000().debug("Received a DNS response with an unknown ID: UDP [{}: {}]", this.this$0.ch, Integer.valueOf(iId));
            datagramDnsResponse.release();
        } else {
            if (!datagramDnsResponse.isTruncated() || DnsNameResolver.access$800(this.this$0) == null) {
                dnsQueryContext.finish(datagramDnsResponse);
                return;
            }
            Bootstrap bootstrap = new Bootstrap();
            bootstrap.option(ChannelOption.SO_REUSEADDR, Boolean.TRUE).group(this.this$0.executor()).channelFactory(DnsNameResolver.access$800(this.this$0)).handler(DnsNameResolver.access$900());
            bootstrap.connect(datagramDnsResponse.sender()).addListener(new DnsNameResolver$DnsResponseHandler$1(this, iId, dnsQueryContext, datagramDnsResponse));
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        if (th instanceof CorruptedFrameException) {
            DnsNameResolver.access$000().debug("Unable to decode DNS response: UDP [{}]", channelHandlerContext.channel(), th);
        } else {
            DnsNameResolver.access$000().warn("Unexpected exception: UDP [{}]", channelHandlerContext.channel(), th);
        }
    }
}
