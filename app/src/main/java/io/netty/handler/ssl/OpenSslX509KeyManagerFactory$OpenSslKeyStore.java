package io.netty.handler.ssl;

import java.security.KeyStore;
import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509KeyManagerFactory$OpenSslKeyStore extends KeyStore {
    private OpenSslX509KeyManagerFactory$OpenSslKeyStore(X509Certificate[] x509CertificateArr, boolean z) {
        super(new OpenSslX509KeyManagerFactory$OpenSslKeyStore$1(z, x509CertificateArr), null, "native");
        OpenSsl.ensureAvailability();
    }

    public /* synthetic */ OpenSslX509KeyManagerFactory$OpenSslKeyStore(X509Certificate[] x509CertificateArr, boolean z, OpenSslX509KeyManagerFactory$1 openSslX509KeyManagerFactory$1) {
        this(x509CertificateArr, z);
    }
}
