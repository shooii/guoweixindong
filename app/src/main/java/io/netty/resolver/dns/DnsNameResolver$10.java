package io.netty.resolver.dns;

import io.netty.resolver.ResolvedAddressTypes;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class DnsNameResolver$10 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$resolver$ResolvedAddressTypes;

    static {
        int[] iArr = new int[ResolvedAddressTypes.values().length];
        $SwitchMap$io$netty$resolver$ResolvedAddressTypes = iArr;
        try {
            iArr[ResolvedAddressTypes.IPV4_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$resolver$ResolvedAddressTypes[ResolvedAddressTypes.IPV4_PREFERRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$resolver$ResolvedAddressTypes[ResolvedAddressTypes.IPV6_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$resolver$ResolvedAddressTypes[ResolvedAddressTypes.IPV6_PREFERRED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
