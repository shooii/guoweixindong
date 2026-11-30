package io.netty.resolver.dns;

import defpackage.b;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.dns.DatagramDnsQueryEncoder;
import io.netty.handler.codec.dns.DatagramDnsResponseDecoder;
import io.netty.handler.codec.dns.DefaultDnsRawRecord;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.TcpDnsQueryEncoder;
import io.netty.resolver.DefaultHostsFileEntriesResolver;
import io.netty.resolver.HostsFileEntriesResolver;
import io.netty.resolver.InetNameResolver;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.util.NetUtil;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.IDN;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver extends InetNameResolver {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final DatagramDnsResponseDecoder DATAGRAM_DECODER;
    private static final DatagramDnsQueryEncoder DATAGRAM_ENCODER;
    private static final UnixResolverOptions DEFAULT_OPTIONS;
    static final ResolvedAddressTypes DEFAULT_RESOLVE_ADDRESS_TYPES;
    static final String[] DEFAULT_SEARCH_DOMAINS;
    private static final InternetProtocolFamily[] IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV4_ONLY_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV6_ONLY_RESOLVED_RECORD_TYPES;
    private static final InternetProtocolFamily[] IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final DnsRecordType[] IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final String LOCALHOST = "localhost";
    private static final InetAddress LOCALHOST_ADDRESS;
    private static final TcpDnsQueryEncoder TCP_ENCODER;
    private static final String WINDOWS_HOST_NAME;
    private final AuthoritativeDnsServerCache authoritativeDnsServerCache;
    final Channel ch;
    final Promise<Channel> channelReadyPromise;
    private final DnsCnameCache cnameCache;
    private final boolean completeOncePreferredResolved;
    private final boolean decodeIdn;
    private final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
    private final DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
    private final HostsFileEntriesResolver hostsFileEntriesResolver;
    private final Map<String, Future<List<InetAddress>>> inflightLookups;
    private final int maxNumConsolidation;
    private final int maxPayloadSize;
    private final int maxQueriesPerResolve;
    private final FastThreadLocal<DnsServerAddressStream> nameServerAddrStream;
    private final Comparator<InetSocketAddress> nameServerComparator;
    private final int ndots;
    private final boolean optResourceEnabled;
    private final InternetProtocolFamily preferredAddressType;
    final DnsQueryContextManager queryContextManager;
    private final long queryTimeoutMillis;
    private final boolean recursionDesired;
    private final DnsCache resolveCache;
    private final DnsRecordType[] resolveRecordTypes;
    private final ResolvedAddressTypes resolvedAddressTypes;
    private final InternetProtocolFamily[] resolvedInternetProtocolFamilies;
    private final String[] searchDomains;
    private final ChannelFactory<? extends SocketChannel> socketChannelFactory;
    private final boolean supportsAAAARecords;
    private final boolean supportsARecords;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DnsNameResolver.class);
    private static final DnsRecord[] EMPTY_ADDITIONALS = new DnsRecord[0];

    static {
        String[] strArr;
        UnixResolverOptions unixResolverOptionsBuild;
        DnsRecordType dnsRecordType = DnsRecordType.A;
        IPV4_ONLY_RESOLVED_RECORD_TYPES = new DnsRecordType[]{dnsRecordType};
        InternetProtocolFamily internetProtocolFamily = InternetProtocolFamily.IPv4;
        IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{internetProtocolFamily};
        DnsRecordType dnsRecordType2 = DnsRecordType.AAAA;
        IPV4_PREFERRED_RESOLVED_RECORD_TYPES = new DnsRecordType[]{dnsRecordType, dnsRecordType2};
        InternetProtocolFamily internetProtocolFamily2 = InternetProtocolFamily.IPv6;
        IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{internetProtocolFamily, internetProtocolFamily2};
        IPV6_ONLY_RESOLVED_RECORD_TYPES = new DnsRecordType[]{dnsRecordType2};
        IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{internetProtocolFamily2};
        IPV6_PREFERRED_RESOLVED_RECORD_TYPES = new DnsRecordType[]{dnsRecordType2, dnsRecordType};
        IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{internetProtocolFamily2, internetProtocolFamily};
        if (NetUtil.isIpV4StackPreferred() || !anyInterfaceSupportsIpV6()) {
            DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV4_ONLY;
            LOCALHOST_ADDRESS = NetUtil.LOCALHOST4;
        } else if (NetUtil.isIpV6AddressesPreferred()) {
            DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV6_PREFERRED;
            LOCALHOST_ADDRESS = NetUtil.LOCALHOST6;
        } else {
            DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV4_PREFERRED;
            LOCALHOST_ADDRESS = NetUtil.LOCALHOST4;
        }
        String hostName = null;
        try {
            if (PlatformDependent.isWindows()) {
                hostName = InetAddress.getLocalHost().getHostName();
            }
        } catch (Exception unused) {
        }
        WINDOWS_HOST_NAME = hostName;
        try {
            strArr = (String[]) (PlatformDependent.isWindows() ? getSearchDomainsHack() : UnixResolverDnsServerAddressStreamProvider.parseEtcResolverSearchDomains()).toArray(new String[0]);
        } catch (Exception unused2) {
            strArr = EmptyArrays.EMPTY_STRINGS;
        }
        DEFAULT_SEARCH_DOMAINS = strArr;
        try {
            unixResolverOptionsBuild = UnixResolverDnsServerAddressStreamProvider.parseEtcResolverOptions();
        } catch (Exception unused3) {
            unixResolverOptionsBuild = UnixResolverOptions.newBuilder().build();
        }
        DEFAULT_OPTIONS = unixResolverOptionsBuild;
        DATAGRAM_DECODER = new DnsNameResolver$1();
        DATAGRAM_ENCODER = new DatagramDnsQueryEncoder();
        TCP_ENCODER = new TcpDnsQueryEncoder();
    }

    public DnsNameResolver(EventLoop eventLoop, ChannelFactory<? extends DatagramChannel> channelFactory, ChannelFactory<? extends SocketChannel> channelFactory2, DnsCache dnsCache, DnsCnameCache dnsCnameCache, AuthoritativeDnsServerCache authoritativeDnsServerCache, SocketAddress socketAddress, DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory, long j, ResolvedAddressTypes resolvedAddressTypes, boolean z, int i, boolean z2, int i2, boolean z3, HostsFileEntriesResolver hostsFileEntriesResolver, DnsServerAddressStreamProvider dnsServerAddressStreamProvider, String[] strArr, int i3, boolean z4, boolean z5, int i4) {
        ChannelFuture channelFutureBind;
        super(eventLoop);
        this.queryContextManager = new DnsQueryContextManager();
        this.nameServerAddrStream = new DnsNameResolver$2(this);
        this.queryTimeoutMillis = j > 0 ? j : TimeUnit.SECONDS.toMillis(DEFAULT_OPTIONS.timeout());
        ResolvedAddressTypes resolvedAddressTypes2 = resolvedAddressTypes != null ? resolvedAddressTypes : DEFAULT_RESOLVE_ADDRESS_TYPES;
        this.resolvedAddressTypes = resolvedAddressTypes2;
        this.recursionDesired = z;
        this.maxQueriesPerResolve = i > 0 ? i : DEFAULT_OPTIONS.attempts();
        this.maxPayloadSize = ObjectUtil.checkPositive(i2, "maxPayloadSize");
        this.optResourceEnabled = z3;
        this.hostsFileEntriesResolver = (HostsFileEntriesResolver) ObjectUtil.checkNotNull(hostsFileEntriesResolver, "hostsFileEntriesResolver");
        this.dnsServerAddressStreamProvider = (DnsServerAddressStreamProvider) ObjectUtil.checkNotNull(dnsServerAddressStreamProvider, "dnsServerAddressStreamProvider");
        this.resolveCache = (DnsCache) ObjectUtil.checkNotNull(dnsCache, "resolveCache");
        this.cnameCache = (DnsCnameCache) ObjectUtil.checkNotNull(dnsCnameCache, "cnameCache");
        this.dnsQueryLifecycleObserverFactory = z2 ? dnsQueryLifecycleObserverFactory instanceof NoopDnsQueryLifecycleObserverFactory ? new LoggingDnsQueryLifeCycleObserverFactory() : new BiDnsQueryLifecycleObserverFactory(new LoggingDnsQueryLifeCycleObserverFactory(), dnsQueryLifecycleObserverFactory) : (DnsQueryLifecycleObserverFactory) ObjectUtil.checkNotNull(dnsQueryLifecycleObserverFactory, "dnsQueryLifecycleObserverFactory");
        this.searchDomains = strArr != null ? (String[]) strArr.clone() : DEFAULT_SEARCH_DOMAINS;
        this.ndots = i3 >= 0 ? i3 : DEFAULT_OPTIONS.ndots();
        this.decodeIdn = z4;
        this.completeOncePreferredResolved = z5;
        this.socketChannelFactory = channelFactory2;
        int i5 = DnsNameResolver$10.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[resolvedAddressTypes2.ordinal()];
        if (i5 == 1) {
            this.supportsAAAARecords = false;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i5 == 2) {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i5 == 3) {
            this.supportsAAAARecords = true;
            this.supportsARecords = false;
            this.resolveRecordTypes = IPV6_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else {
            if (i5 != 4) {
                b.a("Unknown ResolvedAddressTypes ", resolvedAddressTypes);
                throw null;
            }
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        }
        InternetProtocolFamily internetProtocolFamilyPreferredAddressType = preferredAddressType(resolvedAddressTypes2);
        this.preferredAddressType = internetProtocolFamilyPreferredAddressType;
        this.authoritativeDnsServerCache = (AuthoritativeDnsServerCache) ObjectUtil.checkNotNull(authoritativeDnsServerCache, "authoritativeDnsServerCache");
        this.nameServerComparator = new NameServerComparator(internetProtocolFamilyPreferredAddressType.addressType());
        this.maxNumConsolidation = i4;
        if (i4 > 0) {
            this.inflightLookups = new HashMap();
        } else {
            this.inflightLookups = null;
        }
        Bootstrap bootstrap = new Bootstrap();
        bootstrap.group(executor());
        bootstrap.channelFactory(channelFactory);
        Promise<Channel> promiseNewPromise = executor().newPromise();
        this.channelReadyPromise = promiseNewPromise;
        bootstrap.handler(new DnsNameResolver$3(this, new DnsNameResolver$DnsResponseHandler(this, promiseNewPromise)));
        if (socketAddress == null) {
            bootstrap.option(ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION, Boolean.TRUE);
            channelFutureBind = bootstrap.register();
        } else {
            channelFutureBind = bootstrap.bind(socketAddress);
        }
        if (channelFutureBind.isDone()) {
            Throwable thCause = channelFutureBind.cause();
            if (thCause != null) {
                if (thCause instanceof RuntimeException) {
                    throw ((RuntimeException) thCause);
                }
                if (thCause instanceof Error) {
                    throw ((Error) thCause);
                }
                wk0.a("Unable to create / register Channel", thCause);
                throw null;
            }
        } else {
            channelFutureBind.addListener(new DnsNameResolver$4(this));
        }
        Channel channel = channelFutureBind.channel();
        this.ch = channel;
        channel.config().setRecvByteBufAllocator(new FixedRecvByteBufAllocator(i2));
        channel.closeFuture().addListener(new DnsNameResolver$5(this, dnsCache, dnsCnameCache, authoritativeDnsServerCache));
    }

    public static /* synthetic */ InternalLogger access$000() {
        return logger;
    }

    public static /* synthetic */ DnsServerAddressStreamProvider access$100(DnsNameResolver dnsNameResolver) {
        return dnsNameResolver.dnsServerAddressStreamProvider;
    }

    public static /* synthetic */ DnsRecord[] access$1000() {
        return EMPTY_ADDITIONALS;
    }

    public static /* synthetic */ DatagramDnsQueryEncoder access$200() {
        return DATAGRAM_ENCODER;
    }

    public static /* synthetic */ DatagramDnsResponseDecoder access$300() {
        return DATAGRAM_DECODER;
    }

    public static /* synthetic */ void access$400(Promise promise, Throwable th) {
        tryFailure(promise, th);
    }

    public static /* synthetic */ void access$500(DnsNameResolver dnsNameResolver, String str, DnsRecord[] dnsRecordArr, Promise promise, Promise promise2, DnsCache dnsCache, boolean z) {
        dnsNameResolver.doResolveAllUncached0(str, dnsRecordArr, promise, promise2, dnsCache, z);
    }

    public static /* synthetic */ void access$600(DnsNameResolver dnsNameResolver, String str, DnsRecord[] dnsRecordArr, Promise promise, Promise promise2, DnsCache dnsCache, boolean z) {
        dnsNameResolver.resolveNow(str, dnsRecordArr, promise, promise2, dnsCache, z);
    }

    public static /* synthetic */ Map access$700(DnsNameResolver dnsNameResolver) {
        return dnsNameResolver.inflightLookups;
    }

    public static /* synthetic */ ChannelFactory access$800(DnsNameResolver dnsNameResolver) {
        return dnsNameResolver.socketChannelFactory;
    }

    public static /* synthetic */ TcpDnsQueryEncoder access$900() {
        return TCP_ENCODER;
    }

    private static boolean anyInterfaceSupportsIpV6() {
        Iterator<NetworkInterface> it = NetUtil.NETWORK_INTERFACES.iterator();
        while (it.hasNext()) {
            Enumeration<InetAddress> inetAddresses = it.next().getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if ((inetAddressNextElement instanceof Inet6Address) && !inetAddressNextElement.isAnyLocalAddress() && !inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean doResolveAllCached(String str, DnsRecord[] dnsRecordArr, Promise<List<InetAddress>> promise, DnsCache dnsCache, InternetProtocolFamily[] internetProtocolFamilyArr) {
        List<? extends DnsCacheEntry> list = dnsCache.get(str, dnsRecordArr);
        if (list == null || list.isEmpty()) {
            return false;
        }
        Throwable thCause = list.get(0).cause();
        if (thCause != null) {
            tryFailure(promise, thCause);
            return true;
        }
        int size = list.size();
        ArrayList arrayList = null;
        for (InternetProtocolFamily internetProtocolFamily : internetProtocolFamilyArr) {
            for (int i = 0; i < size; i++) {
                DnsCacheEntry dnsCacheEntry = list.get(i);
                if (internetProtocolFamily.addressType().isInstance(dnsCacheEntry.address())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(size);
                    }
                    arrayList.add(dnsCacheEntry.address());
                }
            }
        }
        if (arrayList == null) {
            return false;
        }
        trySuccess(promise, arrayList);
        return true;
    }

    private void doResolveAllUncached(String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z) {
        EventLoop eventLoopExecutor = executor();
        if (eventLoopExecutor.inEventLoop()) {
            doResolveAllUncached0(str, dnsRecordArr, promise, promise2, dnsCache, z);
        } else {
            eventLoopExecutor.execute(new DnsNameResolver$7(this, str, dnsRecordArr, promise, promise2, dnsCache, z));
        }
    }

    private void doResolveAllUncached0(String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z) {
        Map<String, Future<List<InetAddress>>> map = this.inflightLookups;
        if (map != null && (dnsRecordArr == null || dnsRecordArr.length == 0)) {
            Future<List<InetAddress>> future = map.get(str);
            if (future != null) {
                future.addListener(new DnsNameResolver$8(this, promise2, str, dnsRecordArr, promise, dnsCache, z));
                return;
            } else if (this.inflightLookups.size() < this.maxNumConsolidation) {
                this.inflightLookups.put(str, promise2);
                promise2.addListener(new DnsNameResolver$9(this, str));
            }
        }
        resolveNow(str, dnsRecordArr, promise, promise2, dnsCache, z);
    }

    private boolean doResolveCached(String str, DnsRecord[] dnsRecordArr, Promise<InetAddress> promise, DnsCache dnsCache) {
        List<? extends DnsCacheEntry> list = dnsCache.get(str, dnsRecordArr);
        if (list == null || list.isEmpty()) {
            return false;
        }
        Throwable thCause = list.get(0).cause();
        if (thCause != null) {
            tryFailure(promise, thCause);
            return true;
        }
        int size = list.size();
        for (InternetProtocolFamily internetProtocolFamily : this.resolvedInternetProtocolFamilies) {
            for (int i = 0; i < size; i++) {
                DnsCacheEntry dnsCacheEntry = list.get(i);
                if (internetProtocolFamily.addressType().isInstance(dnsCacheEntry.address())) {
                    trySuccess(promise, dnsCacheEntry.address());
                    return true;
                }
            }
        }
        return false;
    }

    private void doResolveUncached(String str, DnsRecord[] dnsRecordArr, Promise<InetAddress> promise, DnsCache dnsCache, boolean z) {
        Promise<List<InetAddress>> promiseNewPromise = executor().newPromise();
        doResolveAllUncached(str, dnsRecordArr, promise, promiseNewPromise, dnsCache, z);
        promiseNewPromise.addListener(new DnsNameResolver$6(this, promise));
    }

    private static List<String> getSearchDomainsHack() throws Exception {
        if (PlatformDependent.javaVersion() >= 9) {
            return Collections.EMPTY_LIST;
        }
        Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
        return (List) cls.getMethod("searchlist", null).invoke(cls.getMethod("open", null).invoke(null, null), null);
    }

    private static String hostname(String str) {
        String ascii = IDN.toASCII(str);
        if (!StringUtil.endsWith(str, '.') || StringUtil.endsWith(ascii, '.')) {
            return ascii;
        }
        return ascii + ".";
    }

    private static boolean isLocalWindowsHost(String str) {
        if (!PlatformDependent.isWindows()) {
            return false;
        }
        if (LOCALHOST.equalsIgnoreCase(str)) {
            return true;
        }
        String str2 = WINDOWS_HOST_NAME;
        return str2 != null && str2.equalsIgnoreCase(str);
    }

    public static boolean isTimeoutError(Throwable th) {
        return th != null && (th.getCause() instanceof DnsNameResolverTimeoutException);
    }

    public static boolean isTransportOrTimeoutError(Throwable th) {
        return th != null && (th.getCause() instanceof DnsNameResolverException);
    }

    private InetAddress loopbackAddress() {
        return preferredAddressType().localhost();
    }

    private InetSocketAddress nextNameServerAddress() {
        return this.nameServerAddrStream.get().next();
    }

    public static InternetProtocolFamily preferredAddressType(ResolvedAddressTypes resolvedAddressTypes) {
        int i = DnsNameResolver$10.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[resolvedAddressTypes.ordinal()];
        if (i == 1 || i == 2) {
            return InternetProtocolFamily.IPv4;
        }
        if (i == 3 || i == 4) {
            return InternetProtocolFamily.IPv6;
        }
        b.a("Unknown ResolvedAddressTypes ", resolvedAddressTypes);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    private Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, Promise<List<DnsRecord>> promise) {
        List<InetAddress> listResolveHostsFileEntries;
        ByteBuf byteBufWrappedBuffer;
        ObjectUtil.checkNotNull(dnsQuestion, "question");
        ObjectUtil.checkNotNull(promise, "promise");
        DnsRecordType dnsRecordTypeType = dnsQuestion.type();
        String strName = dnsQuestion.name();
        if ((dnsRecordTypeType == DnsRecordType.A || dnsRecordTypeType == DnsRecordType.AAAA) && (listResolveHostsFileEntries = resolveHostsFileEntries(strName)) != null) {
            ArrayList arrayList = new ArrayList();
            for (InetAddress inetAddress : listResolveHostsFileEntries) {
                if (inetAddress instanceof Inet4Address) {
                    if (dnsRecordTypeType == DnsRecordType.A) {
                        byteBufWrappedBuffer = Unpooled.wrappedBuffer(inetAddress.getAddress());
                    } else {
                        byteBufWrappedBuffer = null;
                    }
                } else if ((inetAddress instanceof Inet6Address) && dnsRecordTypeType == DnsRecordType.AAAA) {
                    byteBufWrappedBuffer = Unpooled.wrappedBuffer(inetAddress.getAddress());
                } else {
                    byteBufWrappedBuffer = null;
                }
                ByteBuf byteBuf = byteBufWrappedBuffer;
                if (byteBuf != null) {
                    arrayList.add(new DefaultDnsRawRecord(strName, dnsRecordTypeType, 86400L, byteBuf));
                }
            }
            if (!arrayList.isEmpty()) {
                trySuccess(promise, arrayList);
                return promise;
            }
        }
        new DnsRecordResolveContext(this, promise, dnsQuestion, dnsRecordArr, this.dnsServerAddressStreamProvider.nameServerAddressStream(strName), this.maxQueriesPerResolve).resolve(promise);
        return promise;
    }

    private List<InetAddress> resolveHostsFileEntries(String str) {
        List<InetAddress> listSingletonList;
        HostsFileEntriesResolver hostsFileEntriesResolver = this.hostsFileEntriesResolver;
        if (hostsFileEntriesResolver == null) {
            return null;
        }
        if (hostsFileEntriesResolver instanceof DefaultHostsFileEntriesResolver) {
            listSingletonList = ((DefaultHostsFileEntriesResolver) hostsFileEntriesResolver).addresses(str, this.resolvedAddressTypes);
        } else {
            InetAddress inetAddressAddress = hostsFileEntriesResolver.address(str, this.resolvedAddressTypes);
            listSingletonList = inetAddressAddress != null ? Collections.singletonList(inetAddressAddress) : null;
        }
        return (listSingletonList == null && isLocalWindowsHost(str)) ? Collections.singletonList(LOCALHOST_ADDRESS) : listSingletonList;
    }

    private InetAddress resolveHostsFileEntry(String str) {
        HostsFileEntriesResolver hostsFileEntriesResolver = this.hostsFileEntriesResolver;
        if (hostsFileEntriesResolver == null) {
            return null;
        }
        InetAddress inetAddressAddress = hostsFileEntriesResolver.address(str, this.resolvedAddressTypes);
        return (inetAddressAddress == null && isLocalWindowsHost(str)) ? LOCALHOST_ADDRESS : inetAddressAddress;
    }

    private void resolveNow(String str, DnsRecord[] dnsRecordArr, Promise<?> promise, Promise<List<InetAddress>> promise2, DnsCache dnsCache, boolean z) {
        new DnsAddressResolveContext(this, promise, str, dnsRecordArr, this.dnsServerAddressStreamProvider.nameServerAddressStream(str), this.maxQueriesPerResolve, dnsCache, this.authoritativeDnsServerCache, z).resolve(promise2);
    }

    private static DnsRecord[] toArray(Iterable<DnsRecord> iterable, boolean z) {
        ObjectUtil.checkNotNull(iterable, "additionals");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            Iterator<DnsRecord> it = iterable.iterator();
            while (it.hasNext()) {
                validateAdditional(it.next(), z);
            }
            return (DnsRecord[]) collection.toArray(new DnsRecord[collection.size()]);
        }
        Iterator<DnsRecord> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return EMPTY_ADDITIONALS;
        }
        ArrayList arrayList = new ArrayList();
        do {
            DnsRecord next = it2.next();
            validateAdditional(next, z);
            arrayList.add(next);
        } while (it2.hasNext());
        return (DnsRecord[]) arrayList.toArray(new DnsRecord[arrayList.size()]);
    }

    private static void tryFailure(Promise<?> promise, Throwable th) {
        if (promise.tryFailure(th)) {
            return;
        }
        logger.trace("Failed to notify failure to a promise: {}", promise, th);
    }

    public static <T> boolean trySuccess(Promise<T> promise, T t) {
        boolean zTrySuccess = promise.trySuccess(t);
        if (!zTrySuccess) {
            logger.trace("Failed to notify success ({}) to a promise: {}", t, promise);
        }
        return zTrySuccess;
    }

    private static void validateAdditional(DnsRecord dnsRecord, boolean z) {
        ObjectUtil.checkNotNull(dnsRecord, "record");
        if (z && (dnsRecord instanceof DnsRawRecord)) {
            b.a("DnsRawRecord implementations not allowed: ", dnsRecord);
        }
    }

    public AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.authoritativeDnsServerCache;
    }

    @Override // io.netty.resolver.SimpleNameResolver, io.netty.resolver.NameResolver, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.ch.isOpen()) {
            this.ch.close();
        }
    }

    public DnsCnameCache cnameCache() {
        return this.cnameCache;
    }

    public final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory() {
        return this.dnsQueryLifecycleObserverFactory;
    }

    public void doResolve(String str, DnsRecord[] dnsRecordArr, Promise<InetAddress> promise, DnsCache dnsCache) throws Exception {
        if (str == null || str.isEmpty()) {
            promise.setSuccess(loopbackAddress());
            return;
        }
        InetAddress inetAddressCreateInetAddressFromIpAddressString = NetUtil.createInetAddressFromIpAddressString(str);
        if (inetAddressCreateInetAddressFromIpAddressString != null) {
            promise.setSuccess(inetAddressCreateInetAddressFromIpAddressString);
            return;
        }
        String strHostname = hostname(str);
        InetAddress inetAddressResolveHostsFileEntry = resolveHostsFileEntry(strHostname);
        if (inetAddressResolveHostsFileEntry != null) {
            promise.setSuccess(inetAddressResolveHostsFileEntry);
        } else {
            if (doResolveCached(strHostname, dnsRecordArr, promise, dnsCache)) {
                return;
            }
            doResolveUncached(strHostname, dnsRecordArr, promise, dnsCache, this.completeOncePreferredResolved);
        }
    }

    public void doResolveAll(String str, DnsRecord[] dnsRecordArr, Promise<List<InetAddress>> promise, DnsCache dnsCache) throws Exception {
        if (str == null || str.isEmpty()) {
            promise.setSuccess(Collections.singletonList(loopbackAddress()));
            return;
        }
        InetAddress inetAddressCreateInetAddressFromIpAddressString = NetUtil.createInetAddressFromIpAddressString(str);
        if (inetAddressCreateInetAddressFromIpAddressString != null) {
            promise.setSuccess(Collections.singletonList(inetAddressCreateInetAddressFromIpAddressString));
            return;
        }
        String strHostname = hostname(str);
        List<InetAddress> listResolveHostsFileEntries = resolveHostsFileEntries(strHostname);
        if (listResolveHostsFileEntries != null) {
            promise.setSuccess(listResolveHostsFileEntries);
        } else {
            if (doResolveAllCached(strHostname, dnsRecordArr, promise, dnsCache, this.resolvedInternetProtocolFamilies)) {
                return;
            }
            doResolveAllUncached(strHostname, dnsRecordArr, promise, promise, dnsCache, this.completeOncePreferredResolved);
        }
    }

    public EventLoop executor() {
        return super.mo107executor();
    }

    public final void flushQueries() {
        this.ch.flush();
    }

    public HostsFileEntriesResolver hostsFileEntriesResolver() {
        return this.hostsFileEntriesResolver;
    }

    public final boolean isDecodeIdn() {
        return this.decodeIdn;
    }

    public boolean isOptResourceEnabled() {
        return this.optResourceEnabled;
    }

    public boolean isRecursionDesired() {
        return this.recursionDesired;
    }

    public int maxPayloadSize() {
        return this.maxPayloadSize;
    }

    public int maxQueriesPerResolve() {
        return this.maxQueriesPerResolve;
    }

    public final int ndots() {
        return this.ndots;
    }

    public final DnsServerAddressStream newNameServerAddressStream(String str) {
        return this.dnsServerAddressStreamProvider.nameServerAddressStream(str);
    }

    public DnsServerAddressStream newRedirectDnsServerStream(String str, List<InetSocketAddress> list) {
        DnsServerAddressStream dnsServerAddressStream = authoritativeDnsServerCache().get(str);
        if (dnsServerAddressStream != null && dnsServerAddressStream.size() != 0) {
            return dnsServerAddressStream;
        }
        Collections.sort(list, this.nameServerComparator);
        return new SequentialDnsServerAddressStream(list, 0);
    }

    public InetSocketAddress newRedirectServerAddress(InetAddress inetAddress) {
        return new InetSocketAddress(inetAddress, 53);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return query0(inetSocketAddress, dnsQuestion, toArray(iterable, false), true, this.ch.newPromise(), this.ch.eventLoop().newPromise());
    }

    public final Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query0(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, boolean z, ChannelPromise channelPromise, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promiseCast = cast((Promise) ObjectUtil.checkNotNull(promise, "promise"));
        try {
            new DatagramDnsQueryContext(this, inetSocketAddress, dnsQuestion, dnsRecordArr, promiseCast).query(z, channelPromise);
            return promiseCast;
        } catch (Exception e) {
            return promiseCast.setFailure(e);
        }
    }

    public long queryTimeoutMillis() {
        return this.queryTimeoutMillis;
    }

    public final Future<InetAddress> resolve(String str, Iterable<DnsRecord> iterable, Promise<InetAddress> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolve(str, toArray(iterable, true), promise, this.resolveCache);
            return promise;
        } catch (Exception e) {
            return promise.setFailure(e);
        }
    }

    public DnsCache resolveCache() {
        return this.resolveCache;
    }

    public final DnsRecordType[] resolveRecordTypes() {
        return this.resolveRecordTypes;
    }

    public ResolvedAddressTypes resolvedAddressTypes() {
        return this.resolvedAddressTypes;
    }

    public InternetProtocolFamily[] resolvedInternetProtocolFamiliesUnsafe() {
        return this.resolvedInternetProtocolFamilies;
    }

    public final String[] searchDomains() {
        return this.searchDomains;
    }

    public final boolean supportsAAAARecords() {
        return this.supportsAAAARecords;
    }

    public final boolean supportsARecords() {
        return this.supportsARecords;
    }

    @Override // io.netty.resolver.SimpleNameResolver
    /* JADX INFO: renamed from: executor, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ EventExecutor mo107executor() {
        return executor();
    }

    public final Future<InetAddress> resolve(String str, Iterable<DnsRecord> iterable) {
        return resolve(str, iterable, executor().newPromise());
    }

    private static Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> cast(Promise<?> promise) {
        return promise;
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return query(nextNameServerAddress(), dnsQuestion, iterable);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return query(nextNameServerAddress(), dnsQuestion, Collections.EMPTY_LIST, promise);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion) {
        return query0(inetSocketAddress, dnsQuestion, EMPTY_ADDITIONALS, true, this.ch.newPromise(), this.ch.eventLoop().newPromise());
    }

    public final InternetProtocolFamily preferredAddressType() {
        return this.preferredAddressType;
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion dnsQuestion) {
        return query(nextNameServerAddress(), dnsQuestion);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return query0(inetSocketAddress, dnsQuestion, EMPTY_ADDITIONALS, true, this.ch.newPromise(), promise);
    }

    public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promise) {
        return query0(inetSocketAddress, dnsQuestion, toArray(iterable, false), true, this.ch.newPromise(), promise);
    }

    @Override // io.netty.resolver.SimpleNameResolver
    public void doResolve(String str, Promise<InetAddress> promise) throws Exception {
        doResolve(str, EMPTY_ADDITIONALS, promise, this.resolveCache);
    }

    @Deprecated
    public DnsNameResolver(EventLoop eventLoop, ChannelFactory<? extends DatagramChannel> channelFactory, DnsCache dnsCache, AuthoritativeDnsServerCache authoritativeDnsServerCache, DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory, long j, ResolvedAddressTypes resolvedAddressTypes, boolean z, int i, boolean z2, int i2, boolean z3, HostsFileEntriesResolver hostsFileEntriesResolver, DnsServerAddressStreamProvider dnsServerAddressStreamProvider, String[] strArr, int i3, boolean z4) {
        this(eventLoop, channelFactory, null, dnsCache, NoopDnsCnameCache.INSTANCE, authoritativeDnsServerCache, dnsQueryLifecycleObserverFactory, j, resolvedAddressTypes, z, i, z2, i2, z3, hostsFileEntriesResolver, dnsServerAddressStreamProvider, strArr, i3, z4, false);
    }

    public DnsNameResolver(EventLoop eventLoop, ChannelFactory<? extends DatagramChannel> channelFactory, ChannelFactory<? extends SocketChannel> channelFactory2, DnsCache dnsCache, DnsCnameCache dnsCnameCache, AuthoritativeDnsServerCache authoritativeDnsServerCache, DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory, long j, ResolvedAddressTypes resolvedAddressTypes, boolean z, int i, boolean z2, int i2, boolean z3, HostsFileEntriesResolver hostsFileEntriesResolver, DnsServerAddressStreamProvider dnsServerAddressStreamProvider, String[] strArr, int i3, boolean z4, boolean z5) {
        this(eventLoop, channelFactory, channelFactory2, dnsCache, dnsCnameCache, authoritativeDnsServerCache, null, dnsQueryLifecycleObserverFactory, j, resolvedAddressTypes, z, i, z2, i2, z3, hostsFileEntriesResolver, dnsServerAddressStreamProvider, strArr, i3, z4, z5, 0);
    }

    @Deprecated
    public DnsNameResolver(EventLoop eventLoop, ChannelFactory<? extends DatagramChannel> channelFactory, DnsCache dnsCache, DnsCache dnsCache2, DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory, long j, ResolvedAddressTypes resolvedAddressTypes, boolean z, int i, boolean z2, int i2, boolean z3, HostsFileEntriesResolver hostsFileEntriesResolver, DnsServerAddressStreamProvider dnsServerAddressStreamProvider, String[] strArr, int i3, boolean z4) {
        this(eventLoop, channelFactory, dnsCache, new AuthoritativeDnsServerCacheAdapter(dnsCache2), dnsQueryLifecycleObserverFactory, j, resolvedAddressTypes, z, i, z2, i2, z3, hostsFileEntriesResolver, dnsServerAddressStreamProvider, strArr, i3, z4);
    }

    @Override // io.netty.resolver.SimpleNameResolver
    public void doResolveAll(String str, Promise<List<InetAddress>> promise) throws Exception {
        doResolveAll(str, EMPTY_ADDITIONALS, promise, this.resolveCache);
    }

    public final Future<List<InetAddress>> resolveAll(String str, Iterable<DnsRecord> iterable, Promise<List<InetAddress>> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        try {
            doResolveAll(str, toArray(iterable, true), promise, this.resolveCache);
            return promise;
        } catch (Exception e) {
            return promise.setFailure(e);
        }
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion) {
        return resolveAll(dnsQuestion, EMPTY_ADDITIONALS, executor().newPromise());
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable) {
        return resolveAll(dnsQuestion, iterable, executor().newPromise());
    }

    public final Future<List<DnsRecord>> resolveAll(DnsQuestion dnsQuestion, Iterable<DnsRecord> iterable, Promise<List<DnsRecord>> promise) {
        return resolveAll(dnsQuestion, toArray(iterable, true), promise);
    }

    public final Future<List<InetAddress>> resolveAll(String str, Iterable<DnsRecord> iterable) {
        return resolveAll(str, iterable, executor().newPromise());
    }
}
