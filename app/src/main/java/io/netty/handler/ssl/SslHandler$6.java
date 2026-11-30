package io.netty.handler.ssl;

import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$6 implements Runnable {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ Promise val$promise;

    public SslHandler$6(SslHandler sslHandler, Promise promise) {
        this.this$0 = sslHandler;
        this.val$promise = promise;
    }

    @Override // java.lang.Runnable
    public void run() {
        SslHandler.access$2200(this.this$0, this.val$promise);
    }
}
