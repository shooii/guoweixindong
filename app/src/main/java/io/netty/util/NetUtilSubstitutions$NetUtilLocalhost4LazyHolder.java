package io.netty.util;

import java.net.Inet4Address;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilLocalhost4LazyHolder {
    private static final Inet4Address LOCALHOST4 = NetUtilInitializations.createLocalhost4();

    private NetUtilSubstitutions$NetUtilLocalhost4LazyHolder() {
    }

    public static /* synthetic */ Inet4Address access$000() {
        return LOCALHOST4;
    }
}
