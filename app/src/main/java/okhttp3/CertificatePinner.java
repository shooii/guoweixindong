package okhttp3;

import defpackage.be;
import defpackage.ev1;
import defpackage.hf0;
import defpackage.nc2;
import defpackage.ts0;
import defpackage.y45;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CertificatePinner {
    public static final CertificatePinner$Companion Companion = new CertificatePinner$Companion(null);
    public static final CertificatePinner DEFAULT = new CertificatePinner$Builder().build();
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set<CertificatePinner$Pin> pins;

    public CertificatePinner(Set<CertificatePinner$Pin> set, CertificateChainCleaner certificateChainCleaner) {
        set.getClass();
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public static final String pin(Certificate certificate) {
        return Companion.pin(certificate);
    }

    public static final ByteString sha1Hash(X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    public static final ByteString sha256Hash(X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(String str, List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        str.getClass();
        list.getClass();
        check$okhttp(str, new CertificatePinner$check$1(this, list, str));
    }

    public final void check$okhttp(String str, ev1 ev1Var) throws SSLPeerUnverifiedException {
        str.getClass();
        ev1Var.getClass();
        List<CertificatePinner$Pin> listFindMatchingPins = findMatchingPins(str);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) ev1Var.invoke();
        for (X509Certificate x509Certificate : list) {
            ByteString byteStringSha256Hash = null;
            ByteString byteStringSha1Hash = null;
            for (CertificatePinner$Pin certificatePinner$Pin : listFindMatchingPins) {
                String hashAlgorithm = certificatePinner$Pin.getHashAlgorithm();
                if (nc2.a(hashAlgorithm, "sha256")) {
                    if (byteStringSha256Hash == null) {
                        byteStringSha256Hash = Companion.sha256Hash(x509Certificate);
                    }
                    if (nc2.a(certificatePinner$Pin.getHash(), byteStringSha256Hash)) {
                        return;
                    }
                } else {
                    if (!nc2.a(hashAlgorithm, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + certificatePinner$Pin.getHashAlgorithm());
                    }
                    if (byteStringSha1Hash == null) {
                        byteStringSha1Hash = Companion.sha1Hash(x509Certificate);
                    }
                    if (nc2.a(certificatePinner$Pin.getHash(), byteStringSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(Companion.pin(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (CertificatePinner$Pin certificatePinner$Pin2 : listFindMatchingPins) {
            sb.append("\n    ");
            sb.append(certificatePinner$Pin2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return nc2.a(certificatePinner.pins, this.pins) && nc2.a(certificatePinner.certificateChainCleaner, this.certificateChainCleaner);
    }

    public final List<CertificatePinner$Pin> findMatchingPins(String str) {
        str.getClass();
        Set<CertificatePinner$Pin> set = this.pins;
        List<CertificatePinner$Pin> listK = hf0.k();
        for (Object obj : set) {
            if (((CertificatePinner$Pin) obj).matchesHostname(str)) {
                if (listK.isEmpty()) {
                    listK = new ArrayList<>();
                }
                y45.a(listK).add(obj);
            }
        }
        return listK;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    public final Set<CertificatePinner$Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(CertificateChainCleaner certificateChainCleaner) {
        certificateChainCleaner.getClass();
        return nc2.a(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i, ts0 ts0Var) {
        this(set, (i & 2) != 0 ? null : certificateChainCleaner);
    }

    public final void check(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        str.getClass();
        certificateArr.getClass();
        check(str, be.G(certificateArr));
    }
}
