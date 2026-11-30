package io.netty.resolver.dns;

import io.netty.util.concurrent.FastThreadLocal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$2 extends FastThreadLocal<DnsServerAddressStream> {
    final /* synthetic */ DnsNameResolver this$0;

    public DnsNameResolver$2(DnsNameResolver dnsNameResolver) {
        this.this$0 = dnsNameResolver;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.concurrent.FastThreadLocal
    public DnsServerAddressStream initialValue() {
        return DnsNameResolver.access$100(this.this$0).nameServerAddressStream("");
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ DnsServerAddressStream initialValue() throws Exception {
        return initialValue();
    }
}
