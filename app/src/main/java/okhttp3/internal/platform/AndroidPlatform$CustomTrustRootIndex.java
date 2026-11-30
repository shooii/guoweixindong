package okhttp3.internal.platform;

import defpackage.nc2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.tls.TrustRootIndex;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AndroidPlatform$CustomTrustRootIndex implements TrustRootIndex {
    private final Method findByIssuerAndSignatureMethod;
    private final X509TrustManager trustManager;

    public AndroidPlatform$CustomTrustRootIndex(X509TrustManager x509TrustManager, Method method) {
        x509TrustManager.getClass();
        method.getClass();
        this.trustManager = x509TrustManager;
        this.findByIssuerAndSignatureMethod = method;
    }

    private final X509TrustManager component1() {
        return this.trustManager;
    }

    private final Method component2() {
        return this.findByIssuerAndSignatureMethod;
    }

    public static /* synthetic */ AndroidPlatform$CustomTrustRootIndex copy$default(AndroidPlatform$CustomTrustRootIndex androidPlatform$CustomTrustRootIndex, X509TrustManager x509TrustManager, Method method, int i, Object obj) {
        if ((i & 1) != 0) {
            x509TrustManager = androidPlatform$CustomTrustRootIndex.trustManager;
        }
        if ((i & 2) != 0) {
            method = androidPlatform$CustomTrustRootIndex.findByIssuerAndSignatureMethod;
        }
        return androidPlatform$CustomTrustRootIndex.copy(x509TrustManager, method);
    }

    public final AndroidPlatform$CustomTrustRootIndex copy(X509TrustManager x509TrustManager, Method method) {
        x509TrustManager.getClass();
        method.getClass();
        return new AndroidPlatform$CustomTrustRootIndex(x509TrustManager, method);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AndroidPlatform$CustomTrustRootIndex)) {
            return false;
        }
        AndroidPlatform$CustomTrustRootIndex androidPlatform$CustomTrustRootIndex = (AndroidPlatform$CustomTrustRootIndex) obj;
        return nc2.a(this.trustManager, androidPlatform$CustomTrustRootIndex.trustManager) && nc2.a(this.findByIssuerAndSignatureMethod, androidPlatform$CustomTrustRootIndex.findByIssuerAndSignatureMethod);
    }

    @Override // okhttp3.internal.tls.TrustRootIndex
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
        x509Certificate.getClass();
        try {
            Object objInvoke = this.findByIssuerAndSignatureMethod.invoke(this.trustManager, x509Certificate);
            objInvoke.getClass();
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public int hashCode() {
        return (this.trustManager.hashCode() * 31) + this.findByIssuerAndSignatureMethod.hashCode();
    }

    public String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.trustManager + ", findByIssuerAndSignatureMethod=" + this.findByIssuerAndSignatureMethod + ')';
    }
}
