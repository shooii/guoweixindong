package io.netty.resolver.dns;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$9 implements GenericFutureListener<Future<? super List<InetAddress>>> {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ String val$hostname;

    public DnsNameResolver$9(DnsNameResolver dnsNameResolver, String str) {
        this.this$0 = dnsNameResolver;
        this.val$hostname = str;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<? super List<InetAddress>> future) {
        DnsNameResolver.access$700(this.this$0).remove(this.val$hostname);
    }
}
