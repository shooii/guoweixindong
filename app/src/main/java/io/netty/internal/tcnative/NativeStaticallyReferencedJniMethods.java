package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class NativeStaticallyReferencedJniMethods {
    private NativeStaticallyReferencedJniMethods() {
    }

    public static native int sslCertCompressionDirectionBoth();

    public static native int sslCertCompressionDirectionCompress();

    public static native int sslCertCompressionDirectionDecompress();

    public static native int sslErrorNone();

    public static native int sslErrorSSL();

    public static native int sslErrorSyscall();

    public static native int sslErrorWantAccept();

    public static native int sslErrorWantCertificateVerify();

    public static native int sslErrorWantConnect();

    public static native int sslErrorWantPrivateKeyOperation();

    public static native int sslErrorWantRead();

    public static native int sslErrorWantWrite();

    public static native int sslErrorWantX509Lookup();

    public static native int sslErrorZeroReturn();

    public static native int sslMaxEncryptedLength();

    public static native int sslMaxPlaintextLength();

    public static native int sslMaxRecordLength();

    public static native int sslModeAcceptMovingWriteBuffer();

    public static native int sslModeEnableFalseStart();

    public static native int sslModeEnablePartialWrite();

    public static native int sslModeReleaseBuffers();

    public static native int sslOpAllowUnsafeLegacyRenegotiation();

    public static native int sslOpCipherServerPreference();

    public static native int sslOpLegacyServerConnect();

    public static native int sslOpNoCompression();

    public static native int sslOpNoSSLv2();

    public static native int sslOpNoSSLv3();

    public static native int sslOpNoTLSv1();

    public static native int sslOpNoTLSv11();

    public static native int sslOpNoTLSv12();

    public static native int sslOpNoTLSv13();

    public static native int sslOpNoTicket();

    public static native int sslReceivedShutdown();

    public static native int sslRenegotiateExplicit();

    public static native int sslRenegotiateFreely();

    public static native int sslRenegotiateIgnore();

    public static native int sslRenegotiateNever();

    public static native int sslRenegotiateOnce();

    public static native int sslSendShutdown();

    public static native int sslSessCacheClient();

    public static native int sslSessCacheNoInternalLookup();

    public static native int sslSessCacheNoInternalStore();

    public static native int sslSessCacheOff();

    public static native int sslSessCacheServer();

    public static native int sslSignEcdsaPkcsSha1();

    public static native int sslSignEcdsaSecp256r1Sha256();

    public static native int sslSignEcdsaSecp384r1Sha384();

    public static native int sslSignEcdsaSecp521r1Sha512();

    public static native int sslSignEd25519();

    public static native int sslSignRsaPkcs1Md5Sha1();

    public static native int sslSignRsaPkcsSha1();

    public static native int sslSignRsaPkcsSha256();

    public static native int sslSignRsaPkcsSha384();

    public static native int sslSignRsaPkcsSha512();

    public static native int sslSignRsaPssRsaeSha256();

    public static native int sslSignRsaPssRsaeSha384();

    public static native int sslSignRsaPssRsaeSha512();

    public static native int sslStAccept();

    public static native int sslStConnect();

    public static native int tlsExtCertCompressionBrotli();

    public static native int tlsExtCertCompressionZlib();

    public static native int tlsExtCertCompressionZstd();

    public static native int x509CheckFlagAlwaysCheckSubject();

    public static native int x509CheckFlagDisableWildCards();

    public static native int x509CheckFlagMultiLabelWildCards();

    public static native int x509CheckFlagNoPartialWildCards();

    public static native int x509vErrAkidIssuerSerialMismatch();

    public static native int x509vErrAkidSkidMismatch();

    public static native int x509vErrApplicationVerification();

    public static native int x509vErrCertChainTooLong();

    public static native int x509vErrCertHasExpired();

    public static native int x509vErrCertNotYetValid();

    public static native int x509vErrCertRejected();

    public static native int x509vErrCertRevoked();

    public static native int x509vErrCertSignatureFailure();

    public static native int x509vErrCertUntrusted();

    public static native int x509vErrCrlHasExpired();

    public static native int x509vErrCrlNotYetValid();

    public static native int x509vErrCrlPathValidationError();

    public static native int x509vErrCrlSignatureFailure();

    public static native int x509vErrDaneNoMatch();

    public static native int x509vErrDepthZeroSelfSignedCert();

    public static native int x509vErrDifferntCrlScope();

    public static native int x509vErrEmailMismatch();

    public static native int x509vErrErrorInCertNotAfterField();

    public static native int x509vErrErrorInCertNotBeforeField();

    public static native int x509vErrErrorInCrlLastUpdateField();

    public static native int x509vErrErrorInCrlNextUpdateField();

    public static native int x509vErrExcludedViolation();

    public static native int x509vErrHostnameMismatch();

    public static native int x509vErrInvalidCa();

    public static native int x509vErrInvalidExtension();

    public static native int x509vErrInvalidNonCa();

    public static native int x509vErrInvalidPolicyExtension();

    public static native int x509vErrInvalidPurpose();

    public static native int x509vErrIpAddressMismatch();

    public static native int x509vErrKeyUsageNoCertSign();

    public static native int x509vErrKeyUsageNoCrlSign();

    public static native int x509vErrKeyUsageNoDigitalSignature();

    public static native int x509vErrNoExplicitPolicy();

    public static native int x509vErrOutOfMem();

    public static native int x509vErrPathLengthExceeded();

    public static native int x509vErrPathLoop();

    public static native int x509vErrPermittedViolation();

    public static native int x509vErrProxyCertificatesNotAllowed();

    public static native int x509vErrProxyPathLengthExceeded();

    public static native int x509vErrSelfSignedCertInChain();

    public static native int x509vErrSubjectIssuerMismatch();

    public static native int x509vErrSubtreeMinMax();

    public static native int x509vErrSuiteBCannotSignP384WithP256();

    public static native int x509vErrSuiteBInvalidAlgorithm();

    public static native int x509vErrSuiteBInvalidCurve();

    public static native int x509vErrSuiteBInvalidSignatureAlgorithm();

    public static native int x509vErrSuiteBInvalidVersion();

    public static native int x509vErrSuiteBLosNotAllowed();

    public static native int x509vErrUnableToDecodeIssuerPublicKey();

    public static native int x509vErrUnableToDecryptCertSignature();

    public static native int x509vErrUnableToDecryptCrlSignature();

    public static native int x509vErrUnableToGetCrl();

    public static native int x509vErrUnableToGetCrlIssuer();

    public static native int x509vErrUnableToGetIssuerCert();

    public static native int x509vErrUnableToGetIssuerCertLocally();

    public static native int x509vErrUnableToVerifyLeafSignature();

    public static native int x509vErrUnhandledCriticalCrlExtension();

    public static native int x509vErrUnhandledCriticalExtension();

    public static native int x509vErrUnnestedResource();

    public static native int x509vErrUnspecified();

    public static native int x509vErrUnsupportedConstraintSyntax();

    public static native int x509vErrUnsupportedConstraintType();

    public static native int x509vErrUnsupportedExtensionFeature();

    public static native int x509vErrUnsupportedNameSyntax();

    public static native int x509vOK();
}
