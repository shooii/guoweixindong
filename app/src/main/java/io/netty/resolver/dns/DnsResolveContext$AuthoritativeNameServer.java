package io.netty.resolver.dns;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$AuthoritativeNameServer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private InetSocketAddress address;
    private final String domainName;
    private final int dots;
    final boolean isCopy = false;
    DnsResolveContext$AuthoritativeNameServer next;
    final String nsName;
    private long ttl;

    public DnsResolveContext$AuthoritativeNameServer(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer) {
        this.dots = dnsResolveContext$AuthoritativeNameServer.dots;
        this.ttl = dnsResolveContext$AuthoritativeNameServer.ttl;
        this.nsName = dnsResolveContext$AuthoritativeNameServer.nsName;
        this.domainName = dnsResolveContext$AuthoritativeNameServer.domainName;
    }

    public static /* synthetic */ int access$1000(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer) {
        return dnsResolveContext$AuthoritativeNameServer.dots;
    }

    public static /* synthetic */ InetSocketAddress access$1100(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer) {
        return dnsResolveContext$AuthoritativeNameServer.address;
    }

    public static /* synthetic */ InetSocketAddress access$1102(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer, InetSocketAddress inetSocketAddress) {
        dnsResolveContext$AuthoritativeNameServer.address = inetSocketAddress;
        return inetSocketAddress;
    }

    public static /* synthetic */ String access$1200(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer) {
        return dnsResolveContext$AuthoritativeNameServer.domainName;
    }

    public static /* synthetic */ long access$1300(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer) {
        return dnsResolveContext$AuthoritativeNameServer.ttl;
    }

    public boolean isRootServer() {
        return this.dots == 1;
    }

    public void update(InetSocketAddress inetSocketAddress, long j) {
        this.address = inetSocketAddress;
        this.ttl = Math.min(this.ttl, j);
    }

    public void update(InetSocketAddress inetSocketAddress) {
        update(inetSocketAddress, Long.MAX_VALUE);
    }

    public DnsResolveContext$AuthoritativeNameServer(int i, long j, String str, String str2) {
        this.dots = i;
        this.ttl = j;
        this.nsName = str2;
        this.domainName = str;
    }
}
