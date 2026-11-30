package io.netty.resolver.dns;

import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class UnixResolverDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
    private static final String DOMAIN_ROW_LABEL = "domain";
    private static final String ETC_RESOLVER_DIR = "/etc/resolver";
    private static final String ETC_RESOLV_CONF_FILE = "/etc/resolv.conf";
    private static final String NAMESERVER_ROW_LABEL = "nameserver";
    private static final String OPTIONS_ROTATE_FLAG = "rotate";
    private static final String OPTIONS_ROW_LABEL = "options ";
    private static final String PORT_ROW_LABEL = "port";
    private static final String SEARCH_ROW_LABEL = "search";
    private static final String SORTLIST_ROW_LABEL = "sortlist";
    private final DnsServerAddresses defaultNameServerAddresses;
    private final Map<String, DnsServerAddresses> domainToNameServerStreamMap;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) UnixResolverDnsServerAddressStreamProvider.class);
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final String RES_OPTIONS = System.getenv("RES_OPTIONS");

    public UnixResolverDnsServerAddressStreamProvider(File file, File... fileArr) throws Throwable {
        Map<? extends String, ? extends DnsServerAddresses> map = parse((File) ObjectUtil.checkNotNull(file, "etcResolvConf"));
        boolean z = (fileArr == null || fileArr.length == 0) ? false : true;
        Map<String, DnsServerAddresses> map2 = z ? parse(fileArr) : map;
        this.domainToNameServerStreamMap = map2;
        DnsServerAddresses dnsServerAddresses = map.get(file.getName());
        if (dnsServerAddresses == null) {
            Collection<? extends DnsServerAddresses> collectionValues = map.values();
            if (collectionValues.isEmpty()) {
                gk2.a(file, " didn't provide any name servers");
                throw null;
            }
            this.defaultNameServerAddresses = collectionValues.iterator().next();
        } else {
            this.defaultNameServerAddresses = dnsServerAddresses;
        }
        if (z) {
            map2.putAll(map);
        }
    }

    private boolean mayOverrideNameServers() {
        return (this.domainToNameServerStreamMap.isEmpty() && this.defaultNameServerAddresses.stream().next() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[PHI: r11
  0x0079: PHI (r11v7 boolean) = (r11v5 boolean), (r11v5 boolean), (r11v5 boolean), (r11v8 boolean) binds: [B:20:0x005a, B:24:0x0063, B:26:0x0067, B:31:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    private static Map<String, DnsServerAddresses> parse(File... fileArr) throws Throwable {
        boolean z;
        String str;
        int i;
        int i2;
        boolean z2;
        String str2;
        int i3;
        String strSubstring;
        File[] fileArr2 = fileArr;
        HashMap map = new HashMap(fileArr2.length << 1);
        String str3 = RES_OPTIONS;
        String str4 = OPTIONS_ROTATE_FLAG;
        boolean z3 = str3 != null && str3.contains(OPTIONS_ROTATE_FLAG);
        int length = fileArr2.length;
        int i4 = 0;
        while (i4 < length) {
            File file = fileArr2[i4];
            if (file.isFile()) {
                FileReader fileReader = new FileReader(file);
                BufferedReader bufferedReader = null;
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                    try {
                        ArrayList arrayList = new ArrayList(2);
                        boolean zContains = z3;
                        int i5 = 53;
                        String name = file.getName();
                        ArrayList arrayList2 = arrayList;
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                z = z3;
                                str = str4;
                                i = length;
                                i2 = i4;
                                if (!arrayList2.isEmpty()) {
                                    putIfAbsent(map, name, arrayList2, zContains);
                                }
                                bufferedReader2.close();
                                break;
                            }
                            String strTrim = line.trim();
                            try {
                                if (strTrim.isEmpty()) {
                                    z2 = z3;
                                    str2 = str4;
                                    i3 = length;
                                    i4 = i4;
                                } else {
                                    try {
                                        char cCharAt = strTrim.charAt(0);
                                        if (cCharAt == '#' || cCharAt == ';') {
                                            z2 = z3;
                                            str2 = str4;
                                            i3 = length;
                                            i4 = i4;
                                        } else if (!zContains && strTrim.startsWith(OPTIONS_ROW_LABEL)) {
                                            zContains = strTrim.contains(str4);
                                            z2 = z3;
                                            str2 = str4;
                                            i3 = length;
                                            i4 = i4;
                                        } else if (strTrim.startsWith(NAMESERVER_ROW_LABEL)) {
                                            try {
                                                int iIndexOfNonWhiteSpace = StringUtil.indexOfNonWhiteSpace(strTrim, 10);
                                                z2 = z3;
                                                if (iIndexOfNonWhiteSpace < 0) {
                                                    throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". value: " + strTrim);
                                                }
                                                str2 = str4;
                                                try {
                                                    int iIndexOfWhiteSpace = StringUtil.indexOfWhiteSpace(strTrim, iIndexOfNonWhiteSpace);
                                                    i3 = length;
                                                    if (iIndexOfWhiteSpace == -1) {
                                                        try {
                                                            strSubstring = strTrim.substring(iIndexOfNonWhiteSpace);
                                                        } catch (IllegalArgumentException e) {
                                                            e = e;
                                                            i4 = i4;
                                                            logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        }
                                                    } else {
                                                        int iIndexOfNonWhiteSpace2 = StringUtil.indexOfNonWhiteSpace(strTrim, iIndexOfWhiteSpace);
                                                        if (iIndexOfNonWhiteSpace2 == -1 || strTrim.charAt(iIndexOfNonWhiteSpace2) != '#') {
                                                            throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". value: " + strTrim);
                                                        }
                                                        strSubstring = strTrim.substring(iIndexOfNonWhiteSpace, iIndexOfWhiteSpace);
                                                    }
                                                    try {
                                                        if (!NetUtil.isValidIpV4Address(strSubstring) && !NetUtil.isValidIpV6Address(strSubstring)) {
                                                            int iLastIndexOf = strSubstring.lastIndexOf(46);
                                                            int i6 = iLastIndexOf + 1;
                                                            if (i6 >= strSubstring.length()) {
                                                                throw new IllegalArgumentException("error parsing label nameserver in file " + file + ". invalid IP value: " + strTrim);
                                                            }
                                                            i5 = Integer.parseInt(strSubstring.substring(i6));
                                                            try {
                                                                strSubstring = strSubstring.substring(0, iLastIndexOf);
                                                            } catch (IllegalArgumentException e2) {
                                                                e = e2;
                                                                logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                            }
                                                        }
                                                        arrayList2.add(SocketUtils.socketAddress(strSubstring, i5));
                                                    } catch (IllegalArgumentException e3) {
                                                        e = e3;
                                                        logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        z3 = z2;
                                                        str4 = str2;
                                                        length = i3;
                                                        i4 = i4;
                                                    }
                                                } catch (IllegalArgumentException e4) {
                                                    e = e4;
                                                    i3 = length;
                                                    i4 = i4;
                                                    logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                    z3 = z2;
                                                    str4 = str2;
                                                    length = i3;
                                                    i4 = i4;
                                                }
                                            } catch (IllegalArgumentException e5) {
                                                e = e5;
                                                z2 = z3;
                                                str2 = str4;
                                            }
                                        } else {
                                            z2 = z3;
                                            str2 = str4;
                                            i3 = length;
                                            i4 = i4;
                                            if (strTrim.startsWith(DOMAIN_ROW_LABEL)) {
                                                int iIndexOfNonWhiteSpace3 = StringUtil.indexOfNonWhiteSpace(strTrim, 6);
                                                if (iIndexOfNonWhiteSpace3 < 0) {
                                                    throw new IllegalArgumentException("error parsing label domain in file " + file + " value: " + strTrim);
                                                }
                                                String strSubstring2 = strTrim.substring(iIndexOfNonWhiteSpace3);
                                                try {
                                                    if (!arrayList2.isEmpty()) {
                                                        try {
                                                            putIfAbsent(map, strSubstring2, arrayList2, zContains);
                                                        } catch (IllegalArgumentException e6) {
                                                            e = e6;
                                                            name = strSubstring2;
                                                            logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                        }
                                                    }
                                                    try {
                                                        arrayList2 = new ArrayList(2);
                                                        name = strSubstring2;
                                                    } catch (IllegalArgumentException e7) {
                                                        e = e7;
                                                        name = strSubstring2;
                                                        logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                    }
                                                } catch (IllegalArgumentException e8) {
                                                    e = e8;
                                                }
                                            } else {
                                                try {
                                                    if (strTrim.startsWith("port")) {
                                                        int iIndexOfNonWhiteSpace4 = StringUtil.indexOfNonWhiteSpace(strTrim, 4);
                                                        if (iIndexOfNonWhiteSpace4 < 0) {
                                                            throw new IllegalArgumentException("error parsing label port in file " + file + " value: " + strTrim);
                                                        }
                                                        i5 = Integer.parseInt(strTrim.substring(iIndexOfNonWhiteSpace4));
                                                    } else if (strTrim.startsWith(SORTLIST_ROW_LABEL)) {
                                                        logger.info("row type {} not supported. Ignoring line: {}", SORTLIST_ROW_LABEL, strTrim);
                                                    }
                                                } catch (IllegalArgumentException e9) {
                                                    e = e9;
                                                    logger.warn("Could not parse entry. Ignoring line: {}", strTrim, e);
                                                }
                                            }
                                        }
                                    } catch (IllegalArgumentException e10) {
                                        e = e10;
                                        z2 = z3;
                                        str2 = str4;
                                        i3 = length;
                                        i4 = i4;
                                    }
                                }
                            } catch (IllegalArgumentException e11) {
                                e = e11;
                                z2 = z3;
                                str2 = str4;
                                i3 = length;
                            }
                            z3 = z2;
                            str4 = str2;
                            length = i3;
                            i4 = i4;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader == null) {
                            fileReader.close();
                        } else {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                z = z3;
                str = str4;
                i = length;
                i2 = i4;
            }
            i4 = i2 + 1;
            fileArr2 = fileArr;
            z3 = z;
            str4 = str;
            length = i;
        }
        return map;
    }

    public static UnixResolverOptions parseEtcResolverOptions(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        UnixResolverOptions$Builder unixResolverOptions$BuilderNewBuilder = UnixResolverOptions.newBuilder();
        FileReader fileReader = new FileReader(file);
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith(OPTIONS_ROW_LABEL)) {
                        parseResOptions(line.substring(8), unixResolverOptions$BuilderNewBuilder);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader == null) {
                        fileReader.close();
                    } else {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            String str = RES_OPTIONS;
            if (str != null) {
                parseResOptions(str, unixResolverOptions$BuilderNewBuilder);
            }
            return unixResolverOptions$BuilderNewBuilder.build();
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public static List<String> parseEtcResolverSearchDomains(File file) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        int iIndexOfNonWhiteSpace;
        ArrayList arrayList = new ArrayList();
        FileReader fileReader = new FileReader(file);
        String strSubstring = null;
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (strSubstring == null && line.startsWith(DOMAIN_ROW_LABEL)) {
                        int iIndexOfNonWhiteSpace2 = StringUtil.indexOfNonWhiteSpace(line, 6);
                        if (iIndexOfNonWhiteSpace2 >= 0) {
                            strSubstring = line.substring(iIndexOfNonWhiteSpace2);
                        }
                    } else if (line.startsWith(SEARCH_ROW_LABEL) && (iIndexOfNonWhiteSpace = StringUtil.indexOfNonWhiteSpace(line, 6)) >= 0) {
                        Collections.addAll(arrayList, WHITESPACE_PATTERN.split(line.substring(iIndexOfNonWhiteSpace)));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader == null) {
                        fileReader.close();
                        throw th;
                    }
                    bufferedReader.close();
                    throw th;
                }
            }
            bufferedReader.close();
            return (strSubstring == null || !arrayList.isEmpty()) ? arrayList : Collections.singletonList(strSubstring);
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    private static int parseResIntOption(String str, String str2) {
        return Integer.parseInt(str.substring(str2.length()));
    }

    private static void parseResOptions(String str, UnixResolverOptions$Builder unixResolverOptions$Builder) {
        for (String str2 : WHITESPACE_PATTERN.split(str)) {
            try {
                if (str2.startsWith("ndots:")) {
                    unixResolverOptions$Builder.setNdots(parseResIntOption(str2, "ndots:"));
                } else if (str2.startsWith("attempts:")) {
                    unixResolverOptions$Builder.setAttempts(parseResIntOption(str2, "attempts:"));
                } else if (str2.startsWith("timeout:")) {
                    unixResolverOptions$Builder.setTimeout(parseResIntOption(str2, "timeout:"));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static DnsServerAddressStreamProvider parseSilently() {
        try {
            UnixResolverDnsServerAddressStreamProvider unixResolverDnsServerAddressStreamProvider = new UnixResolverDnsServerAddressStreamProvider(ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR);
            return unixResolverDnsServerAddressStreamProvider.mayOverrideNameServers() ? unixResolverDnsServerAddressStreamProvider : DefaultDnsServerAddressStreamProvider.INSTANCE;
        } catch (Exception e) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("failed to parse {} and/or {}", ETC_RESOLV_CONF_FILE, ETC_RESOLVER_DIR, e);
            }
            return DefaultDnsServerAddressStreamProvider.INSTANCE;
        }
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, DnsServerAddresses dnsServerAddresses) {
        DnsServerAddresses dnsServerAddressesPut = map.put(str, dnsServerAddresses);
        if (dnsServerAddressesPut != null) {
            map.put(str, dnsServerAddressesPut);
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Domain name {} already maps to addresses {} so new addresses {} will be discarded", str, dnsServerAddressesPut, dnsServerAddresses);
            }
        }
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
    public DnsServerAddressStream nameServerAddressStream(String str) {
        while (true) {
            int iIndexOf = str.indexOf(46, 1);
            if (iIndexOf < 0 || iIndexOf == str.length() - 1) {
                break;
            }
            DnsServerAddresses dnsServerAddresses = this.domainToNameServerStreamMap.get(str);
            if (dnsServerAddresses != null) {
                return dnsServerAddresses.stream();
            }
            str = str.substring(iIndexOf + 1);
        }
        return this.defaultNameServerAddresses.stream();
    }

    private static void putIfAbsent(Map<String, DnsServerAddresses> map, String str, List<InetSocketAddress> list, boolean z) {
        DnsServerAddresses dnsServerAddressesSequential;
        if (z) {
            dnsServerAddressesSequential = DnsServerAddresses.rotational(list);
        } else {
            dnsServerAddressesSequential = DnsServerAddresses.sequential(list);
        }
        putIfAbsent(map, str, dnsServerAddressesSequential);
    }

    public static UnixResolverOptions parseEtcResolverOptions() throws IOException {
        return parseEtcResolverOptions(new File(ETC_RESOLV_CONF_FILE));
    }

    public UnixResolverDnsServerAddressStreamProvider(String str, String str2) throws IOException {
        this(str == null ? null : new File(str), str2 != null ? new File(str2).listFiles() : null);
    }

    public static List<String> parseEtcResolverSearchDomains() throws IOException {
        return parseEtcResolverSearchDomains(new File(ETC_RESOLV_CONF_FILE));
    }
}
