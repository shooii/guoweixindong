package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Promise;
import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2StreamChannelBootstrap$1 implements Runnable {
    final /* synthetic */ Http2StreamChannelBootstrap this$0;
    final /* synthetic */ ChannelHandlerContext val$finalCtx;
    final /* synthetic */ Promise val$promise;

    public Http2StreamChannelBootstrap$1(Http2StreamChannelBootstrap http2StreamChannelBootstrap, ChannelHandlerContext channelHandlerContext, Promise promise) {
        this.this$0 = http2StreamChannelBootstrap;
        this.val$finalCtx = channelHandlerContext;
        this.val$promise = promise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Http2StreamChannelBootstrap.access$000(this.this$0).isActive()) {
            this.this$0.open0(this.val$finalCtx, this.val$promise);
        } else {
            this.val$promise.setFailure(new ClosedChannelException());
        }
    }
}
