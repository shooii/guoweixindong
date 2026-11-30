package okhttp3.internal.platform.android;

import android.net.http.X509TrustManagerExtensions;
import defpackage.ts0;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AndroidCertificateChainCleaner$Companion {
    public /* synthetic */ AndroidCertificateChainCleaner$Companion(ts0 ts0Var) {
        this();
    }

    public final AndroidCertificateChainCleaner buildIfSupported(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        x509TrustManager.getClass();
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            return new AndroidCertificateChainCleaner(x509TrustManager, x509TrustManagerExtensions);
        }
        return null;
    }

    private AndroidCertificateChainCleaner$Companion() {
    }
}
