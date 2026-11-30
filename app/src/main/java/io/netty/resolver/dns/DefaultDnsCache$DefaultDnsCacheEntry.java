package io.netty.resolver.dns;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultDnsCache$DefaultDnsCacheEntry implements DnsCacheEntry {
    private final InetAddress address;
    private final Throwable cause;
    private final int hash;
    private final String hostname;

    private DefaultDnsCache$DefaultDnsCacheEntry(DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry) {
        this.hostname = defaultDnsCache$DefaultDnsCacheEntry.hostname;
        Throwable th = defaultDnsCache$DefaultDnsCacheEntry.cause;
        if (th == null) {
            this.address = defaultDnsCache$DefaultDnsCacheEntry.address;
            this.cause = null;
        } else {
            this.address = null;
            this.cause = DefaultDnsCache.access$000(th);
        }
        this.hash = defaultDnsCache$DefaultDnsCacheEntry.hash;
    }

    @Override // io.netty.resolver.dns.DnsCacheEntry
    public InetAddress address() {
        return this.address;
    }

    @Override // io.netty.resolver.dns.DnsCacheEntry
    public Throwable cause() {
        return this.cause;
    }

    public DnsCacheEntry copyIfNeeded() {
        return this.cause == null ? this : new DefaultDnsCache$DefaultDnsCacheEntry(this);
    }

    public boolean equals(Object obj) {
        return (obj instanceof DefaultDnsCache$DefaultDnsCacheEntry) && ((DefaultDnsCache$DefaultDnsCacheEntry) obj).hash == this.hash;
    }

    public int hashCode() {
        return this.hash;
    }

    public String hostname() {
        return this.hostname;
    }

    public String toString() {
        if (this.cause == null) {
            return this.address.toString();
        }
        return this.hostname + '/' + this.cause;
    }

    public DefaultDnsCache$DefaultDnsCacheEntry(String str, Throwable th) {
        this.hostname = str;
        this.cause = th;
        this.address = null;
        this.hash = System.identityHashCode(this);
    }

    public DefaultDnsCache$DefaultDnsCacheEntry(String str, InetAddress inetAddress) {
        this.hostname = str;
        this.address = inetAddress;
        this.cause = null;
        this.hash = System.identityHashCode(this);
    }
}
