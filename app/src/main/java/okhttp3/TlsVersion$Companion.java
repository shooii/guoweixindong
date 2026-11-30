package okhttp3;

import defpackage.ts0;
import io.netty.handler.ssl.SslProtocols;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class TlsVersion$Companion {
    public /* synthetic */ TlsVersion$Companion(ts0 ts0Var) {
        this();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final TlsVersion forJavaName(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals(SslProtocols.TLS_v1_1)) {
                            return TlsVersion.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals(SslProtocols.TLS_v1_2)) {
                            return TlsVersion.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals(SslProtocols.TLS_v1_3)) {
                            return TlsVersion.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals(SslProtocols.TLS_v1)) {
                return TlsVersion.TLS_1_0;
            }
        } else if (str.equals(SslProtocols.SSL_v3)) {
            return TlsVersion.SSL_3_0;
        }
        xm5.a("Unexpected TLS version: ".concat(str));
        return null;
    }

    private TlsVersion$Companion() {
    }
}
