package io.netty.resolver.dns.macos;

import io.netty.resolver.dns.DnsServerAddressStream;
import io.netty.resolver.dns.DnsServerAddressStreamProvider;
import io.netty.resolver.dns.DnsServerAddressStreamProviders;
import io.netty.resolver.dns.DnsServerAddresses;
import io.netty.util.internal.ClassInitializerUtil;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MacOSDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final Throwable UNAVAILABILITY_CAUSE;
    private volatile Map<String, DnsServerAddresses> currentMappings;
    private final AtomicLong lastRefresh;
    private static final Comparator<DnsResolver> RESOLVER_COMPARATOR = new MacOSDnsServerAddressStreamProvider$1();
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) MacOSDnsServerAddressStreamProvider.class);
    private static final long REFRESH_INTERVAL = RealConnection.IDLE_CONNECTION_HEALTHY_NS;

    static {
        ClassInitializerUtil.tryLoadClasses(MacOSDnsServerAddressStreamProvider.class, byte[].class, String.class);
        try {
            loadNativeLibrary();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        UNAVAILABILITY_CAUSE = th;
    }

    public MacOSDnsServerAddressStreamProvider() {
        ensureAvailability();
        this.currentMappings = retrieveCurrentMappings();
        this.lastRefresh = new AtomicLong(System.nanoTime());
    }

    public static void ensureAvailability() {
        Throwable th = UNAVAILABILITY_CAUSE;
        if (th != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th));
        }
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    private static void loadNativeLibrary() throws Throwable {
        if (!PlatformDependent.isOsx()) {
            uk5.a("Only supported on MacOS/OSX");
            return;
        }
        String str = "netty_resolver_dns_native_macos_" + PlatformDependent.normalizedArch();
        ClassLoader classLoader = PlatformDependent.getClassLoader(MacOSDnsServerAddressStreamProvider.class);
        try {
            NativeLibraryLoader.load(str, classLoader);
        } catch (UnsatisfiedLinkError e) {
            try {
                NativeLibraryLoader.load("netty_resolver_dns_native_macos", classLoader);
                logger.debug("Failed to load {}", str, e);
            } catch (UnsatisfiedLinkError e2) {
                ThrowableUtil.addSuppressed(e, e2);
                throw e;
            }
        }
    }

    private static native DnsResolver[] resolvers();

    private static Map<String, DnsServerAddresses> retrieveCurrentMappings() {
        InetSocketAddress[] inetSocketAddressArrNameservers;
        DnsResolver[] dnsResolverArrResolvers = resolvers();
        if (dnsResolverArrResolvers == null || dnsResolverArrResolvers.length == 0) {
            return Collections.EMPTY_MAP;
        }
        Arrays.sort(dnsResolverArrResolvers, RESOLVER_COMPARATOR);
        HashMap map = new HashMap(dnsResolverArrResolvers.length);
        for (DnsResolver dnsResolver : dnsResolverArrResolvers) {
            if (!"mdns".equalsIgnoreCase(dnsResolver.options()) && (inetSocketAddressArrNameservers = dnsResolver.nameservers()) != null && inetSocketAddressArrNameservers.length != 0) {
                String strDomain = dnsResolver.domain();
                if (strDomain == null) {
                    strDomain = "";
                }
                InetSocketAddress[] inetSocketAddressArrNameservers2 = dnsResolver.nameservers();
                for (int i = 0; i < inetSocketAddressArrNameservers2.length; i++) {
                    InetSocketAddress inetSocketAddress = inetSocketAddressArrNameservers2[i];
                    if (inetSocketAddress.getPort() == 0) {
                        int iPort = dnsResolver.port();
                        if (iPort == 0) {
                            iPort = 53;
                        }
                        inetSocketAddressArrNameservers2[i] = new InetSocketAddress(inetSocketAddress.getAddress(), iPort);
                    }
                }
                map.put(strDomain, DnsServerAddresses.sequential(inetSocketAddressArrNameservers2));
            }
        }
        return map;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
    public DnsServerAddressStream nameServerAddressStream(String str) {
        long j = this.lastRefresh.get();
        Map<String, DnsServerAddresses> mapRetrieveCurrentMappings = this.currentMappings;
        if (System.nanoTime() - j > REFRESH_INTERVAL && this.lastRefresh.compareAndSet(j, System.nanoTime())) {
            mapRetrieveCurrentMappings = retrieveCurrentMappings();
            this.currentMappings = mapRetrieveCurrentMappings;
        }
        String strSubstring = str;
        while (true) {
            int iIndexOf = strSubstring.indexOf(46, 1);
            if (iIndexOf < 0 || iIndexOf == strSubstring.length() - 1) {
                break;
            }
            DnsServerAddresses dnsServerAddresses = mapRetrieveCurrentMappings.get(strSubstring);
            if (dnsServerAddresses != null) {
                return dnsServerAddresses.stream();
            }
            strSubstring = strSubstring.substring(iIndexOf + 1);
        }
        DnsServerAddresses dnsServerAddresses2 = mapRetrieveCurrentMappings.get("");
        return dnsServerAddresses2 != null ? dnsServerAddresses2.stream() : DnsServerAddressStreamProviders.unixDefault().nameServerAddressStream(str);
    }
}
