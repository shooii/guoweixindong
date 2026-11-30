package io.netty.resolver.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsServerAddressStreamProviders$DefaultProviderHolder {
    private static final long REFRESH_INTERVAL = 300000000000L;
    static final DnsServerAddressStreamProvider DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER = new DnsServerAddressStreamProviders$DefaultProviderHolder$1();

    private DnsServerAddressStreamProviders$DefaultProviderHolder() {
    }

    public static /* synthetic */ long access$000() {
        return REFRESH_INTERVAL;
    }
}
