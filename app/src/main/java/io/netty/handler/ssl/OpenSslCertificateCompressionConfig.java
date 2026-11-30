package io.netty.handler.ssl;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslCertificateCompressionConfig implements Iterable<OpenSslCertificateCompressionConfig$AlgorithmConfig> {
    private final List<OpenSslCertificateCompressionConfig$AlgorithmConfig> pairList;

    private OpenSslCertificateCompressionConfig(OpenSslCertificateCompressionConfig$AlgorithmConfig... openSslCertificateCompressionConfig$AlgorithmConfigArr) {
        this.pairList = Collections.unmodifiableList(Arrays.asList(openSslCertificateCompressionConfig$AlgorithmConfigArr));
    }

    public static OpenSslCertificateCompressionConfig$Builder newBuilder() {
        return new OpenSslCertificateCompressionConfig$Builder(null);
    }

    @Override // java.lang.Iterable
    public Iterator<OpenSslCertificateCompressionConfig$AlgorithmConfig> iterator() {
        return this.pairList.iterator();
    }

    public /* synthetic */ OpenSslCertificateCompressionConfig(OpenSslCertificateCompressionConfig$AlgorithmConfig[] openSslCertificateCompressionConfig$AlgorithmConfigArr, OpenSslCertificateCompressionConfig$1 openSslCertificateCompressionConfig$1) {
        this(openSslCertificateCompressionConfig$AlgorithmConfigArr);
    }
}
