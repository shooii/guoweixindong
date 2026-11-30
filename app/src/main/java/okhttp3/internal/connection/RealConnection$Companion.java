package okhttp3.internal.connection;

import defpackage.ts0;
import java.net.Socket;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealConnection$Companion {
    public /* synthetic */ RealConnection$Companion(ts0 ts0Var) {
        this();
    }

    public final RealConnection newTestConnection(RealConnectionPool realConnectionPool, Route route, Socket socket, long j) {
        realConnectionPool.getClass();
        route.getClass();
        socket.getClass();
        RealConnection realConnection = new RealConnection(realConnectionPool, route);
        RealConnection.access$setSocket$p(realConnection, socket);
        realConnection.setIdleAtNs$okhttp(j);
        return realConnection;
    }

    private RealConnection$Companion() {
    }
}
