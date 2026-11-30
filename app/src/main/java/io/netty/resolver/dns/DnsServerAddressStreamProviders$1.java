package io.netty.resolver.dns;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsServerAddressStreamProviders$1 implements PrivilegedAction<Object> {
    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            return Class.forName("io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider", true, DnsServerAddressStreamProviders.class.getClassLoader());
        } catch (Throwable th) {
            return th;
        }
    }
}
