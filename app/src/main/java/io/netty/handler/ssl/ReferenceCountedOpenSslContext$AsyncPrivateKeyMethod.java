package io.netty.handler.ssl;

import io.netty.internal.tcnative.AsyncSSLPrivateKeyMethod;
import io.netty.internal.tcnative.ResultCallback;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod implements AsyncSSLPrivateKeyMethod {
    private final OpenSslEngineMap engineMap;
    private final OpenSslAsyncPrivateKeyMethod keyMethod;

    public ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod(OpenSslEngineMap openSslEngineMap, OpenSslAsyncPrivateKeyMethod openSslAsyncPrivateKeyMethod) {
        this.engineMap = openSslEngineMap;
        this.keyMethod = openSslAsyncPrivateKeyMethod;
    }

    @Override // io.netty.internal.tcnative.AsyncSSLPrivateKeyMethod
    public void decrypt(long j, byte[] bArr, ResultCallback<byte[]> resultCallback) {
        try {
            ReferenceCountedOpenSslEngine referenceCountedOpenSslEngineAccess$400 = ReferenceCountedOpenSslContext.access$400(this.engineMap, j);
            this.keyMethod.decrypt(referenceCountedOpenSslEngineAccess$400, bArr).addListener(new ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener(referenceCountedOpenSslEngineAccess$400, j, resultCallback));
        } catch (SSLException e) {
            resultCallback.onError(j, e);
        }
    }

    @Override // io.netty.internal.tcnative.AsyncSSLPrivateKeyMethod
    public void sign(long j, int i, byte[] bArr, ResultCallback<byte[]> resultCallback) {
        try {
            ReferenceCountedOpenSslEngine referenceCountedOpenSslEngineAccess$400 = ReferenceCountedOpenSslContext.access$400(this.engineMap, j);
            this.keyMethod.sign(referenceCountedOpenSslEngineAccess$400, i, bArr).addListener(new ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener(referenceCountedOpenSslEngineAccess$400, j, resultCallback));
        } catch (SSLException e) {
            resultCallback.onError(j, e);
        }
    }
}
