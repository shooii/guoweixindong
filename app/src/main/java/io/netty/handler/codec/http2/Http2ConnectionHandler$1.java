package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2ConnectionHandler$1 implements ChannelFutureListener {
    final /* synthetic */ Http2ConnectionHandler this$0;
    final /* synthetic */ ChannelFutureListener val$listener;
    final /* synthetic */ ChannelFutureListener val$oldCloseListener;

    public Http2ConnectionHandler$1(Http2ConnectionHandler http2ConnectionHandler, ChannelFutureListener channelFutureListener, ChannelFutureListener channelFutureListener2) {
        this.this$0 = http2ConnectionHandler;
        this.val$oldCloseListener = channelFutureListener;
        this.val$listener = channelFutureListener2;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        try {
            this.val$oldCloseListener.operationComplete(channelFuture);
        } finally {
            this.val$listener.operationComplete(channelFuture);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
