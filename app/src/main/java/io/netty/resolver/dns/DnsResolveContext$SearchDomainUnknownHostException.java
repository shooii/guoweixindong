package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsRecordType;
import java.net.UnknownHostException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$SearchDomainUnknownHostException extends UnknownHostException {
    private static final long serialVersionUID = -8573510133644997085L;

    public DnsResolveContext$SearchDomainUnknownHostException(Throwable th, String str, DnsRecordType[] dnsRecordTypeArr, String[] strArr) {
        super("Failed to resolve '" + str + "' " + Arrays.toString(dnsRecordTypeArr) + " and search domain query for configured domains failed as well: " + Arrays.toString(strArr));
        setStackTrace(th.getStackTrace());
        initCause(th.getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
