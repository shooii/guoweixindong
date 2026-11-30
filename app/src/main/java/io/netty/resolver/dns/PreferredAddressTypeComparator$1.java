package io.netty.resolver.dns;

import io.netty.channel.socket.InternetProtocolFamily;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class PreferredAddressTypeComparator$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$channel$socket$InternetProtocolFamily;

    static {
        int[] iArr = new int[InternetProtocolFamily.values().length];
        $SwitchMap$io$netty$channel$socket$InternetProtocolFamily = iArr;
        try {
            iArr[InternetProtocolFamily.IPv4.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$channel$socket$InternetProtocolFamily[InternetProtocolFamily.IPv6.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
