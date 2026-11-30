package io.netty.resolver;

import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HostsFileEntriesProvider$ParserImpl implements HostsFileEntriesProvider$Parser {
    private static final String WINDOWS_DEFAULT_SYSTEM_ROOT = "C:\\Windows";
    private static final String WINDOWS_HOSTS_FILE_RELATIVE_PATH = "\\system32\\drivers\\etc\\hosts";
    private static final String X_PLATFORMS_HOSTS_FILE_PATH = "/etc/hosts";
    private static final Pattern WHITESPACES = Pattern.compile("[ \t]+");
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) HostsFileEntriesProvider$Parser.class);
    static final HostsFileEntriesProvider$ParserImpl INSTANCE = new HostsFileEntriesProvider$ParserImpl();

    private HostsFileEntriesProvider$ParserImpl() {
    }

    private static File locateHostsFile() {
        if (!PlatformDependent.isWindows()) {
            return new File(X_PLATFORMS_HOSTS_FILE_PATH);
        }
        File file = new File(System.getenv("SystemRoot") + WINDOWS_HOSTS_FILE_RELATIVE_PATH);
        return !file.exists() ? new File("C:\\Windows\\system32\\drivers\\etc\\hosts") : file;
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parse(Reader reader) throws IOException {
        byte[] bArrCreateByteArrayFromIpAddressString;
        List arrayList;
        ObjectUtil.checkNotNull(reader, "reader");
        BufferedReader bufferedReader = new BufferedReader(reader);
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                int iIndexOf = line.indexOf(35);
                if (iIndexOf != -1) {
                    line = line.substring(0, iIndexOf);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : WHITESPACES.split(strTrim)) {
                        if (!str.isEmpty()) {
                            arrayList2.add(str);
                        }
                    }
                    if (arrayList2.size() >= 2 && (bArrCreateByteArrayFromIpAddressString = NetUtil.createByteArrayFromIpAddressString((String) arrayList2.get(0))) != null) {
                        for (int i = 1; i < arrayList2.size(); i++) {
                            String str2 = (String) arrayList2.get(i);
                            String lowerCase = str2.toLowerCase(Locale.ENGLISH);
                            InetAddress byAddress = InetAddress.getByAddress(str2, bArrCreateByteArrayFromIpAddressString);
                            if (byAddress instanceof Inet4Address) {
                                arrayList = (List) map.get(lowerCase);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map.put(lowerCase, arrayList);
                                }
                            } else {
                                arrayList = (List) map2.get(lowerCase);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map2.put(lowerCase, arrayList);
                                }
                            }
                            arrayList.add(byAddress);
                        }
                    }
                }
            }
            HostsFileEntriesProvider hostsFileEntriesProvider = (map.isEmpty() && map2.isEmpty()) ? HostsFileEntriesProvider.EMPTY : new HostsFileEntriesProvider(map, map2);
            try {
                bufferedReader.close();
                return hostsFileEntriesProvider;
            } catch (IOException e) {
                logger.warn("Failed to close a reader", (Throwable) e);
                return hostsFileEntriesProvider;
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                logger.warn("Failed to close a reader", (Throwable) e2);
            }
            throw th;
        }
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parseSilently(File file, Charset... charsetArr) {
        try {
            return parse(file, charsetArr);
        } catch (IOException e) {
            if (logger.isWarnEnabled()) {
                logger.warn("Failed to load and parse hosts file at " + file.getPath(), (Throwable) e);
            }
            return HostsFileEntriesProvider.EMPTY;
        }
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parseSilently(Charset... charsetArr) {
        return parseSilently(locateHostsFile(), charsetArr);
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parseSilently() {
        return parseSilently(locateHostsFile(), Charset.defaultCharset());
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parse(Charset... charsetArr) throws IOException {
        return parse(locateHostsFile(), charsetArr);
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parse(File file, Charset... charsetArr) throws IOException {
        ObjectUtil.checkNotNull(file, "file");
        ObjectUtil.checkNotNull(charsetArr, "charsets");
        if (charsetArr.length == 0) {
            charsetArr = new Charset[]{Charset.defaultCharset()};
        }
        if (file.exists() && file.isFile()) {
            for (Charset charset : charsetArr) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
                try {
                    HostsFileEntriesProvider hostsFileEntriesProvider = parse(bufferedReader);
                    if (hostsFileEntriesProvider != HostsFileEntriesProvider.EMPTY) {
                        return hostsFileEntriesProvider;
                    }
                    bufferedReader.close();
                } finally {
                    bufferedReader.close();
                }
            }
        }
        return HostsFileEntriesProvider.EMPTY;
    }

    @Override // io.netty.resolver.HostsFileEntriesProvider$Parser
    public HostsFileEntriesProvider parse() throws IOException {
        return parse(locateHostsFile(), Charset.defaultCharset());
    }
}
