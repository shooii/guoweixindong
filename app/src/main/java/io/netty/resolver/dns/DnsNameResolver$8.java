package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$8 implements GenericFutureListener<Future<? super List<InetAddress>>> {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ DnsRecord[] val$additionals;
    final /* synthetic */ boolean val$completeEarlyIfPossible;
    final /* synthetic */ String val$hostname;
    final /* synthetic */ Promise val$originalPromise;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ DnsCache val$resolveCache;

    public DnsNameResolver$8(DnsNameResolver dnsNameResolver, Promise promise, String str, DnsRecord[] dnsRecordArr, Promise promise2, DnsCache dnsCache, boolean z) {
        this.this$0 = dnsNameResolver;
        this.val$promise = promise;
        this.val$hostname = str;
        this.val$additionals = dnsRecordArr;
        this.val$originalPromise = promise2;
        this.val$resolveCache = dnsCache;
        this.val$completeEarlyIfPossible = z;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<? super List<InetAddress>> future) {
        if (future.isSuccess()) {
            this.val$promise.setSuccess((List) future.getNow());
            return;
        }
        Throwable thCause = future.cause();
        if (DnsNameResolver.isTimeoutError(thCause)) {
            DnsNameResolver.access$600(this.this$0, this.val$hostname, this.val$additionals, this.val$originalPromise, this.val$promise, this.val$resolveCache, this.val$completeEarlyIfPossible);
        } else {
            this.val$promise.setFailure(thCause);
        }
    }
}
