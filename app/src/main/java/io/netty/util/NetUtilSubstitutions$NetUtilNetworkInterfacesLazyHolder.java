package io.netty.util;

import java.net.NetworkInterface;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilNetworkInterfacesLazyHolder {
    private static final Collection<NetworkInterface> NETWORK_INTERFACES = NetUtilInitializations.networkInterfaces();

    private NetUtilSubstitutions$NetUtilNetworkInterfacesLazyHolder() {
    }

    public static /* synthetic */ Collection access$300() {
        return NETWORK_INTERFACES;
    }
}
