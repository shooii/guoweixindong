package io.netty.handler.codec.compression;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JZlibEncoder$3 implements ChannelFutureListener {
    final /* synthetic */ JZlibEncoder this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ Future val$future;
    final /* synthetic */ ChannelPromise val$promise;

    public JZlibEncoder$3(JZlibEncoder jZlibEncoder, Future future, ChannelPromise channelPromise, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = jZlibEncoder;
        this.val$future = future;
        this.val$promise = channelPromise;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        this.val$future.cancel(true);
        if (this.val$promise.isDone()) {
            return;
        }
        this.val$ctx.close(this.val$promise);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
