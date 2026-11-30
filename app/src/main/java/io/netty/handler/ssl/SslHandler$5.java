package io.netty.handler.ssl;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$5 implements FutureListener<Channel> {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public SslHandler$5(SslHandler sslHandler, ChannelPromise channelPromise) {
        this.this$0 = sslHandler;
        this.val$promise = channelPromise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<Channel> future) {
        this.val$promise.setSuccess();
    }
}
