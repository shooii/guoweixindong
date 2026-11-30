package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2FrameReader$1 extends DefaultHttp2FrameReader$HeadersContinuation {
    final /* synthetic */ DefaultHttp2FrameReader this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ boolean val$exclusive;
    final /* synthetic */ Http2Flags val$headersFlags;
    final /* synthetic */ int val$headersStreamId;
    final /* synthetic */ int val$padding;
    final /* synthetic */ int val$streamDependency;
    final /* synthetic */ short val$weight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2FrameReader$1(DefaultHttp2FrameReader defaultHttp2FrameReader, int i, ChannelHandlerContext channelHandlerContext, int i2, short s, boolean z, int i3, Http2Flags http2Flags) {
        super(defaultHttp2FrameReader, null);
        this.this$0 = defaultHttp2FrameReader;
        this.val$headersStreamId = i;
        this.val$ctx = channelHandlerContext;
        this.val$streamDependency = i2;
        this.val$weight = s;
        this.val$exclusive = z;
        this.val$padding = i3;
        this.val$headersFlags = http2Flags;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation
    public int getStreamId() {
        return this.val$headersStreamId;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation
    public void processFragment(boolean z, ByteBuf byteBuf, int i, Http2FrameListener http2FrameListener) throws Http2Exception {
        DefaultHttp2FrameReader$HeadersBlockBuilder defaultHttp2FrameReader$HeadersBlockBuilderHeadersBlockBuilder = headersBlockBuilder();
        defaultHttp2FrameReader$HeadersBlockBuilderHeadersBlockBuilder.addFragment(byteBuf, i, this.val$ctx.alloc(), z);
        if (z) {
            http2FrameListener.onHeadersRead(this.val$ctx, this.val$headersStreamId, defaultHttp2FrameReader$HeadersBlockBuilderHeadersBlockBuilder.headers(), this.val$streamDependency, this.val$weight, this.val$exclusive, this.val$padding, this.val$headersFlags.endOfStream());
        }
    }
}
