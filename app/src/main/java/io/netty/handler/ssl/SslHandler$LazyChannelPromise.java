package io.netty.handler.ssl;

import io.netty.channel.Channel;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SslHandler$LazyChannelPromise extends DefaultPromise<Channel> {
    final /* synthetic */ SslHandler this$0;

    private SslHandler$LazyChannelPromise(SslHandler sslHandler) {
        this.this$0 = sslHandler;
    }

    @Override // io.netty.util.concurrent.DefaultPromise
    public void checkDeadLock() {
        if (SslHandler.access$900(this.this$0) == null) {
            return;
        }
        super.checkDeadLock();
    }

    @Override // io.netty.util.concurrent.DefaultPromise
    public EventExecutor executor() {
        if (SslHandler.access$900(this.this$0) != null) {
            return SslHandler.access$900(this.this$0).executor();
        }
        mq5.a();
        return null;
    }

    public /* synthetic */ SslHandler$LazyChannelPromise(SslHandler sslHandler, SslHandler$1 sslHandler$1) {
        this(sslHandler);
    }
}
