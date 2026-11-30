package okhttp3;

import defpackage.ap4;
import defpackage.b;
import defpackage.cp4;
import defpackage.nc2;
import defpackage.ra0;
import java.security.cert.X509Certificate;
import okhttp3.internal.HostnamesKt;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CertificatePinner$Pin {
    private final ByteString hash;
    private final String hashAlgorithm;
    private final String pattern;

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    public CertificatePinner$Pin(String str, String str2) {
        String str3;
        String canonicalHost;
        ByteString byteStringDecodeBase64;
        ByteString byteStringDecodeBase65;
        str.getClass();
        str2.getClass();
        if (ap4.B(str, "*.", false, 2, null)) {
            str3 = str;
            if (cp4.P(str3, "*", 1, false, 4, null) != -1) {
            }
            canonicalHost = HostnamesKt.toCanonicalHost(str3);
            if (canonicalHost != null) {
                b.a("Invalid pattern: ", str3);
                throw null;
            }
            this.pattern = canonicalHost;
            if (ap4.B(str2, "sha1/", false, 2, null)) {
                this.hashAlgorithm = "sha1";
                byteStringDecodeBase65 = ByteString.Companion.decodeBase64(str2.substring(5));
                if (byteStringDecodeBase65 != null) {
                    this.hash = byteStringDecodeBase65;
                    return;
                } else {
                    xm5.a("Invalid pin hash: ".concat(str2));
                    throw null;
                }
            }
            if (ap4.B(str2, "sha256/", false, 2, null)) {
                b.a("pins must start with 'sha256/' or 'sha1/': ", str2);
                throw null;
            }
            this.hashAlgorithm = "sha256";
            byteStringDecodeBase64 = ByteString.Companion.decodeBase64(str2.substring(7));
            if (byteStringDecodeBase64 != null) {
                this.hash = byteStringDecodeBase64;
            } else {
                xm5.a("Invalid pin hash: ".concat(str2));
                throw null;
            }
        }
        str3 = str;
        if ((!ap4.B(str3, "**.", false, 2, null) || cp4.P(str3, "*", 2, false, 4, null) != -1) && cp4.P(str3, "*", 0, false, 6, null) != -1) {
            ra0.a("Unexpected pattern: ", str3);
            throw null;
        }
        canonicalHost = HostnamesKt.toCanonicalHost(str3);
        if (canonicalHost != null) {
            b.a("Invalid pattern: ", str3);
            throw null;
        }
        this.pattern = canonicalHost;
        if (ap4.B(str2, "sha1/", false, 2, null)) {
            this.hashAlgorithm = "sha1";
            byteStringDecodeBase65 = ByteString.Companion.decodeBase64(str2.substring(5));
            if (byteStringDecodeBase65 != null) {
                this.hash = byteStringDecodeBase65;
                return;
            } else {
                xm5.a("Invalid pin hash: ".concat(str2));
                throw null;
            }
        }
        if (ap4.B(str2, "sha256/", false, 2, null)) {
            b.a("pins must start with 'sha256/' or 'sha1/': ", str2);
            throw null;
        }
        this.hashAlgorithm = "sha256";
        byteStringDecodeBase64 = ByteString.Companion.decodeBase64(str2.substring(7));
        if (byteStringDecodeBase64 != null) {
            this.hash = byteStringDecodeBase64;
        } else {
            xm5.a("Invalid pin hash: ".concat(str2));
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CertificatePinner$Pin)) {
            return false;
        }
        CertificatePinner$Pin certificatePinner$Pin = (CertificatePinner$Pin) obj;
        return nc2.a(this.pattern, certificatePinner$Pin.pattern) && nc2.a(this.hashAlgorithm, certificatePinner$Pin.hashAlgorithm) && nc2.a(this.hash, certificatePinner$Pin.hash);
    }

    public final ByteString getHash() {
        return this.hash;
    }

    public final String getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public final String getPattern() {
        return this.pattern;
    }

    public int hashCode() {
        return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
    }

    public final boolean matchesCertificate(X509Certificate x509Certificate) {
        x509Certificate.getClass();
        String str = this.hashAlgorithm;
        if (nc2.a(str, "sha256")) {
            return nc2.a(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
        }
        if (nc2.a(str, "sha1")) {
            return nc2.a(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
        }
        return false;
    }

    public final boolean matchesHostname(String str) {
        str.getClass();
        boolean zB = ap4.B(this.pattern, "**.", false, 2, null);
        String str2 = this.pattern;
        if (zB) {
            int length = str2.length() - 3;
            int length2 = str.length() - length;
            return ap4.s(str, str.length() - length, this.pattern, 3, length, false, 16, null) && (length2 == 0 || str.charAt(length2 - 1) == '.');
        }
        boolean zB2 = ap4.B(str2, "*.", false, 2, null);
        String str3 = this.pattern;
        if (!zB2) {
            return nc2.a(str, str3);
        }
        int length3 = str3.length() - 1;
        return ap4.s(str, str.length() - length3, this.pattern, 1, length3, false, 16, null) && cp4.U(str, '.', (str.length() - length3) + (-1), false, 4, null) == -1;
    }

    public String toString() {
        return this.hashAlgorithm + '/' + this.hash.base64();
    }
}
