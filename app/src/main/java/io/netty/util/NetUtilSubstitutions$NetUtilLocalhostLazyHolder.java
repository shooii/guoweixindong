package io.netty.util;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilLocalhostLazyHolder {
    private static final InetAddress LOCALHOST = NetUtilInitializations.determineLoopback(NetUtilSubstitutions$NetUtilNetworkInterfacesLazyHolder.access$300(), NetUtilSubstitutions$NetUtilLocalhost4LazyHolder.access$000(), NetUtilSubstitutions$NetUtilLocalhost6LazyHolder.access$100()).address();

    private NetUtilSubstitutions$NetUtilLocalhostLazyHolder() {
    }

    public static /* synthetic */ InetAddress access$200() {
        return LOCALHOST;
    }
}
