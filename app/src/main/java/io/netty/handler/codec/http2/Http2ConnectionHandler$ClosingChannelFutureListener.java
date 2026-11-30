package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2ConnectionHandler$ClosingChannelFutureListener implements ChannelFutureListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean closed;
    private final ChannelHandlerContext ctx;
    private final ChannelPromise promise;
    private final Future<?> timeoutTask;

    public Http2ConnectionHandler$ClosingChannelFutureListener(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise, long j, TimeUnit timeUnit) {
        this.ctx = channelHandlerContext;
        this.promise = channelPromise;
        this.timeoutTask = channelHandlerContext.executor().schedule((Runnable) new Http2ConnectionHandler$ClosingChannelFutureListener$1(this), j, timeUnit);
    }

    public static /* synthetic */ void access$1300(Http2ConnectionHandler$ClosingChannelFutureListener http2ConnectionHandler$ClosingChannelFutureListener) {
        http2ConnectionHandler$ClosingChannelFutureListener.doClose();
    }

    private void doClose() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        ChannelPromise channelPromise = this.promise;
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelPromise == null) {
            channelHandlerContext.close();
        } else {
            channelHandlerContext.close(channelPromise);
        }
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Future<?> future = this.timeoutTask;
        if (future != null) {
            future.cancel(false);
        }
        doClose();
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public Http2ConnectionHandler$ClosingChannelFutureListener(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        this.ctx = channelHandlerContext;
        this.promise = channelPromise;
        this.timeoutTask = null;
    }
}
