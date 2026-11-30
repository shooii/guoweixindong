package okhttp3;

import defpackage.hf0;
import defpackage.nc2;
import defpackage.ts0;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Handshake$Companion {
    public /* synthetic */ Handshake$Companion(ts0 ts0Var) {
        this();
    }

    private final List<Certificate> toImmutableList(Certificate[] certificateArr) {
        return certificateArr != null ? Util.immutableListOf(Arrays.copyOf(certificateArr, certificateArr.length)) : hf0.k();
    }

    /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
    public final Handshake m162deprecated_get(SSLSession sSLSession) throws IOException {
        sSLSession.getClass();
        return get(sSLSession);
    }

    public final Handshake get(SSLSession sSLSession) throws IOException {
        List<Certificate> listK;
        sSLSession.getClass();
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            uk5.a("cipherSuite == null");
            return null;
        }
        if (nc2.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : nc2.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
            sk5.a("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        CipherSuite cipherSuiteForJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            uk5.a("tlsVersion == null");
            return null;
        }
        if (nc2.a("NONE", protocol)) {
            sk5.a("tlsVersion == NONE");
            return null;
        }
        TlsVersion tlsVersionForJavaName = TlsVersion.Companion.forJavaName(protocol);
        try {
            listK = toImmutableList(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listK = hf0.k();
        }
        return new Handshake(tlsVersionForJavaName, cipherSuiteForJavaName, toImmutableList(sSLSession.getLocalCertificates()), new Handshake$Companion$handshake$1(listK));
    }

    private Handshake$Companion() {
    }

    public final Handshake get(TlsVersion tlsVersion, CipherSuite cipherSuite, List<? extends Certificate> list, List<? extends Certificate> list2) {
        tlsVersion.getClass();
        cipherSuite.getClass();
        list.getClass();
        list2.getClass();
        return new Handshake(tlsVersion, cipherSuite, Util.toImmutableList(list2), new Handshake$Companion$get$1(Util.toImmutableList(list)));
    }
}
