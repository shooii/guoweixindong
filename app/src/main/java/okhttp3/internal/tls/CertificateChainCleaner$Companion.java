package okhttp3.internal.tls;

import defpackage.ts0;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CertificateChainCleaner$Companion {
    public /* synthetic */ CertificateChainCleaner$Companion(ts0 ts0Var) {
        this();
    }

    public final CertificateChainCleaner get(X509Certificate... x509CertificateArr) {
        x509CertificateArr.getClass();
        return new BasicCertificateChainCleaner(new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length)));
    }

    private CertificateChainCleaner$Companion() {
    }

    public final CertificateChainCleaner get(X509TrustManager x509TrustManager) {
        x509TrustManager.getClass();
        return Platform.Companion.get().buildCertificateChainCleaner(x509TrustManager);
    }
}
