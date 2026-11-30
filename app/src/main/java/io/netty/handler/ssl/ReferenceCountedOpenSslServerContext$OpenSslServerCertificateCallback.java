package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateCallback;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslServerContext$OpenSslServerCertificateCallback implements CertificateCallback {
    private final OpenSslEngineMap engineMap;
    private final OpenSslKeyMaterialManager keyManagerHolder;

    public ReferenceCountedOpenSslServerContext$OpenSslServerCertificateCallback(OpenSslEngineMap openSslEngineMap, OpenSslKeyMaterialManager openSslKeyMaterialManager) {
        this.engineMap = openSslEngineMap;
        this.keyManagerHolder = openSslKeyMaterialManager;
    }

    @Override // io.netty.internal.tcnative.CertificateCallback
    public void handle(long j, byte[] bArr, byte[][] bArr2) throws Exception {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j);
        if (referenceCountedOpenSslEngine == null) {
            return;
        }
        try {
            this.keyManagerHolder.setKeyMaterialServerSide(referenceCountedOpenSslEngine);
        } catch (Throwable th) {
            referenceCountedOpenSslEngine.initHandshakeException(th);
            if (!(th instanceof Exception)) {
                throw new SSLException(th);
            }
            throw th;
        }
    }
}
