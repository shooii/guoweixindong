package io.netty.resolver.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$DnsResponseHandler$1$2 implements FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>> {
    final /* synthetic */ DnsNameResolver$DnsResponseHandler$1 this$2;
    final /* synthetic */ Channel val$channel;

    public DnsNameResolver$DnsResponseHandler$1$2(DnsNameResolver$DnsResponseHandler$1 dnsNameResolver$DnsResponseHandler$1, Channel channel) {
        this.this$2 = dnsNameResolver$DnsResponseHandler$1;
        this.val$channel = channel;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
        this.val$channel.close();
        boolean zIsSuccess = future.isSuccess();
        DnsNameResolver$DnsResponseHandler$1 dnsNameResolver$DnsResponseHandler$1 = this.this$2;
        if (!zIsSuccess) {
            dnsNameResolver$DnsResponseHandler$1.val$qCtx.finish(dnsNameResolver$DnsResponseHandler$1.val$res);
        } else {
            dnsNameResolver$DnsResponseHandler$1.val$qCtx.finish((AddressedEnvelope) future.getNow());
            this.this$2.val$res.release();
        }
    }
}
