package okhttp3.internal.connection;

import defpackage.ts0;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RouteSelector$Companion {
    public /* synthetic */ RouteSelector$Companion(ts0 ts0Var) {
        this();
    }

    public final String getSocketHost(InetSocketAddress inetSocketAddress) {
        inetSocketAddress.getClass();
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            String hostName = inetSocketAddress.getHostName();
            hostName.getClass();
            return hostName;
        }
        String hostAddress = address.getHostAddress();
        hostAddress.getClass();
        return hostAddress;
    }

    private RouteSelector$Companion() {
    }
}
