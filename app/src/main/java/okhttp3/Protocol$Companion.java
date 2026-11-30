package okhttp3;

import defpackage.fi5;
import defpackage.nc2;
import defpackage.ts0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Protocol$Companion {
    public /* synthetic */ Protocol$Companion(ts0 ts0Var) {
        this();
    }

    public final Protocol get(String str) throws IOException {
        str.getClass();
        Protocol protocol = Protocol.HTTP_1_0;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol))) {
            return protocol;
        }
        Protocol protocol2 = Protocol.HTTP_1_1;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol2))) {
            return protocol2;
        }
        Protocol protocol3 = Protocol.H2_PRIOR_KNOWLEDGE;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol3))) {
            return protocol3;
        }
        Protocol protocol4 = Protocol.HTTP_2;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol4))) {
            return protocol4;
        }
        Protocol protocol5 = Protocol.SPDY_3;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol5))) {
            return protocol5;
        }
        Protocol protocol6 = Protocol.QUIC;
        if (nc2.a(str, Protocol.access$getProtocol$p(protocol6))) {
            return protocol6;
        }
        fi5.a("Unexpected protocol: ", str);
        return null;
    }

    private Protocol$Companion() {
    }
}
