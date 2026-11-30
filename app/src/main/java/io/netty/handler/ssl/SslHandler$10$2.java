package io.netty.handler.ssl;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$10$2 implements FutureListener<Channel> {
    final /* synthetic */ SslHandler$10 this$1;
    final /* synthetic */ Future val$closeNotifyReadTimeoutFuture;

    public SslHandler$10$2(SslHandler$10 sslHandler$10, Future future) {
        this.this$1 = sslHandler$10;
        this.val$closeNotifyReadTimeoutFuture = future;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<Channel> future) throws Exception {
        Future future2 = this.val$closeNotifyReadTimeoutFuture;
        if (future2 != null) {
            future2.cancel(false);
        }
        ChannelHandlerContext channelHandlerContext = this.this$1.val$ctx;
        SslHandler.access$2500(channelHandlerContext.close(channelHandlerContext.newPromise()), this.this$1.val$promise);
    }
}
