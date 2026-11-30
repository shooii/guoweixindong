package io.netty.handler.ssl;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback extends ReferenceCountedOpenSslContext$AbstractCertificateVerifier {
    private final X509TrustManager manager;

    public ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback(OpenSslEngineMap openSslEngineMap, X509TrustManager x509TrustManager) {
        super(openSslEngineMap);
        this.manager = x509TrustManager;
    }

    @Override // io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier
    public void verify(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, X509Certificate[] x509CertificateArr, String str) throws Exception {
        this.manager.checkClientTrusted(x509CertificateArr, str);
    }
}
