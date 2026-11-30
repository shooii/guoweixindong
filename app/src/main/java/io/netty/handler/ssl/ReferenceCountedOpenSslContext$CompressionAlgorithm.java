package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateCompressionAlgo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslContext$CompressionAlgorithm implements CertificateCompressionAlgo {
    private final OpenSslCertificateCompressionAlgorithm compressionAlgorithm;
    private final OpenSslEngineMap engineMap;

    public ReferenceCountedOpenSslContext$CompressionAlgorithm(OpenSslEngineMap openSslEngineMap, OpenSslCertificateCompressionAlgorithm openSslCertificateCompressionAlgorithm) {
        this.engineMap = openSslEngineMap;
        this.compressionAlgorithm = openSslCertificateCompressionAlgorithm;
    }

    @Override // io.netty.internal.tcnative.CertificateCompressionAlgo
    public int algorithmId() {
        return this.compressionAlgorithm.algorithmId();
    }

    @Override // io.netty.internal.tcnative.CertificateCompressionAlgo
    public byte[] compress(long j, byte[] bArr) throws Exception {
        return this.compressionAlgorithm.compress(ReferenceCountedOpenSslContext.access$400(this.engineMap, j), bArr);
    }

    @Override // io.netty.internal.tcnative.CertificateCompressionAlgo
    public byte[] decompress(long j, int i, byte[] bArr) throws Exception {
        return this.compressionAlgorithm.decompress(ReferenceCountedOpenSslContext.access$400(this.engineMap, j), i, bArr);
    }
}
