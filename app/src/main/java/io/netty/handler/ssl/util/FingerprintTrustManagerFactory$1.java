package io.netty.handler.ssl.util;

import io.netty.util.internal.EmptyArrays;
import java.security.MessageDigest;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FingerprintTrustManagerFactory$1 implements X509TrustManager {
    final /* synthetic */ FingerprintTrustManagerFactory this$0;

    public FingerprintTrustManagerFactory$1(FingerprintTrustManagerFactory fingerprintTrustManagerFactory) {
        this.this$0 = fingerprintTrustManagerFactory;
    }

    private void checkTrusted(String str, X509Certificate[] x509CertificateArr) throws CertificateException {
        X509Certificate x509Certificate = x509CertificateArr[0];
        byte[] bArrFingerprint = fingerprint(x509Certificate);
        for (byte[] bArr : FingerprintTrustManagerFactory.access$000(this.this$0)) {
            if (Arrays.equals(bArrFingerprint, bArr)) {
                return;
            }
        }
        throw new CertificateException(str + " certificate with unknown fingerprint: " + x509Certificate.getSubjectDN());
    }

    private byte[] fingerprint(X509Certificate x509Certificate) throws CertificateEncodingException {
        MessageDigest messageDigest = (MessageDigest) FingerprintTrustManagerFactory.access$100(this.this$0).get();
        messageDigest.reset();
        return messageDigest.digest(x509Certificate.getEncoded());
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        checkTrusted("client", x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        checkTrusted("server", x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return EmptyArrays.EMPTY_X509_CERTIFICATES;
    }
}
