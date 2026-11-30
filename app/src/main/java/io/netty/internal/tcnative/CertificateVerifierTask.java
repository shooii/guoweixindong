package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class CertificateVerifierTask extends SSLTask {
    private final String authAlgorithm;
    private final CertificateVerifier verifier;
    private final byte[][] x509;

    public CertificateVerifierTask(long j, byte[][] bArr, String str, CertificateVerifier certificateVerifier) {
        super(j);
        this.x509 = bArr;
        this.authAlgorithm = str;
        this.verifier = certificateVerifier;
    }

    @Override // io.netty.internal.tcnative.SSLTask
    public void runTask(long j, SSLTask$TaskCallback sSLTask$TaskCallback) {
        sSLTask$TaskCallback.onResult(j, this.verifier.verify(j, this.x509, this.authAlgorithm));
    }
}
