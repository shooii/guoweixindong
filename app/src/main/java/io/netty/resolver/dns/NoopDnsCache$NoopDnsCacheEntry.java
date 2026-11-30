package io.netty.resolver.dns;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NoopDnsCache$NoopDnsCacheEntry implements DnsCacheEntry {
    private final InetAddress address;

    public NoopDnsCache$NoopDnsCacheEntry(InetAddress inetAddress) {
        this.address = inetAddress;
    }

    @Override // io.netty.resolver.dns.DnsCacheEntry
    public InetAddress address() {
        return this.address;
    }

    @Override // io.netty.resolver.dns.DnsCacheEntry
    public Throwable cause() {
        return null;
    }

    public String toString() {
        return this.address.toString();
    }
}
