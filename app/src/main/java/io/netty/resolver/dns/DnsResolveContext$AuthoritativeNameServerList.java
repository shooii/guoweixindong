package io.netty.resolver.dns;

import io.netty.buffer.ByteBufHolder;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$AuthoritativeNameServerList {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private DnsResolveContext$AuthoritativeNameServer head;
    private int nameServerCount;
    private final String questionName;

    public DnsResolveContext$AuthoritativeNameServerList(String str) {
        this.questionName = str.toLowerCase(Locale.US);
    }

    private static void cache(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
        if (dnsResolveContext$AuthoritativeNameServer.isRootServer()) {
            return;
        }
        authoritativeDnsServerCache.cache(DnsResolveContext$AuthoritativeNameServer.access$1200(dnsResolveContext$AuthoritativeNameServer), DnsResolveContext$AuthoritativeNameServer.access$1100(dnsResolveContext$AuthoritativeNameServer), DnsResolveContext$AuthoritativeNameServer.access$1300(dnsResolveContext$AuthoritativeNameServer), eventLoop);
    }

    private static void cacheUnresolved(DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer, AuthoritativeDnsServerCache authoritativeDnsServerCache, EventLoop eventLoop) {
        DnsResolveContext$AuthoritativeNameServer.access$1102(dnsResolveContext$AuthoritativeNameServer, InetSocketAddress.createUnresolved(dnsResolveContext$AuthoritativeNameServer.nsName, 53));
        cache(dnsResolveContext$AuthoritativeNameServer, authoritativeDnsServerCache, eventLoop);
    }

    public void add(DnsRecord dnsRecord) {
        String strDecodeDomainName;
        if (dnsRecord.type() != DnsRecordType.NS || !(dnsRecord instanceof DnsRawRecord) || this.questionName.length() < dnsRecord.name().length()) {
            return;
        }
        String lowerCase = dnsRecord.name().toLowerCase(Locale.US);
        int length = lowerCase.length() - 1;
        int length2 = this.questionName.length() - 1;
        int i = 0;
        while (length >= 0) {
            char cCharAt = lowerCase.charAt(length);
            if (this.questionName.charAt(length2) != cCharAt) {
                return;
            }
            if (cCharAt == '.') {
                i++;
            }
            length--;
            length2--;
        }
        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer = this.head;
        if ((dnsResolveContext$AuthoritativeNameServer != null && DnsResolveContext$AuthoritativeNameServer.access$1000(dnsResolveContext$AuthoritativeNameServer) > i) || (strDecodeDomainName = DnsResolveContext.decodeDomainName(((ByteBufHolder) dnsRecord).content())) == null) {
            return;
        }
        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer2 = this.head;
        if (dnsResolveContext$AuthoritativeNameServer2 == null || DnsResolveContext$AuthoritativeNameServer.access$1000(dnsResolveContext$AuthoritativeNameServer2) < i) {
            this.nameServerCount = 1;
            this.head = new DnsResolveContext$AuthoritativeNameServer(i, dnsRecord.timeToLive(), lowerCase, strDecodeDomainName);
        } else {
            if (DnsResolveContext$AuthoritativeNameServer.access$1000(this.head) != i) {
                return;
            }
            DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer3 = this.head;
            while (true) {
                DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer4 = dnsResolveContext$AuthoritativeNameServer3.next;
                if (dnsResolveContext$AuthoritativeNameServer4 == null) {
                    dnsResolveContext$AuthoritativeNameServer3.next = new DnsResolveContext$AuthoritativeNameServer(i, dnsRecord.timeToLive(), lowerCase, strDecodeDomainName);
                    this.nameServerCount++;
                    return;
                }
                dnsResolveContext$AuthoritativeNameServer3 = dnsResolveContext$AuthoritativeNameServer4;
            }
        }
    }

    public List<InetSocketAddress> addressList() {
        ArrayList arrayList = new ArrayList(this.nameServerCount);
        for (DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer = this.head; dnsResolveContext$AuthoritativeNameServer != null; dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer.next) {
            if (DnsResolveContext$AuthoritativeNameServer.access$1100(dnsResolveContext$AuthoritativeNameServer) != null) {
                arrayList.add(DnsResolveContext$AuthoritativeNameServer.access$1100(dnsResolveContext$AuthoritativeNameServer));
            }
        }
        return arrayList;
    }

    public void handleWithAdditional(DnsNameResolver dnsNameResolver, DnsRecord dnsRecord, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer = this.head;
        String strName = dnsRecord.name();
        InetAddress inetAddressDecodeAddress = DnsAddressDecoder.decodeAddress(dnsRecord, strName, dnsNameResolver.isDecodeIdn());
        if (inetAddressDecodeAddress == null) {
            return;
        }
        while (dnsResolveContext$AuthoritativeNameServer != null) {
            if (dnsResolveContext$AuthoritativeNameServer.nsName.equalsIgnoreCase(strName)) {
                if (DnsResolveContext$AuthoritativeNameServer.access$1100(dnsResolveContext$AuthoritativeNameServer) != null) {
                    while (true) {
                        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer2 = dnsResolveContext$AuthoritativeNameServer.next;
                        if (dnsResolveContext$AuthoritativeNameServer2 == null || !dnsResolveContext$AuthoritativeNameServer2.isCopy) {
                            break;
                        } else {
                            dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer2;
                        }
                    }
                    DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer3 = new DnsResolveContext$AuthoritativeNameServer(dnsResolveContext$AuthoritativeNameServer);
                    dnsResolveContext$AuthoritativeNameServer3.next = dnsResolveContext$AuthoritativeNameServer.next;
                    dnsResolveContext$AuthoritativeNameServer.next = dnsResolveContext$AuthoritativeNameServer3;
                    this.nameServerCount++;
                    dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer3;
                }
                dnsResolveContext$AuthoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(inetAddressDecodeAddress), dnsRecord.timeToLive());
                cache(dnsResolveContext$AuthoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                return;
            }
            dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer.next;
        }
    }

    public void handleWithoutAdditionals(DnsNameResolver dnsNameResolver, DnsCache dnsCache, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        InetAddress inetAddressAddress;
        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer = this.head;
        while (dnsResolveContext$AuthoritativeNameServer != null) {
            if (DnsResolveContext$AuthoritativeNameServer.access$1100(dnsResolveContext$AuthoritativeNameServer) == null) {
                cacheUnresolved(dnsResolveContext$AuthoritativeNameServer, authoritativeDnsServerCache, dnsNameResolver.executor());
                List<? extends DnsCacheEntry> list = dnsCache.get(dnsResolveContext$AuthoritativeNameServer.nsName, null);
                if (list != null && !list.isEmpty() && (inetAddressAddress = list.get(0).address()) != null) {
                    dnsResolveContext$AuthoritativeNameServer.update(dnsNameResolver.newRedirectServerAddress(inetAddressAddress));
                    int i = 1;
                    while (i < list.size()) {
                        InetAddress inetAddressAddress2 = list.get(i).address();
                        DnsResolveContext$AuthoritativeNameServer dnsResolveContext$AuthoritativeNameServer2 = new DnsResolveContext$AuthoritativeNameServer(dnsResolveContext$AuthoritativeNameServer);
                        dnsResolveContext$AuthoritativeNameServer2.next = dnsResolveContext$AuthoritativeNameServer.next;
                        dnsResolveContext$AuthoritativeNameServer.next = dnsResolveContext$AuthoritativeNameServer2;
                        dnsResolveContext$AuthoritativeNameServer2.update(dnsNameResolver.newRedirectServerAddress(inetAddressAddress2));
                        this.nameServerCount++;
                        i++;
                        dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer2;
                    }
                }
            }
            dnsResolveContext$AuthoritativeNameServer = dnsResolveContext$AuthoritativeNameServer.next;
        }
    }

    public boolean isEmpty() {
        return this.nameServerCount == 0;
    }
}
