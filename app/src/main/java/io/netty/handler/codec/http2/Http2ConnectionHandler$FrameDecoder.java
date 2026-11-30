package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2ConnectionHandler$FrameDecoder extends Http2ConnectionHandler$BaseDecoder {
    final /* synthetic */ Http2ConnectionHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Http2ConnectionHandler$FrameDecoder(Http2ConnectionHandler http2ConnectionHandler) {
        super(http2ConnectionHandler, null);
        this.this$0 = http2ConnectionHandler;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        try {
            Http2ConnectionHandler.access$800(this.this$0).decodeFrame(channelHandlerContext, byteBuf, list);
        } catch (Throwable th) {
            this.this$0.onError(channelHandlerContext, false, th);
        }
    }

    public /* synthetic */ Http2ConnectionHandler$FrameDecoder(Http2ConnectionHandler http2ConnectionHandler, Http2ConnectionHandler$1 http2ConnectionHandler$1) {
        this(http2ConnectionHandler);
    }
}
