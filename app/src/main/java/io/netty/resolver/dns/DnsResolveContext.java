package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class DnsResolveContext<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final DnsRecord[] additionals;
    private int allowedQueries;
    private boolean completeEarly;
    private final int dnsClass;
    private final DnsRecordType[] expectedTypes;
    private List<T> finalResult;
    private final String hostname;
    private final DnsServerAddressStream nameServerAddrs;
    private final Promise<?> originalPromise;
    final DnsNameResolver parent;
    private final Set<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> queriesInProgress = Collections.newSetFromMap(new IdentityHashMap());
    private boolean triedCNAME;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DnsResolveContext.class);
    private static final RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION = DnsResolveContext$DnsResolveContextException.newStatic("No answer found and NXDOMAIN response code returned", DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION = DnsResolveContext$DnsResolveContextException.newStatic("No matching CNAME record found", DnsResolveContext.class, "onResponseCNAME(..)");
    private static final RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION = DnsResolveContext$DnsResolveContextException.newStatic("No matching record type found", DnsResolveContext.class, "onResponseAorAAAA(..)");
    private static final RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION = DnsResolveContext$DnsResolveContextException.newStatic("Response type was unrecognized", DnsResolveContext.class, "onResponse(..)");
    private static final RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION = DnsResolveContext$DnsResolveContextException.newStatic("No name servers returned an answer", DnsResolveContext.class, "tryToFinishResolve(..)");

    public DnsResolveContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i2) {
        this.parent = dnsNameResolver;
        this.originalPromise = promise;
        this.hostname = str;
        this.dnsClass = i;
        this.expectedTypes = dnsRecordTypeArr;
        this.additionals = dnsRecordArr;
        this.nameServerAddrs = (DnsServerAddressStream) ObjectUtil.checkNotNull(dnsServerAddressStream, "nameServerAddrs");
        this.allowedQueries = i2;
    }

    public static /* synthetic */ String access$000(DnsResolveContext dnsResolveContext) {
        return dnsResolveContext.hostname;
    }

    public static /* synthetic */ DnsRecordType[] access$100(DnsResolveContext dnsResolveContext) {
        return dnsResolveContext.expectedTypes;
    }

    public static /* synthetic */ void access$200(DnsResolveContext dnsResolveContext, String str, Promise promise) throws Throwable {
        dnsResolveContext.internalResolve(str, promise);
    }

    public static /* synthetic */ Set access$300(DnsResolveContext dnsResolveContext) {
        return dnsResolveContext.queriesInProgress;
    }

    public static /* synthetic */ int access$400(DnsResolveContext dnsResolveContext) {
        return dnsResolveContext.allowedQueries;
    }

    public static /* synthetic */ void access$500(DnsResolveContext dnsResolveContext, DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, AddressedEnvelope addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise promise) {
        dnsResolveContext.onResponse(dnsServerAddressStream, i, dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise);
    }

    public static /* synthetic */ DnsQueryLifecycleObserver access$600(DnsResolveContext dnsResolveContext, DnsQuestion dnsQuestion) {
        return dnsResolveContext.newDnsQueryLifecycleObserver(dnsQuestion);
    }

    public static /* synthetic */ void access$700(DnsResolveContext dnsResolveContext, DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, boolean z, Promise promise, Throwable th) {
        dnsResolveContext.query(dnsServerAddressStream, i, dnsQuestion, dnsQueryLifecycleObserver, z, promise, th);
    }

    public static /* synthetic */ void access$800(DnsResolveContext dnsResolveContext, DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise promise, Throwable th) {
        dnsResolveContext.tryToFinishResolve(dnsServerAddressStream, i, dnsQuestion, dnsQueryLifecycleObserver, promise, th);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b A[PHI: r1
  0x002b: PHI (r1v2 java.util.HashMap) = (r1v1 java.util.HashMap), (r1v1 java.util.HashMap), (r1v1 java.util.HashMap), (r1v4 java.util.HashMap) binds: [B:5:0x0016, B:8:0x001b, B:11:0x0029, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    private static Map<String, String> buildAliasMap(DnsResponse dnsResponse, DnsCnameCache dnsCnameCache, EventLoop eventLoop) {
        DnsCnameCache dnsCnameCache2;
        EventLoop eventLoop2;
        String strDecodeDomainName;
        int iCount = dnsResponse.count(DnsSection.ANSWER);
        HashMap map = null;
        int i = 0;
        while (i < iCount) {
            ByteBufHolder byteBufHolderRecordAt = dnsResponse.recordAt(DnsSection.ANSWER, i);
            if (byteBufHolderRecordAt.type() == DnsRecordType.CNAME && (byteBufHolderRecordAt instanceof DnsRawRecord) && (strDecodeDomainName = decodeDomainName(byteBufHolderRecordAt.content())) != null) {
                if (map == null) {
                    map = new HashMap(Math.min(8, iCount));
                }
                String strName = byteBufHolderRecordAt.name();
                Locale locale = Locale.US;
                String lowerCase = strName.toLowerCase(locale);
                String lowerCase2 = strDecodeDomainName.toLowerCase(locale);
                String strHostnameWithDot = hostnameWithDot(lowerCase);
                String strHostnameWithDot2 = hostnameWithDot(lowerCase2);
                if (strHostnameWithDot.equalsIgnoreCase(strHostnameWithDot2)) {
                    dnsCnameCache2 = dnsCnameCache;
                    eventLoop2 = eventLoop;
                } else {
                    dnsCnameCache2 = dnsCnameCache;
                    eventLoop2 = eventLoop;
                    dnsCnameCache2.cache(strHostnameWithDot, strHostnameWithDot2, byteBufHolderRecordAt.timeToLive(), eventLoop2);
                    map.put(lowerCase, lowerCase2);
                }
            } else {
                dnsCnameCache2 = dnsCnameCache;
                eventLoop2 = eventLoop;
            }
            i++;
            dnsCnameCache = dnsCnameCache2;
            eventLoop = eventLoop2;
        }
        return map != null ? map : Collections.EMPTY_MAP;
    }

    private static void checkCnameLoop(String str, String str2, String str3) throws UnknownHostException {
        if (str2.equals(str3)) {
            throw new UnknownHostException("CNAME loop detected for '" + str + '\'');
        }
    }

    public static String cnameResolveFromCache(DnsCnameCache dnsCnameCache, String str) throws UnknownHostException {
        String str2 = dnsCnameCache.get(hostnameWithDot(str));
        if (str2 == null) {
            return str;
        }
        String str3 = dnsCnameCache.get(hostnameWithDot(str2));
        if (str3 == null) {
            return str2;
        }
        checkCnameLoop(str, str2, str3);
        return cnameResolveFromCacheLoop(dnsCnameCache, str, str2, str3);
    }

    private static String cnameResolveFromCacheLoop(DnsCnameCache dnsCnameCache, String str, String str2, String str3) throws UnknownHostException {
        boolean z = false;
        while (true) {
            String str4 = dnsCnameCache.get(hostnameWithDot(str3));
            if (str4 == null) {
                return str3;
            }
            checkCnameLoop(str, str2, str4);
            if (z) {
                str2 = dnsCnameCache.get(str2);
            }
            z = !z;
            str3 = str4;
        }
    }

    public static String decodeDomainName(ByteBuf byteBuf) {
        byteBuf.markReaderIndex();
        try {
            return DefaultDnsRecordDecoder.decodeName(byteBuf);
        } catch (CorruptedFrameException unused) {
            return null;
        } finally {
            byteBuf.resetReaderIndex();
        }
    }

    private static DnsResolveContext$AuthoritativeNameServerList extractAuthoritativeNameServers(String str, DnsResponse dnsResponse) {
        int iCount = dnsResponse.count(DnsSection.AUTHORITY);
        if (iCount == 0) {
            return null;
        }
        DnsResolveContext$AuthoritativeNameServerList dnsResolveContext$AuthoritativeNameServerList = new DnsResolveContext$AuthoritativeNameServerList(str);
        for (int i = 0; i < iCount; i++) {
            dnsResolveContext$AuthoritativeNameServerList.add(dnsResponse.recordAt(DnsSection.AUTHORITY, i));
        }
        if (dnsResolveContext$AuthoritativeNameServerList.isEmpty()) {
            return null;
        }
        return dnsResolveContext$AuthoritativeNameServerList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void finishResolve(Promise<List<T>> promise, Throwable th) {
        if (!this.completeEarly && !this.queriesInProgress.isEmpty()) {
            Iterator<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> it = this.queriesInProgress.iterator();
            while (it.hasNext()) {
                Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> next = it.next();
                it.remove();
                next.cancel(false);
            }
        }
        if (this.finalResult != null) {
            if (promise.isDone()) {
                return;
            }
            List<T> listFilterResults = filterResults(this.finalResult);
            this.finalResult = Collections.EMPTY_LIST;
            if (DnsNameResolver.trySuccess(promise, listFilterResults)) {
                return;
            }
            Iterator<T> it2 = listFilterResults.iterator();
            while (it2.hasNext()) {
                ReferenceCountUtil.safeRelease(it2.next());
            }
            return;
        }
        int iMaxQueriesPerResolve = this.parent.maxQueriesPerResolve();
        int i = iMaxQueriesPerResolve - this.allowedQueries;
        StringBuilder sb = new StringBuilder(64);
        sb.append("Failed to resolve '");
        sb.append(this.hostname);
        sb.append("' ");
        sb.append(Arrays.toString(this.expectedTypes));
        if (i > 1) {
            if (i < iMaxQueriesPerResolve) {
                sb.append(" after ");
                sb.append(i);
                sb.append(" queries ");
            } else {
                sb.append(". Exceeded max queries per resolve ");
                sb.append(iMaxQueriesPerResolve);
                sb.append(' ');
            }
        }
        UnknownHostException unknownHostException = new UnknownHostException(sb.toString());
        if (th == null) {
            cache(this.hostname, this.additionals, unknownHostException);
        } else {
            unknownHostException.initCause(th);
        }
        promise.tryFailure(unknownHostException);
    }

    private void followCname(DnsQuestion dnsQuestion, String str, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            String strCnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            DnsServerAddressStream nameServers = getNameServers(strCnameResolveFromCache);
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(strCnameResolveFromCache, dnsQuestion.type(), this.dnsClass);
            query(nameServers, 0, defaultDnsQuestion, dnsQueryLifecycleObserver.queryCNAMEd(defaultDnsQuestion), true, promise, null);
        } catch (Throwable th) {
            dnsQueryLifecycleObserver.queryFailed(th);
            PlatformDependent.throwException(th);
        }
    }

    private DnsServerAddressStream getNameServers(String str) {
        DnsServerAddressStream nameServersFromCache = getNameServersFromCache(str);
        if (nameServersFromCache == null) {
            return str.equals(this.hostname) ? this.nameServerAddrs.duplicate() : this.parent.newNameServerAddressStream(str);
        }
        return nameServersFromCache;
    }

    private DnsServerAddressStream getNameServersFromCache(String str) {
        DnsServerAddressStream dnsServerAddressStream;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (str.charAt(length - 1) != '.') {
            str = str.concat(".");
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == str.length() - 1) {
            return null;
        }
        do {
            str = str.substring(iIndexOf + 1);
            iIndexOf = str.indexOf(46);
            if (iIndexOf <= 0 || iIndexOf == str.length() - 1) {
                return null;
            }
            dnsServerAddressStream = authoritativeDnsServerCache().get(str);
        } while (dnsServerAddressStream == null);
        return dnsServerAddressStream;
    }

    private boolean handleRedirect(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        DnsResolveContext$AuthoritativeNameServerList dnsResolveContext$AuthoritativeNameServerListExtractAuthoritativeNameServers;
        DnsResponse dnsResponse = (DnsResponse) addressedEnvelope.content();
        if (dnsResponse.count(DnsSection.ANSWER) == 0 && (dnsResolveContext$AuthoritativeNameServerListExtractAuthoritativeNameServers = extractAuthoritativeNameServers(dnsQuestion.name(), dnsResponse)) != null) {
            int iCount = dnsResponse.count(DnsSection.ADDITIONAL);
            AuthoritativeDnsServerCache authoritativeDnsServerCache = authoritativeDnsServerCache();
            for (int i = 0; i < iCount; i++) {
                DnsRecord dnsRecordRecordAt = dnsResponse.recordAt(DnsSection.ADDITIONAL, i);
                if ((dnsRecordRecordAt.type() != DnsRecordType.A || this.parent.supportsARecords()) && (dnsRecordRecordAt.type() != DnsRecordType.AAAA || this.parent.supportsAAAARecords())) {
                    dnsResolveContext$AuthoritativeNameServerListExtractAuthoritativeNameServers.handleWithAdditional(this.parent, dnsRecordRecordAt, authoritativeDnsServerCache);
                }
            }
            dnsResolveContext$AuthoritativeNameServerListExtractAuthoritativeNameServers.handleWithoutAdditionals(this.parent, resolveCache(), authoritativeDnsServerCache);
            DnsServerAddressStream dnsServerAddressStreamNewRedirectDnsServerStream = this.parent.newRedirectDnsServerStream(dnsQuestion.name(), dnsResolveContext$AuthoritativeNameServerListExtractAuthoritativeNameServers.addressList());
            if (dnsServerAddressStreamNewRedirectDnsServerStream != null) {
                query(dnsServerAddressStreamNewRedirectDnsServerStream, 0, dnsQuestion, dnsQueryLifecycleObserver.queryRedirected(new DnsResolveContext$DnsAddressStreamList(dnsServerAddressStreamNewRedirectDnsServerStream)), true, promise, null);
                return true;
            }
        }
        return false;
    }

    private boolean hasNDots() {
        int i = 0;
        for (int length = this.hostname.length() - 1; length >= 0; length--) {
            if (this.hostname.charAt(length) == '.' && (i = i + 1) >= this.parent.ndots()) {
                return true;
            }
        }
        return false;
    }

    private static String hostnameWithDot(String str) {
        if (StringUtil.endsWith(str, '.')) {
            return str;
        }
        return str + '.';
    }

    private void internalResolve(String str, Promise<List<T>> promise) throws Throwable {
        DnsResolveContext<T> dnsResolveContext;
        Throwable th;
        DnsNameResolver dnsNameResolver;
        try {
            String strCnameResolveFromCache = cnameResolveFromCache(cnameCache(), str);
            try {
                DnsServerAddressStream nameServers = getNameServers(strCnameResolveFromCache);
                int length = this.expectedTypes.length - 1;
                int i = 0;
                while (true) {
                    DnsRecordType[] dnsRecordTypeArr = this.expectedTypes;
                    if (i < length) {
                        try {
                            DnsRecordType dnsRecordType = dnsRecordTypeArr[i];
                            dnsResolveContext = this;
                            Promise<List<T>> promise2 = promise;
                            try {
                                if (!dnsResolveContext.query(strCnameResolveFromCache, dnsRecordType, nameServers.duplicate(), false, promise2)) {
                                    dnsNameResolver = dnsResolveContext.parent;
                                    break;
                                } else {
                                    i++;
                                    this = dnsResolveContext;
                                    promise = promise2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                dnsResolveContext.parent.flushQueries();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            DnsResolveContext<T> dnsResolveContext2 = this;
                            th = th3;
                            dnsResolveContext = dnsResolveContext2;
                        }
                    } else {
                        Promise<List<T>> promise3 = promise;
                        DnsResolveContext<T> dnsResolveContext3 = this;
                        try {
                            DnsRecordType dnsRecordType2 = dnsRecordTypeArr[length];
                            dnsResolveContext = dnsResolveContext3;
                            try {
                                dnsResolveContext.query(strCnameResolveFromCache, dnsRecordType2, nameServers, false, promise3);
                                dnsNameResolver = dnsResolveContext.parent;
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                                dnsResolveContext.parent.flushQueries();
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            dnsResolveContext = dnsResolveContext3;
                        }
                    }
                    dnsResolveContext.parent.flushQueries();
                    throw th;
                }
                dnsNameResolver.flushQueries();
            } catch (Throwable th6) {
                th = th6;
                dnsResolveContext = this;
            }
        } catch (Throwable th7) {
            promise.tryFailure(th7);
        }
    }

    private DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(DnsQuestion dnsQuestion) {
        return this.parent.dnsQueryLifecycleObserverFactory().newDnsQueryLifecycleObserver(dnsQuestion);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ef A[PHI: r5
  0x00ef: PHI (r5v4 boolean) = (r5v2 boolean), (r5v7 boolean) binds: [B:9:0x0052, B:15:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:46:0x012f  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0173 A[EDGE_INSN: B:79:0x0173->B:61:0x0173 BREAK  A[LOOP:1: B:5:0x0036->B:59:0x0163], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private void onExpectedResponse(DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        DnsResponse dnsResponse;
        int i;
        boolean z;
        T tConvertRecord;
        boolean z2;
        InternalLogger internalLogger;
        String str;
        DnsResponse dnsResponse2 = (DnsResponse) addressedEnvelope.content();
        Map<String, String> mapBuildAliasMap = buildAliasMap(dnsResponse2, cnameCache(), this.parent.executor());
        int iCount = dnsResponse2.count(DnsSection.ANSWER);
        boolean zIsCompleteEarly = this.completeEarly;
        boolean z3 = true;
        boolean z4 = !mapBuildAliasMap.isEmpty();
        int i2 = 0;
        boolean z5 = false;
        while (i2 < iCount) {
            DnsRecord dnsRecordRecordAt = dnsResponse2.recordAt(DnsSection.ANSWER, i2);
            DnsRecordType dnsRecordTypeType = dnsRecordRecordAt.type();
            DnsRecordType[] dnsRecordTypeArr = this.expectedTypes;
            int length = dnsRecordTypeArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    dnsResponse = dnsResponse2;
                    i = iCount;
                    z = z3;
                    break;
                }
                if (dnsRecordTypeType == dnsRecordTypeArr[i3]) {
                    String strName = dnsQuestion.name();
                    Locale locale = Locale.US;
                    String lowerCase = strName.toLowerCase(locale);
                    String lowerCase2 = dnsRecordRecordAt.name().toLowerCase(locale);
                    if (!lowerCase2.equals(lowerCase)) {
                        HashMap map = new HashMap(mapBuildAliasMap);
                        String str2 = lowerCase;
                        do {
                            str2 = (String) map.remove(str2);
                            if (lowerCase2.equals(str2)) {
                                z4 = false;
                                break;
                            }
                        } while (str2 != null);
                        if (str2 == null) {
                            String[] strArrSearchDomains = this.parent.searchDomains();
                            int length2 = strArrSearchDomains.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length2) {
                                    dnsResponse = dnsResponse2;
                                    i = iCount;
                                    z = z3;
                                    lowerCase2 = str2;
                                    break;
                                }
                                z = z3;
                                String str3 = strArrSearchDomains[i4];
                                if (str3.isEmpty()) {
                                    dnsResponse = dnsResponse2;
                                    i = iCount;
                                } else {
                                    dnsResponse = dnsResponse2;
                                    i = iCount;
                                    if (str3.charAt(str3.length() - 1) == '.') {
                                        str = lowerCase + str3;
                                    } else {
                                        str = lowerCase + str3 + '.';
                                    }
                                    if (lowerCase2.equals(str)) {
                                        break;
                                    }
                                }
                                i4++;
                                z3 = z;
                                iCount = i;
                                dnsResponse2 = dnsResponse;
                            }
                            if (lowerCase2 == null) {
                                InternalLogger internalLogger2 = logger;
                                if (!internalLogger2.isDebugEnabled()) {
                                    break;
                                }
                                internalLogger2.debug("Ignoring record {} as it contains a different name than the question name [{}]. Cnames: {}, Search domains: {}", dnsRecordRecordAt.toString(), lowerCase, mapBuildAliasMap, this.parent.searchDomains());
                                break;
                            }
                        } else {
                            dnsResponse = dnsResponse2;
                            i = iCount;
                            z = z3;
                        }
                        tConvertRecord = convertRecord(dnsRecordRecordAt, this.hostname, this.additionals, this.parent.executor());
                        if (tConvertRecord == null) {
                            if (!zIsCompleteEarly) {
                                zIsCompleteEarly = isCompleteEarly(tConvertRecord);
                            }
                            if (promise.isDone()) {
                                z2 = z;
                            } else {
                                if (this.finalResult == null) {
                                    ArrayList arrayList = new ArrayList(8);
                                    this.finalResult = arrayList;
                                    arrayList.add(tConvertRecord);
                                } else if (isDuplicateAllowed() && this.finalResult.contains(tConvertRecord)) {
                                    z2 = z;
                                } else {
                                    this.finalResult.add(tConvertRecord);
                                }
                                z2 = false;
                            }
                            cache(this.hostname, this.additionals, dnsRecordRecordAt, tConvertRecord);
                            if (z2) {
                                ReferenceCountUtil.release(tConvertRecord);
                            }
                            z5 = z;
                            break;
                        }
                        internalLogger = logger;
                        if (internalLogger.isDebugEnabled()) {
                            break;
                        }
                        internalLogger.debug("Ignoring record {} as the converted record is null. hostname [{}], Additionals: {}", dnsRecordRecordAt.toString(), this.hostname, this.additionals);
                        break;
                    }
                    dnsResponse = dnsResponse2;
                    i = iCount;
                    z = z3;
                    tConvertRecord = convertRecord(dnsRecordRecordAt, this.hostname, this.additionals, this.parent.executor());
                    if (tConvertRecord == null) {
                        if (!zIsCompleteEarly) {
                            zIsCompleteEarly = isCompleteEarly(tConvertRecord);
                        }
                        if (promise.isDone()) {
                            z2 = z;
                        } else {
                            if (this.finalResult == null) {
                                ArrayList arrayList2 = new ArrayList(8);
                                this.finalResult = arrayList2;
                                arrayList2.add(tConvertRecord);
                            } else {
                                if (isDuplicateAllowed()) {
                                }
                                this.finalResult.add(tConvertRecord);
                            }
                            z2 = false;
                        }
                        cache(this.hostname, this.additionals, dnsRecordRecordAt, tConvertRecord);
                        if (z2) {
                            ReferenceCountUtil.release(tConvertRecord);
                        }
                        z5 = z;
                        break;
                        break;
                    }
                    internalLogger = logger;
                    if (internalLogger.isDebugEnabled()) {
                        break;
                        break;
                    } else {
                        internalLogger.debug("Ignoring record {} as the converted record is null. hostname [{}], Additionals: {}", dnsRecordRecordAt.toString(), this.hostname, this.additionals);
                        break;
                        break;
                    }
                }
                i3++;
            }
            i2++;
            z3 = z;
            iCount = i;
            dnsResponse2 = dnsResponse;
        }
        boolean z6 = z3;
        if (z5 && !z4) {
            if (zIsCompleteEarly) {
                this.completeEarly = z6;
            }
            dnsQueryLifecycleObserver.querySucceed();
        } else if (mapBuildAliasMap.isEmpty()) {
            dnsQueryLifecycleObserver.queryFailed(NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION);
        } else {
            dnsQueryLifecycleObserver.querySucceed();
            onResponseCNAME(dnsQuestion, mapBuildAliasMap, newDnsQueryLifecycleObserver(dnsQuestion), promise);
        }
    }

    private void onResponse(DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, AddressedEnvelope<DnsResponse, InetSocketAddress> addressedEnvelope, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        try {
            DnsResponse dnsResponse = (DnsResponse) addressedEnvelope.content();
            DnsResponseCode dnsResponseCodeCode = dnsResponse.code();
            if (dnsResponseCodeCode != DnsResponseCode.NOERROR) {
                if (dnsResponseCodeCode != DnsResponseCode.NXDOMAIN) {
                    query(dnsServerAddressStream, i + 1, dnsQuestion, dnsQueryLifecycleObserver.queryNoAnswer(dnsResponseCodeCode), true, promise, null);
                } else {
                    dnsQueryLifecycleObserver.queryFailed(NXDOMAIN_QUERY_FAILED_EXCEPTION);
                    if (!dnsResponse.isAuthoritativeAnswer()) {
                        query(dnsServerAddressStream, i + 1, dnsQuestion, newDnsQueryLifecycleObserver(dnsQuestion), true, promise, null);
                    }
                }
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            if (handleRedirect(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise)) {
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            DnsRecordType dnsRecordTypeType = dnsQuestion.type();
            if (dnsRecordTypeType == DnsRecordType.CNAME) {
                onResponseCNAME(dnsQuestion, buildAliasMap((DnsResponse) addressedEnvelope.content(), cnameCache(), this.parent.executor()), dnsQueryLifecycleObserver, promise);
                ReferenceCountUtil.safeRelease(addressedEnvelope);
                return;
            }
            for (DnsRecordType dnsRecordType : this.expectedTypes) {
                if (dnsRecordTypeType == dnsRecordType) {
                    onExpectedResponse(dnsQuestion, addressedEnvelope, dnsQueryLifecycleObserver, promise);
                    ReferenceCountUtil.safeRelease(addressedEnvelope);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION);
            ReferenceCountUtil.safeRelease(addressedEnvelope);
        } catch (Throwable th) {
            ReferenceCountUtil.safeRelease(addressedEnvelope);
            throw th;
        }
    }

    private void onResponseCNAME(DnsQuestion dnsQuestion, Map<String, String> map, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise) {
        String strRemove;
        String lowerCase = dnsQuestion.name().toLowerCase(Locale.US);
        boolean z = false;
        while (!map.isEmpty() && (strRemove = map.remove(lowerCase)) != null) {
            z = true;
            lowerCase = strRemove;
        }
        if (z) {
            followCname(dnsQuestion, lowerCase, dnsQueryLifecycleObserver, promise);
        } else {
            dnsQueryLifecycleObserver.queryFailed(CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void query(DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, boolean z, Promise<List<T>> promise, Throwable th) {
        int i2;
        long jNanoTime;
        DnsResolveContext<T> dnsResolveContext = this;
        if (dnsResolveContext.completeEarly || i >= dnsServerAddressStream.size() || dnsResolveContext.allowedQueries == 0 || dnsResolveContext.originalPromise.isCancelled()) {
            dnsResolveContext = this;
            i2 = i;
        } else {
            if (!promise.isCancelled()) {
                boolean z2 = true;
                dnsResolveContext.allowedQueries--;
                InetSocketAddress next = dnsServerAddressStream.next();
                if (next.isUnresolved()) {
                    dnsResolveContext.queryUnresolvedNameServer(next, dnsServerAddressStream, i, dnsQuestion, dnsQueryLifecycleObserver, promise, th);
                    return;
                }
                ChannelPromise channelPromiseNewPromise = dnsResolveContext.parent.ch.newPromise();
                Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> promiseNewPromise = dnsResolveContext.parent.ch.eventLoop().newPromise();
                if (dnsServerAddressStream instanceof DnsServerResponseFeedbackAddressStream) {
                    jNanoTime = System.nanoTime();
                } else {
                    jNanoTime = -1;
                    z2 = false;
                }
                boolean z3 = z2;
                long j = jNanoTime;
                Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> futureQuery0 = dnsResolveContext.parent.query0(next, dnsQuestion, dnsResolveContext.additionals, z, channelPromiseNewPromise, promiseNewPromise);
                dnsResolveContext.queriesInProgress.add(futureQuery0);
                dnsQueryLifecycleObserver.queryWritten(next, channelPromiseNewPromise);
                futureQuery0.addListener(new DnsResolveContext$2(this, promise, dnsQueryLifecycleObserver, z3, dnsServerAddressStream, next, j, i, dnsQuestion));
                return;
            }
            i2 = i;
        }
        dnsResolveContext.tryToFinishResolve(dnsServerAddressStream, i2, dnsQuestion, dnsQueryLifecycleObserver, promise, th);
    }

    private void queryUnresolvedNameServer(InetSocketAddress inetSocketAddress, DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th) {
        String hostString = PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
        Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> futureNewSucceededFuture = this.parent.executor().newSucceededFuture(null);
        this.queriesInProgress.add(futureNewSucceededFuture);
        Promise<List<T>> promiseNewPromise = this.parent.executor().newPromise();
        promiseNewPromise.addListener(new DnsResolveContext$3(this, futureNewSucceededFuture, inetSocketAddress, dnsServerAddressStream, i, dnsQuestion, dnsQueryLifecycleObserver, promise, th));
        DnsCache dnsCacheResolveCache = resolveCache();
        if (DnsNameResolver.doResolveAllCached(hostString, this.additionals, promiseNewPromise, dnsCacheResolveCache, this.parent.resolvedInternetProtocolFamiliesUnsafe())) {
            return;
        }
        DnsNameResolver dnsNameResolver = this.parent;
        new DnsAddressResolveContext(dnsNameResolver, this.originalPromise, hostString, this.additionals, dnsNameResolver.newNameServerAddressStream(hostString), this.allowedQueries, dnsCacheResolveCache, redirectAuthoritativeDnsServerCache(authoritativeDnsServerCache()), false).resolve(promiseNewPromise);
    }

    private static AuthoritativeDnsServerCache redirectAuthoritativeDnsServerCache(AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        return authoritativeDnsServerCache instanceof DnsResolveContext$RedirectAuthoritativeDnsServerCache ? authoritativeDnsServerCache : new DnsResolveContext$RedirectAuthoritativeDnsServerCache(authoritativeDnsServerCache);
    }

    private void tryToFinishResolve(DnsServerAddressStream dnsServerAddressStream, int i, DnsQuestion dnsQuestion, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, Promise<List<T>> promise, Throwable th) {
        if (!this.completeEarly && !this.queriesInProgress.isEmpty()) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
            return;
        }
        if (this.finalResult != null) {
            dnsQueryLifecycleObserver.queryCancelled(this.allowedQueries);
        } else {
            if (i < dnsServerAddressStream.size()) {
                if (dnsQueryLifecycleObserver == NoopDnsQueryLifecycleObserver.INSTANCE) {
                    query(dnsServerAddressStream, i + 1, dnsQuestion, newDnsQueryLifecycleObserver(dnsQuestion), true, promise, th);
                    return;
                } else {
                    query(dnsServerAddressStream, i + 1, dnsQuestion, dnsQueryLifecycleObserver, true, promise, th);
                    return;
                }
            }
            dnsQueryLifecycleObserver.queryFailed(NAME_SERVERS_EXHAUSTED_EXCEPTION);
            if (th == null && !this.triedCNAME && (dnsQuestion.type() == DnsRecordType.A || dnsQuestion.type() == DnsRecordType.AAAA)) {
                this.triedCNAME = true;
                String str = this.hostname;
                query(str, DnsRecordType.CNAME, getNameServers(str), true, promise);
                return;
            }
        }
        finishResolve(promise, th);
    }

    public AuthoritativeDnsServerCache authoritativeDnsServerCache() {
        return this.parent.authoritativeDnsServerCache();
    }

    public abstract void cache(String str, DnsRecord[] dnsRecordArr, DnsRecord dnsRecord, T t);

    public abstract void cache(String str, DnsRecord[] dnsRecordArr, UnknownHostException unknownHostException);

    public DnsCnameCache cnameCache() {
        return this.parent.cnameCache();
    }

    public abstract T convertRecord(DnsRecord dnsRecord, String str, DnsRecord[] dnsRecordArr, EventLoop eventLoop);

    public void doSearchDomainQuery(String str, Promise<List<T>> promise) throws Throwable {
        DnsNameResolver dnsNameResolver = this.parent;
        newResolverContext(dnsNameResolver, this.originalPromise, str, this.dnsClass, this.expectedTypes, this.additionals, this.nameServerAddrs, dnsNameResolver.maxQueriesPerResolve()).internalResolve(str, promise);
    }

    public abstract List<T> filterResults(List<T> list);

    public abstract boolean isCompleteEarly(T t);

    public abstract boolean isDuplicateAllowed();

    public abstract DnsResolveContext<T> newResolverContext(DnsNameResolver dnsNameResolver, Promise<?> promise, String str, int i, DnsRecordType[] dnsRecordTypeArr, DnsRecord[] dnsRecordArr, DnsServerAddressStream dnsServerAddressStream, int i2);

    public void resolve(Promise<List<T>> promise) {
        String[] strArrSearchDomains = this.parent.searchDomains();
        if (strArrSearchDomains.length == 0 || this.parent.ndots() == 0 || StringUtil.endsWith(this.hostname, '.')) {
            internalResolve(this.hostname, promise);
            return;
        }
        boolean zHasNDots = hasNDots();
        String str = this.hostname;
        if (!zHasNDots) {
            str = str + '.' + strArrSearchDomains[0];
        }
        int i = !zHasNDots ? 1 : 0;
        Promise<List<T>> promiseNewPromise = this.parent.executor().newPromise();
        promiseNewPromise.addListener(new DnsResolveContext$1(this, i, promise, strArrSearchDomains, zHasNDots));
        doSearchDomainQuery(str, promiseNewPromise);
    }

    public DnsCache resolveCache() {
        return this.parent.resolveCache();
    }

    private boolean query(String str, DnsRecordType dnsRecordType, DnsServerAddressStream dnsServerAddressStream, boolean z, Promise<List<T>> promise) {
        try {
            DefaultDnsQuestion defaultDnsQuestion = new DefaultDnsQuestion(str, dnsRecordType, this.dnsClass);
            query(dnsServerAddressStream, 0, defaultDnsQuestion, newDnsQueryLifecycleObserver(defaultDnsQuestion), z, promise, null);
            return true;
        } catch (Throwable th) {
            promise.tryFailure(new IllegalArgumentException("Unable to create DNS Question for: [" + str + ", " + dnsRecordType + ']', th));
            return false;
        }
    }
}
