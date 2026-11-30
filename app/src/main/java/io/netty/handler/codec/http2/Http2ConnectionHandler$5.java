package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2ConnectionHandler$5 implements ChannelFutureListener {
    final /* synthetic */ Http2ConnectionHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ByteBuf val$debugData;
    final /* synthetic */ long val$errorCode;
    final /* synthetic */ int val$lastStreamId;

    public Http2ConnectionHandler$5(Http2ConnectionHandler http2ConnectionHandler, ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) {
        this.this$0 = http2ConnectionHandler;
        this.val$ctx = channelHandlerContext;
        this.val$lastStreamId = i;
        this.val$errorCode = j;
        this.val$debugData = byteBuf;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        Http2ConnectionHandler.access$1200(this.val$ctx, this.val$lastStreamId, this.val$errorCode, this.val$debugData, channelFuture);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
