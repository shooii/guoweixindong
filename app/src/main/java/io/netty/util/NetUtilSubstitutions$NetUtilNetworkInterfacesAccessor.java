package io.netty.util;

import java.net.NetworkInterface;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilNetworkInterfacesAccessor {
    private NetUtilSubstitutions$NetUtilNetworkInterfacesAccessor() {
    }

    public static Collection<NetworkInterface> get() {
        return NetUtilSubstitutions$NetUtilNetworkInterfacesLazyHolder.access$300();
    }

    public static void set(Collection<NetworkInterface> collection) {
    }
}
