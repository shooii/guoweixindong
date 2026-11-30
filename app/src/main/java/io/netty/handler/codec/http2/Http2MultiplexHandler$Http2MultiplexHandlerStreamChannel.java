package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel extends AbstractHttp2StreamChannel {
    final /* synthetic */ Http2MultiplexHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel(Http2MultiplexHandler http2MultiplexHandler, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, ChannelHandler channelHandler) {
        super(http2FrameCodec$DefaultHttp2FrameStream, Http2MultiplexHandler.access$004(http2MultiplexHandler), channelHandler);
        this.this$0 = http2MultiplexHandler;
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public void addChannelToReadCompletePendingQueue() {
        while (!Http2MultiplexHandler.access$200(this.this$0).offer(this)) {
            Http2MultiplexHandler.access$300(this.this$0);
        }
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public boolean isParentReadInProgress() {
        return Http2MultiplexHandler.access$100(this.this$0);
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public ChannelHandlerContext parentContext() {
        return Http2MultiplexHandler.access$400(this.this$0);
    }
}
