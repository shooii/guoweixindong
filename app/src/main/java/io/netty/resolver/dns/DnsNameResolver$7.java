package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$7 implements Runnable {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ DnsRecord[] val$additionals;
    final /* synthetic */ boolean val$completeEarlyIfPossible;
    final /* synthetic */ String val$hostname;
    final /* synthetic */ Promise val$originalPromise;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ DnsCache val$resolveCache;

    public DnsNameResolver$7(DnsNameResolver dnsNameResolver, String str, DnsRecord[] dnsRecordArr, Promise promise, Promise promise2, DnsCache dnsCache, boolean z) {
        this.this$0 = dnsNameResolver;
        this.val$hostname = str;
        this.val$additionals = dnsRecordArr;
        this.val$originalPromise = promise;
        this.val$promise = promise2;
        this.val$resolveCache = dnsCache;
        this.val$completeEarlyIfPossible = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        DnsNameResolver.access$500(this.this$0, this.val$hostname, this.val$additionals, this.val$originalPromise, this.val$promise, this.val$resolveCache, this.val$completeEarlyIfPossible);
    }
}
