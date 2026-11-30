package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$DnsResolveContextException extends RuntimeException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = 1209303419266433003L;

    private DnsResolveContext$DnsResolveContextException(String str, boolean z) {
        super(str, null, false, true);
    }

    public static DnsResolveContext$DnsResolveContextException newStatic(String str, Class<?> cls, String str2) {
        return (DnsResolveContext$DnsResolveContextException) ThrowableUtil.unknownStackTrace(PlatformDependent.javaVersion() >= 7 ? new DnsResolveContext$DnsResolveContextException(str, true) : new DnsResolveContext$DnsResolveContextException(str), cls, str2);
    }

    private DnsResolveContext$DnsResolveContextException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
