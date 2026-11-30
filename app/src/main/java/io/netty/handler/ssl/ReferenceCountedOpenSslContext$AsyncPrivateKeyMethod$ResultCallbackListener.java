package io.netty.handler.ssl;

import io.netty.internal.tcnative.ResultCallback;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import java.security.SignatureException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener implements FutureListener<byte[]> {
    private final ReferenceCountedOpenSslEngine engine;
    private final ResultCallback<byte[]> resultCallback;
    private final long ssl;

    public ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, long j, ResultCallback<byte[]> resultCallback) {
        this.engine = referenceCountedOpenSslEngine;
        this.ssl = j;
        this.resultCallback = resultCallback;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<byte[]> future) {
        Throwable thCause = future.cause();
        if (thCause == null) {
            try {
                this.resultCallback.onSuccess(this.ssl, ReferenceCountedOpenSslContext.access$500((byte[]) future.getNow()));
                return;
            } catch (SignatureException e) {
                thCause = e;
                this.engine.initHandshakeException(thCause);
            }
        }
        this.resultCallback.onError(this.ssl, thCause);
    }
}
