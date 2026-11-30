package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$Http2ChannelUnsafe$3 implements ChannelFutureListener {
    final /* synthetic */ AbstractHttp2StreamChannel$Http2ChannelUnsafe this$1;
    final /* synthetic */ long val$bytes;
    final /* synthetic */ boolean val$firstWrite;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractHttp2StreamChannel$Http2ChannelUnsafe$3(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, boolean z, ChannelPromise channelPromise, long j) {
        this.this$1 = abstractHttp2StreamChannel$Http2ChannelUnsafe;
        this.val$firstWrite = z;
        this.val$promise = channelPromise;
        this.val$bytes = j;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        boolean z = this.val$firstWrite;
        AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe = this.this$1;
        if (z) {
            AbstractHttp2StreamChannel$Http2ChannelUnsafe.access$2000(abstractHttp2StreamChannel$Http2ChannelUnsafe, channelFuture, this.val$promise);
        } else {
            AbstractHttp2StreamChannel$Http2ChannelUnsafe.access$2100(abstractHttp2StreamChannel$Http2ChannelUnsafe, channelFuture, this.val$promise);
        }
        AbstractHttp2StreamChannel.access$300(this.this$1.this$0, this.val$bytes, false);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
