package io.netty.handler.ssl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslCertificateCompressionConfig$Builder {
    private final List<OpenSslCertificateCompressionConfig$AlgorithmConfig> algorithmList;

    private OpenSslCertificateCompressionConfig$Builder() {
        this.algorithmList = new ArrayList();
    }

    public OpenSslCertificateCompressionConfig$Builder addAlgorithm(OpenSslCertificateCompressionAlgorithm openSslCertificateCompressionAlgorithm, OpenSslCertificateCompressionConfig$AlgorithmMode openSslCertificateCompressionConfig$AlgorithmMode) {
        this.algorithmList.add(new OpenSslCertificateCompressionConfig$AlgorithmConfig(openSslCertificateCompressionAlgorithm, openSslCertificateCompressionConfig$AlgorithmMode, null));
        return this;
    }

    public OpenSslCertificateCompressionConfig build() {
        return new OpenSslCertificateCompressionConfig((OpenSslCertificateCompressionConfig$AlgorithmConfig[]) this.algorithmList.toArray(new OpenSslCertificateCompressionConfig$AlgorithmConfig[0]), null);
    }

    public /* synthetic */ OpenSslCertificateCompressionConfig$Builder(OpenSslCertificateCompressionConfig$1 openSslCertificateCompressionConfig$1) {
        this();
    }
}
