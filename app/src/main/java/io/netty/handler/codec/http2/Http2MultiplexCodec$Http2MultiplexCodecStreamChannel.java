package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2MultiplexCodec$Http2MultiplexCodecStreamChannel extends AbstractHttp2StreamChannel {
    final /* synthetic */ Http2MultiplexCodec this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2MultiplexCodec$Http2MultiplexCodecStreamChannel(Http2MultiplexCodec http2MultiplexCodec, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, ChannelHandler channelHandler) {
        super(http2FrameCodec$DefaultHttp2FrameStream, Http2MultiplexCodec.access$004(http2MultiplexCodec), channelHandler);
        this.this$0 = http2MultiplexCodec;
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public void addChannelToReadCompletePendingQueue() {
        while (!Http2MultiplexCodec.access$200(this.this$0).offer(this)) {
            Http2MultiplexCodec.access$300(this.this$0);
        }
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public void flush0(ChannelHandlerContext channelHandlerContext) {
        this.this$0.flush0(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public boolean isParentReadInProgress() {
        return Http2MultiplexCodec.access$100(this.this$0);
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public ChannelHandlerContext parentContext() {
        return this.this$0.ctx;
    }

    @Override // io.netty.handler.codec.http2.AbstractHttp2StreamChannel
    public ChannelFuture write0(ChannelHandlerContext channelHandlerContext, Object obj) {
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        this.this$0.write(channelHandlerContext, obj, channelPromiseNewPromise);
        return channelPromiseNewPromise;
    }
}
