package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2StreamChannelBootstrap$2 implements ChannelFutureListener {
    final /* synthetic */ Http2StreamChannelBootstrap this$0;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ Http2StreamChannel val$streamChannel;

    public Http2StreamChannelBootstrap$2(Http2StreamChannelBootstrap http2StreamChannelBootstrap, Promise promise, Http2StreamChannel http2StreamChannel) {
        this.this$0 = http2StreamChannelBootstrap;
        this.val$promise = promise;
        this.val$streamChannel = http2StreamChannel;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            this.val$promise.setSuccess(this.val$streamChannel);
            return;
        }
        if (channelFuture.isCancelled()) {
            this.val$promise.cancel(false);
            return;
        }
        boolean zIsRegistered = this.val$streamChannel.isRegistered();
        Http2StreamChannel http2StreamChannel = this.val$streamChannel;
        if (zIsRegistered) {
            http2StreamChannel.close();
        } else {
            http2StreamChannel.unsafe().closeForcibly();
        }
        this.val$promise.setFailure(channelFuture.cause());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
