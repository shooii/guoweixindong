package io.netty.handler.ssl.util;

import io.netty.util.internal.EmptyArrays;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InsecureTrustManagerFactory$1 implements X509TrustManager {
    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        if (InsecureTrustManagerFactory.access$000().isDebugEnabled()) {
            InsecureTrustManagerFactory.access$000().debug("Accepting a client certificate: " + x509CertificateArr[0].getSubjectDN());
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        if (InsecureTrustManagerFactory.access$000().isDebugEnabled()) {
            InsecureTrustManagerFactory.access$000().debug("Accepting a server certificate: " + x509CertificateArr[0].getSubjectDN());
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return EmptyArrays.EMPTY_X509_CERTIFICATES;
    }
}
