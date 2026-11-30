package io.netty.resolver.dns;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$6 implements FutureListener<List<InetAddress>> {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ Promise val$promise;

    public DnsNameResolver$6(DnsNameResolver dnsNameResolver, Promise promise) {
        this.this$0 = dnsNameResolver;
        this.val$promise = promise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<InetAddress>> future) {
        boolean zIsSuccess = future.isSuccess();
        Promise promise = this.val$promise;
        if (zIsSuccess) {
            DnsNameResolver.trySuccess(promise, ((List) future.getNow()).get(0));
        } else {
            DnsNameResolver.access$400(promise, future.cause());
        }
    }
}
