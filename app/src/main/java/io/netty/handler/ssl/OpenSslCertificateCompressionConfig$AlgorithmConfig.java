package io.netty.handler.ssl;

import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslCertificateCompressionConfig$AlgorithmConfig {
    private final OpenSslCertificateCompressionAlgorithm algorithm;
    private final OpenSslCertificateCompressionConfig$AlgorithmMode mode;

    private OpenSslCertificateCompressionConfig$AlgorithmConfig(OpenSslCertificateCompressionAlgorithm openSslCertificateCompressionAlgorithm, OpenSslCertificateCompressionConfig$AlgorithmMode openSslCertificateCompressionConfig$AlgorithmMode) {
        this.algorithm = (OpenSslCertificateCompressionAlgorithm) ObjectUtil.checkNotNull(openSslCertificateCompressionAlgorithm, "algorithm");
        this.mode = (OpenSslCertificateCompressionConfig$AlgorithmMode) ObjectUtil.checkNotNull(openSslCertificateCompressionConfig$AlgorithmMode, RtspHeaders$Values.MODE);
    }

    public OpenSslCertificateCompressionAlgorithm algorithm() {
        return this.algorithm;
    }

    public OpenSslCertificateCompressionConfig$AlgorithmMode mode() {
        return this.mode;
    }

    public /* synthetic */ OpenSslCertificateCompressionConfig$AlgorithmConfig(OpenSslCertificateCompressionAlgorithm openSslCertificateCompressionAlgorithm, OpenSslCertificateCompressionConfig$AlgorithmMode openSslCertificateCompressionConfig$AlgorithmMode, OpenSslCertificateCompressionConfig$1 openSslCertificateCompressionConfig$1) {
        this(openSslCertificateCompressionAlgorithm, openSslCertificateCompressionConfig$AlgorithmMode);
    }
}
