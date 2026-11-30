package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLPrivateKeyMethod;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslContext$PrivateKeyMethod implements SSLPrivateKeyMethod {
    private final OpenSslEngineMap engineMap;
    private final OpenSslPrivateKeyMethod keyMethod;

    public ReferenceCountedOpenSslContext$PrivateKeyMethod(OpenSslEngineMap openSslEngineMap, OpenSslPrivateKeyMethod openSslPrivateKeyMethod) {
        this.engineMap = openSslEngineMap;
        this.keyMethod = openSslPrivateKeyMethod;
    }

    @Override // io.netty.internal.tcnative.SSLPrivateKeyMethod
    public byte[] decrypt(long j, byte[] bArr) throws Exception {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngineAccess$400 = ReferenceCountedOpenSslContext.access$400(this.engineMap, j);
        try {
            return ReferenceCountedOpenSslContext.access$500(this.keyMethod.decrypt(referenceCountedOpenSslEngineAccess$400, bArr));
        } catch (Exception e) {
            referenceCountedOpenSslEngineAccess$400.initHandshakeException(e);
            throw e;
        }
    }

    @Override // io.netty.internal.tcnative.SSLPrivateKeyMethod
    public byte[] sign(long j, int i, byte[] bArr) throws Exception {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngineAccess$400 = ReferenceCountedOpenSslContext.access$400(this.engineMap, j);
        try {
            return ReferenceCountedOpenSslContext.access$500(this.keyMethod.sign(referenceCountedOpenSslEngineAccess$400, i, bArr));
        } catch (Exception e) {
            referenceCountedOpenSslEngineAccess$400.initHandshakeException(e);
            throw e;
        }
    }
}
