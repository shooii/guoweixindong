package io.netty.resolver.dns;

import io.netty.util.NetUtil;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.PlatformDependent;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class DnsQueryContextManager {
    final Map<InetSocketAddress, IntObjectMap<DnsQueryContext>> map = new HashMap();

    private IntObjectMap<DnsQueryContext> getContextMap(InetSocketAddress inetSocketAddress) {
        IntObjectMap<DnsQueryContext> intObjectMap;
        synchronized (this.map) {
            intObjectMap = this.map.get(inetSocketAddress);
        }
        return intObjectMap;
    }

    private IntObjectMap<DnsQueryContext> getOrCreateContextMap(InetSocketAddress inetSocketAddress) {
        synchronized (this.map) {
            try {
                IntObjectMap<DnsQueryContext> intObjectMap = this.map.get(inetSocketAddress);
                if (intObjectMap != null) {
                    return intObjectMap;
                }
                IntObjectHashMap intObjectHashMap = new IntObjectHashMap();
                InetAddress address = inetSocketAddress.getAddress();
                int port = inetSocketAddress.getPort();
                this.map.put(inetSocketAddress, intObjectHashMap);
                if (address instanceof Inet4Address) {
                    Inet4Address inet4Address = (Inet4Address) address;
                    boolean zIsLoopbackAddress = inet4Address.isLoopbackAddress();
                    Map<InetSocketAddress, IntObjectMap<DnsQueryContext>> map = this.map;
                    if (zIsLoopbackAddress) {
                        map.put(new InetSocketAddress(NetUtil.LOCALHOST6, port), intObjectHashMap);
                    } else {
                        map.put(new InetSocketAddress(toCompactAddress(inet4Address), port), intObjectHashMap);
                    }
                } else if (address instanceof Inet6Address) {
                    Inet6Address inet6Address = (Inet6Address) address;
                    if (inet6Address.isLoopbackAddress()) {
                        this.map.put(new InetSocketAddress(NetUtil.LOCALHOST4, port), intObjectHashMap);
                    } else if (inet6Address.isIPv4CompatibleAddress()) {
                        this.map.put(new InetSocketAddress(toIPv4Address(inet6Address), port), intObjectHashMap);
                    }
                }
                return intObjectHashMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Inet6Address toCompactAddress(Inet4Address inet4Address) {
        byte[] address = inet4Address.getAddress();
        try {
            return (Inet6Address) InetAddress.getByAddress(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, address[0], address[1], address[2], address[3]});
        } catch (UnknownHostException e) {
            throw new Error(e);
        }
    }

    private static Inet4Address toIPv4Address(Inet6Address inet6Address) {
        byte[] address = inet6Address.getAddress();
        try {
            return (Inet4Address) InetAddress.getByAddress(new byte[]{address[12], address[13], address[14], address[15]});
        } catch (UnknownHostException e) {
            throw new Error(e);
        }
    }

    public int add(DnsQueryContext dnsQueryContext) {
        IntObjectMap<DnsQueryContext> orCreateContextMap = getOrCreateContextMap(dnsQueryContext.nameServerAddr());
        int iNextInt = PlatformDependent.threadLocalRandom().nextInt(65535) + 1;
        synchronized (orCreateContextMap) {
            int i = 0;
            while (orCreateContextMap.containsKey(iNextInt)) {
                try {
                    iNextInt = (iNextInt + 1) & 65535;
                    i++;
                    if (i >= 131070) {
                        throw new IllegalStateException("query ID space exhausted: " + dnsQueryContext.question());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            orCreateContextMap.put(iNextInt, dnsQueryContext);
        }
        return iNextInt;
    }

    public DnsQueryContext get(InetSocketAddress inetSocketAddress, int i) {
        DnsQueryContext dnsQueryContext;
        IntObjectMap<DnsQueryContext> contextMap = getContextMap(inetSocketAddress);
        if (contextMap == null) {
            return null;
        }
        synchronized (contextMap) {
            dnsQueryContext = contextMap.get(i);
        }
        return dnsQueryContext;
    }

    public DnsQueryContext remove(InetSocketAddress inetSocketAddress, int i) {
        DnsQueryContext dnsQueryContextRemove;
        IntObjectMap<DnsQueryContext> contextMap = getContextMap(inetSocketAddress);
        if (contextMap == null) {
            return null;
        }
        synchronized (contextMap) {
            dnsQueryContextRemove = contextMap.remove(i);
        }
        return dnsQueryContextRemove;
    }
}
