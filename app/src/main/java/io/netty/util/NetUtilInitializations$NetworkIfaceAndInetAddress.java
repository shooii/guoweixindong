package io.netty.util;

import java.net.InetAddress;
import java.net.NetworkInterface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilInitializations$NetworkIfaceAndInetAddress {
    private final InetAddress address;
    private final NetworkInterface iface;

    public NetUtilInitializations$NetworkIfaceAndInetAddress(NetworkInterface networkInterface, InetAddress inetAddress) {
        this.iface = networkInterface;
        this.address = inetAddress;
    }

    public InetAddress address() {
        return this.address;
    }

    public NetworkInterface iface() {
        return this.iface;
    }
}
