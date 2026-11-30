package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2FrameReader$3 extends DefaultHttp2FrameReader$HeadersContinuation {
    final /* synthetic */ DefaultHttp2FrameReader this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ int val$padding;
    final /* synthetic */ int val$promisedStreamId;
    final /* synthetic */ int val$pushPromiseStreamId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2FrameReader$3(DefaultHttp2FrameReader defaultHttp2FrameReader, int i, ChannelHandlerContext channelHandlerContext, int i2, int i3) {
        super(defaultHttp2FrameReader, null);
        this.this$0 = defaultHttp2FrameReader;
        this.val$pushPromiseStreamId = i;
        this.val$ctx = channelHandlerContext;
        this.val$promisedStreamId = i2;
        this.val$padding = i3;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation
    public int getStreamId() {
        return this.val$pushPromiseStreamId;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation
    public void processFragment(boolean z, ByteBuf byteBuf, int i, Http2FrameListener http2FrameListener) throws Http2Exception {
        headersBlockBuilder().addFragment(byteBuf, i, this.val$ctx.alloc(), z);
        if (z) {
            http2FrameListener.onPushPromiseRead(this.val$ctx, this.val$pushPromiseStreamId, this.val$promisedStreamId, headersBlockBuilder().headers(), this.val$padding);
        }
    }
}
