package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$Http2ChannelUnsafe$1 implements ChannelFutureListener {
    final /* synthetic */ AbstractHttp2StreamChannel$Http2ChannelUnsafe this$1;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractHttp2StreamChannel$Http2ChannelUnsafe$1(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, ChannelPromise channelPromise) {
        this.this$1 = abstractHttp2StreamChannel$Http2ChannelUnsafe;
        this.val$promise = channelPromise;
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public void operationComplete(ChannelFuture channelFuture) {
        this.val$promise.setSuccess();
    }
}
