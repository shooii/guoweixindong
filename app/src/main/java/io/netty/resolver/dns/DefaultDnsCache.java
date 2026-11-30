package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultDnsCache implements DnsCache {
    private final int maxTtl;
    private final int minTtl;
    private final int negativeTtl;
    private final Cache<DefaultDnsCache$DefaultDnsCacheEntry> resolveCache;

    public DefaultDnsCache(int i, int i2, int i3) {
        this.resolveCache = new DefaultDnsCache$1(this);
        int i4 = Cache.MAX_SUPPORTED_TTL_SECS;
        this.minTtl = Math.min(i4, ObjectUtil.checkPositiveOrZero(i, "minTtl"));
        this.maxTtl = Math.min(i4, ObjectUtil.checkPositiveOrZero(i2, "maxTtl"));
        if (i <= i2) {
            this.negativeTtl = ObjectUtil.checkPositiveOrZero(i3, "negativeTtl");
        } else {
            qh0.a("minTtl: ", i, ", maxTtl: ", i2, " (expected: 0 <= minTtl <= maxTtl)");
            throw null;
        }
    }

    public static /* synthetic */ Throwable access$000(Throwable th) {
        return copyThrowable(th);
    }

    private static String appendDot(String str) {
        if (StringUtil.endsWith(str, '.')) {
            return str;
        }
        return str + '.';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ObjectInputStream] */
    private static Throwable copyThrowable(Throwable th) throws Throwable {
        ?? r1;
        ObjectInputStream objectInputStream;
        Class<UnknownHostException> cls = UnknownHostException.class;
        if (th.getClass() == cls) {
            DefaultDnsCache$2 defaultDnsCache$2 = new DefaultDnsCache$2(th.getMessage());
            defaultDnsCache$2.initCause(th.getCause());
            defaultDnsCache$2.setStackTrace(th.getStackTrace());
            return defaultDnsCache$2;
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(th);
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    try {
                        Throwable th2 = (Throwable) objectInputStream.readObject();
                        try {
                            objectOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException unused2) {
                        }
                        return th2;
                    } catch (IOException e) {
                        e = e;
                        throw new IllegalStateException(e);
                    } catch (ClassNotFoundException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    } catch (Throwable th3) {
                        th = th3;
                        objectOutputStream = objectOutputStream2;
                        r1 = objectInputStream;
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (r1 == 0) {
                            throw th;
                        }
                        try {
                            r1.close();
                            throw th;
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                } catch (ClassNotFoundException e4) {
                    e = e4;
                } catch (Throwable th4) {
                    th = th4;
                    objectInputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                r1 = cls;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (ClassNotFoundException e6) {
            e = e6;
        } catch (Throwable th6) {
            th = th6;
            r1 = 0;
        }
    }

    private static boolean emptyAdditionals(DnsRecord[] dnsRecordArr) {
        return dnsRecordArr == null || dnsRecordArr.length == 0;
    }

    @Override // io.netty.resolver.dns.DnsCache
    public DnsCacheEntry cache(String str, DnsRecord[] dnsRecordArr, InetAddress inetAddress, long j, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(inetAddress, "address");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry = new DefaultDnsCache$DefaultDnsCacheEntry(str, inetAddress);
        if (this.maxTtl != 0 && emptyAdditionals(dnsRecordArr)) {
            this.resolveCache.cache(appendDot(str), defaultDnsCache$DefaultDnsCacheEntry, Math.max(this.minTtl, (int) Math.min(this.maxTtl, j)), eventLoop);
        }
        return defaultDnsCache$DefaultDnsCacheEntry;
    }

    @Override // io.netty.resolver.dns.DnsCache
    public boolean clear(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        return this.resolveCache.clear(appendDot(str));
    }

    @Override // io.netty.resolver.dns.DnsCache
    public List<? extends DnsCacheEntry> get(String str, DnsRecord[] dnsRecordArr) {
        ObjectUtil.checkNotNull(str, "hostname");
        if (!emptyAdditionals(dnsRecordArr)) {
            return Collections.EMPTY_LIST;
        }
        List<? extends DefaultDnsCache$DefaultDnsCacheEntry> list = this.resolveCache.get(appendDot(str));
        return (list == null || list.isEmpty()) ? list : new DefaultDnsCache$DnsCacheEntryList(list);
    }

    public int maxTtl() {
        return this.maxTtl;
    }

    public int minTtl() {
        return this.minTtl;
    }

    public int negativeTtl() {
        return this.negativeTtl;
    }

    public String toString() {
        return "DefaultDnsCache(minTtl=" + this.minTtl + ", maxTtl=" + this.maxTtl + ", negativeTtl=" + this.negativeTtl + ", cached resolved hostname=" + this.resolveCache.size() + ')';
    }

    @Override // io.netty.resolver.dns.DnsCache
    public void clear() {
        this.resolveCache.clear();
    }

    @Override // io.netty.resolver.dns.DnsCache
    public DnsCacheEntry cache(String str, DnsRecord[] dnsRecordArr, Throwable th, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(th, "cause");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry = new DefaultDnsCache$DefaultDnsCacheEntry(str, th);
        if (this.negativeTtl != 0 && emptyAdditionals(dnsRecordArr)) {
            this.resolveCache.cache(appendDot(str), defaultDnsCache$DefaultDnsCacheEntry, this.negativeTtl, eventLoop);
        }
        return defaultDnsCache$DefaultDnsCacheEntry;
    }

    public DefaultDnsCache() {
        this(0, Cache.MAX_SUPPORTED_TTL_SECS, 0);
    }
}
