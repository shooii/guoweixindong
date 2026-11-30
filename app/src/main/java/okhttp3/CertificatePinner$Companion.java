package okhttp3;

import defpackage.ts0;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import okio.ByteString;
import okio.ByteString$Companion;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CertificatePinner$Companion {
    public /* synthetic */ CertificatePinner$Companion(ts0 ts0Var) {
        this();
    }

    public final String pin(Certificate certificate) {
        certificate.getClass();
        if (!(certificate instanceof X509Certificate)) {
            xm5.a("Certificate pinning requires X509 certificates");
            return null;
        }
        return "sha256/" + sha256Hash((X509Certificate) certificate).base64();
    }

    public final ByteString sha1Hash(X509Certificate x509Certificate) {
        x509Certificate.getClass();
        ByteString$Companion byteString$Companion = ByteString.Companion;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        return ByteString$Companion.of$default(byteString$Companion, encoded, 0, 0, 3, null).sha1();
    }

    public final ByteString sha256Hash(X509Certificate x509Certificate) {
        x509Certificate.getClass();
        ByteString$Companion byteString$Companion = ByteString.Companion;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        return ByteString$Companion.of$default(byteString$Companion, encoded, 0, 0, 3, null).sha256();
    }

    private CertificatePinner$Companion() {
    }
}
