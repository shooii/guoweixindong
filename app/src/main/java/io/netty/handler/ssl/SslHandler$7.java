package io.netty.handler.ssl;

import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$7 implements Runnable {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ long val$handshakeTimeoutMillis;
    final /* synthetic */ Promise val$localHandshakePromise;

    public SslHandler$7(SslHandler sslHandler, Promise promise, long j) {
        this.this$0 = sslHandler;
        this.val$localHandshakePromise = promise;
        this.val$handshakeTimeoutMillis = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$localHandshakePromise.isDone()) {
            return;
        }
        SslHandshakeTimeoutException sslHandshakeTimeoutException = new SslHandshakeTimeoutException("handshake timed out after " + this.val$handshakeTimeoutMillis + "ms");
        try {
            if (this.val$localHandshakePromise.tryFailure(sslHandshakeTimeoutException)) {
                SslUtils.handleHandshakeFailure(SslHandler.access$900(this.this$0), sslHandshakeTimeoutException, true);
            }
        } finally {
            SslHandler sslHandler = this.this$0;
            SslHandler.access$2300(sslHandler, SslHandler.access$900(sslHandler), sslHandshakeTimeoutException);
        }
    }
}
