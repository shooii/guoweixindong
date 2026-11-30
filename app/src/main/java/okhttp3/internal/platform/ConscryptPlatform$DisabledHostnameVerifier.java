package okhttp3.internal.platform;

import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSession;
import org.conscrypt.ConscryptHostnameVerifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptPlatform$DisabledHostnameVerifier implements ConscryptHostnameVerifier {
    public static final ConscryptPlatform$DisabledHostnameVerifier INSTANCE = new ConscryptPlatform$DisabledHostnameVerifier();

    private ConscryptPlatform$DisabledHostnameVerifier() {
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        return true;
    }

    public boolean verify(X509Certificate[] x509CertificateArr, String str, SSLSession sSLSession) {
        return true;
    }
}
