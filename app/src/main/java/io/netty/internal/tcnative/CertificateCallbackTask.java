package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class CertificateCallbackTask extends SSLTask {
    private final byte[][] asn1DerEncodedPrincipals;
    private final CertificateCallback callback;
    private final byte[] keyTypeBytes;

    public CertificateCallbackTask(long j, byte[] bArr, byte[][] bArr2, CertificateCallback certificateCallback) {
        super(j);
        this.keyTypeBytes = bArr;
        this.asn1DerEncodedPrincipals = bArr2;
        this.callback = certificateCallback;
    }

    @Override // io.netty.internal.tcnative.SSLTask
    public void runTask(long j, SSLTask$TaskCallback sSLTask$TaskCallback) {
        try {
            this.callback.handle(j, this.keyTypeBytes, this.asn1DerEncodedPrincipals);
            sSLTask$TaskCallback.onResult(j, 1);
        } catch (Exception unused) {
            sSLTask$TaskCallback.onResult(j, 0);
        }
    }
}
