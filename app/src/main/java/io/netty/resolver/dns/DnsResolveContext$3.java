package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsResolveContext$3 implements FutureListener<List<InetAddress>> {
    final /* synthetic */ DnsResolveContext this$0;
    final /* synthetic */ Throwable val$cause;
    final /* synthetic */ InetSocketAddress val$nameServerAddr;
    final /* synthetic */ DnsServerAddressStream val$nameServerAddrStream;
    final /* synthetic */ int val$nameServerAddrStreamIndex;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ DnsQueryLifecycleObserver val$queryLifecycleObserver;
    final /* synthetic */ DnsQuestion val$question;
    final /* synthetic */ Future val$resolveFuture;

    public DnsResolveContext$3(DnsResolveContext dnsResolveContext, Future future, InetSocketAddress inetSocketAddress, DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise promise, Throwable th) {
        this.this$0 = dnsResolveContext;
        this.val$resolveFuture = future;
        this.val$nameServerAddr = inetSocketAddress;
        this.val$nameServerAddrStream = dnsServerAddressStream;
        this.val$nameServerAddrStreamIndex = i;
        this.val$question = dnsQuestion;
        this.val$queryLifecycleObserver = dnsQueryLifecycleObserver;
        this.val$promise = promise;
        this.val$cause = th;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<InetAddress>> future) {
        DnsResolveContext.access$300(this.this$0).remove(this.val$resolveFuture);
        if (!future.isSuccess()) {
            DnsResolveContext.access$700(this.this$0, this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex + 1, this.val$question, this.val$queryLifecycleObserver, true, this.val$promise, this.val$cause);
            return;
        }
        DnsResolveContext.access$700(this.this$0, new DnsResolveContext$CombinedDnsServerAddressStream(this.this$0, this.val$nameServerAddr, (List) future.getNow(), this.val$nameServerAddrStream), this.val$nameServerAddrStreamIndex, this.val$question, this.val$queryLifecycleObserver, true, this.val$promise, this.val$cause);
    }
}
