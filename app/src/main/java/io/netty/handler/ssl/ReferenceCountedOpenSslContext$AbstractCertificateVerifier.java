package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateVerifier;
import io.netty.util.internal.PlatformDependent;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorException$BasicReason;
import java.security.cert.CertPathValidatorException$Reason;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateRevokedException;
import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ReferenceCountedOpenSslContext$AbstractCertificateVerifier extends CertificateVerifier {
    private final OpenSslEngineMap engineMap;

    public ReferenceCountedOpenSslContext$AbstractCertificateVerifier(OpenSslEngineMap openSslEngineMap) {
        this.engineMap = openSslEngineMap;
    }

    private static int translateToError(Throwable th) {
        if (th instanceof CertificateRevokedException) {
            return CertificateVerifier.X509_V_ERR_CERT_REVOKED;
        }
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            if (cause instanceof CertPathValidatorException) {
                CertPathValidatorException$Reason reason = ((CertPathValidatorException) cause).getReason();
                if (reason == CertPathValidatorException$BasicReason.EXPIRED) {
                    return CertificateVerifier.X509_V_ERR_CERT_HAS_EXPIRED;
                }
                if (reason == CertPathValidatorException$BasicReason.NOT_YET_VALID) {
                    return CertificateVerifier.X509_V_ERR_CERT_NOT_YET_VALID;
                }
                if (reason == CertPathValidatorException$BasicReason.REVOKED) {
                    return CertificateVerifier.X509_V_ERR_CERT_REVOKED;
                }
            }
        }
        return CertificateVerifier.X509_V_ERR_UNSPECIFIED;
    }

    @Override // io.netty.internal.tcnative.CertificateVerifier
    public final int verify(long j, byte[][] bArr, String str) {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j);
        if (referenceCountedOpenSslEngine == null) {
            return CertificateVerifier.X509_V_ERR_UNSPECIFIED;
        }
        try {
            verify(referenceCountedOpenSslEngine, ReferenceCountedOpenSslContext.certificates(bArr), str);
            return CertificateVerifier.X509_V_OK;
        } catch (Throwable th) {
            ReferenceCountedOpenSslContext.access$300().debug("verification of certificate failed", (Throwable) th);
            referenceCountedOpenSslEngine.initHandshakeException(th);
            if (th instanceof OpenSslCertificateException) {
                return th.errorCode();
            }
            if (th instanceof CertificateExpiredException) {
                return CertificateVerifier.X509_V_ERR_CERT_HAS_EXPIRED;
            }
            if (th instanceof CertificateNotYetValidException) {
                return CertificateVerifier.X509_V_ERR_CERT_NOT_YET_VALID;
            }
            return PlatformDependent.javaVersion() >= 7 ? translateToError(th) : CertificateVerifier.X509_V_ERR_UNSPECIFIED;
        }
    }

    public abstract void verify(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, X509Certificate[] x509CertificateArr, String str) throws Exception;
}
