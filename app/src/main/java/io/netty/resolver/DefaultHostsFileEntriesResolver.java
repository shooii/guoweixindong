package io.netty.resolver;

import defpackage.b;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHostsFileEntriesResolver implements HostsFileEntriesResolver {
    private static final long DEFAULT_REFRESH_INTERVAL;
    private static final InternalLogger logger;
    private final HostsFileEntriesProvider$Parser hostsFileParser;
    private volatile Map<String, List<InetAddress>> inet4Entries;
    private volatile Map<String, List<InetAddress>> inet6Entries;
    private final AtomicLong lastRefresh;
    private final long refreshInterval;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) DefaultHostsFileEntriesResolver.class);
        logger = internalLoggerFactory;
        long j = SystemPropertyUtil.getLong("io.netty.hostsFileRefreshInterval", 0L);
        DEFAULT_REFRESH_INTERVAL = j;
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-Dio.netty.hostsFileRefreshInterval: {}", Long.valueOf(j));
        }
    }

    public DefaultHostsFileEntriesResolver(HostsFileEntriesProvider$Parser hostsFileEntriesProvider$Parser, long j) {
        this.lastRefresh = new AtomicLong(System.nanoTime());
        this.hostsFileParser = hostsFileEntriesProvider$Parser;
        this.refreshInterval = ObjectUtil.checkPositiveOrZero(j, "refreshInterval");
        HostsFileEntriesProvider entries = parseEntries(hostsFileEntriesProvider$Parser);
        this.inet4Entries = entries.ipv4Entries();
        this.inet6Entries = entries.ipv6Entries();
    }

    private static List<InetAddress> allAddresses(List<InetAddress> list, List<InetAddress> list2) {
        ArrayList arrayList = new ArrayList(list.size() + (list2 == null ? 0 : list2.size()));
        arrayList.addAll(list);
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    private void ensureHostsFileEntriesAreFresh() {
        long j = this.refreshInterval;
        if (j == 0) {
            return;
        }
        long j2 = this.lastRefresh.get();
        long jNanoTime = System.nanoTime();
        if (jNanoTime - j2 <= j || !this.lastRefresh.compareAndSet(j2, jNanoTime)) {
            return;
        }
        HostsFileEntriesProvider entries = parseEntries(this.hostsFileParser);
        this.inet4Entries = entries.ipv4Entries();
        this.inet6Entries = entries.ipv6Entries();
    }

    private static InetAddress firstAddress(List<InetAddress> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private static HostsFileEntriesProvider parseEntries(HostsFileEntriesProvider$Parser hostsFileEntriesProvider$Parser) {
        return PlatformDependent.isWindows() ? hostsFileEntriesProvider$Parser.parseSilently(Charset.defaultCharset(), CharsetUtil.UTF_16, CharsetUtil.UTF_8) : hostsFileEntriesProvider$Parser.parseSilently();
    }

    @Override // io.netty.resolver.HostsFileEntriesResolver
    public InetAddress address(String str, ResolvedAddressTypes resolvedAddressTypes) {
        return firstAddress(addresses(str, resolvedAddressTypes));
    }

    public List<InetAddress> addresses(String str, ResolvedAddressTypes resolvedAddressTypes) {
        String strNormalize = normalize(str);
        ensureHostsFileEntriesAreFresh();
        int i = DefaultHostsFileEntriesResolver$1.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[resolvedAddressTypes.ordinal()];
        if (i == 1) {
            return this.inet4Entries.get(strNormalize);
        }
        if (i == 2) {
            return this.inet6Entries.get(strNormalize);
        }
        if (i == 3) {
            List<InetAddress> list = this.inet4Entries.get(strNormalize);
            Map<String, List<InetAddress>> map = this.inet6Entries;
            return list != null ? allAddresses(list, map.get(strNormalize)) : map.get(strNormalize);
        }
        if (i != 4) {
            b.a("Unknown ResolvedAddressTypes ", resolvedAddressTypes);
            return null;
        }
        List<InetAddress> list2 = this.inet6Entries.get(strNormalize);
        Map<String, List<InetAddress>> map2 = this.inet4Entries;
        return list2 != null ? allAddresses(list2, map2.get(strNormalize)) : map2.get(strNormalize);
    }

    public String normalize(String str) {
        return str.toLowerCase(Locale.ENGLISH);
    }

    public DefaultHostsFileEntriesResolver() {
        this(HostsFileEntriesProvider.parser(), DEFAULT_REFRESH_INTERVAL);
    }
}
