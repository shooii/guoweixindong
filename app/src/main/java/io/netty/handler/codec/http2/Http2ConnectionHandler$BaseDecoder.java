package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class Http2ConnectionHandler$BaseDecoder {
    final /* synthetic */ Http2ConnectionHandler this$0;

    private Http2ConnectionHandler$BaseDecoder(Http2ConnectionHandler http2ConnectionHandler) {
        this.this$0 = http2ConnectionHandler;
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.this$0.encoder().close();
        this.this$0.decoder().close();
        this.this$0.connection().close(channelHandlerContext.voidPromise());
    }

    public abstract void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception;

    public boolean prefaceSent() {
        return true;
    }

    public /* synthetic */ Http2ConnectionHandler$BaseDecoder(Http2ConnectionHandler http2ConnectionHandler, Http2ConnectionHandler$1 http2ConnectionHandler$1) {
        this(http2ConnectionHandler);
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
    }
}
