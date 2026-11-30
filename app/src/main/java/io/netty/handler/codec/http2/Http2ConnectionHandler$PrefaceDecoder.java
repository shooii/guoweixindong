package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.CharsetUtil;
import java.util.List;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2ConnectionHandler$PrefaceDecoder extends Http2ConnectionHandler$BaseDecoder {
    private ByteBuf clientPrefaceString;
    private boolean prefaceSent;
    final /* synthetic */ Http2ConnectionHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2ConnectionHandler$PrefaceDecoder(Http2ConnectionHandler http2ConnectionHandler, ChannelHandlerContext channelHandlerContext) throws Exception {
        super(http2ConnectionHandler, null);
        this.this$0 = http2ConnectionHandler;
        this.clientPrefaceString = Http2ConnectionHandler.access$200(Http2ConnectionHandler.access$100(http2ConnectionHandler).connection());
        sendPreface(channelHandlerContext);
    }

    private void cleanup() {
        ByteBuf byteBuf = this.clientPrefaceString;
        if (byteBuf != null) {
            byteBuf.release();
            this.clientPrefaceString = null;
        }
    }

    private boolean readClientPrefaceString(ByteBuf byteBuf) throws Http2Exception {
        ByteBuf byteBuf2 = this.clientPrefaceString;
        if (byteBuf2 == null) {
            return true;
        }
        int iMin = Math.min(byteBuf.readableBytes(), byteBuf2.readableBytes());
        if (iMin != 0) {
            int i = byteBuf.readerIndex();
            ByteBuf byteBuf3 = this.clientPrefaceString;
            if (ByteBufUtil.equals(byteBuf, i, byteBuf3, byteBuf3.readerIndex(), iMin)) {
                byteBuf.skipBytes(iMin);
                this.clientPrefaceString.skipBytes(iMin);
                if (this.clientPrefaceString.isReadable()) {
                    return false;
                }
                this.clientPrefaceString.release();
                this.clientPrefaceString = null;
                return true;
            }
        }
        int iIndexOf = ByteBufUtil.indexOf(Http2ConnectionHandler.access$600(), byteBuf.slice(byteBuf.readerIndex(), Math.min(byteBuf.readableBytes(), Segment.SHARE_MINIMUM)));
        if (iIndexOf != -1) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Unexpected HTTP/1.x request: %s", byteBuf.toString(byteBuf.readerIndex(), iIndexOf - byteBuf.readerIndex(), CharsetUtil.US_ASCII));
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP/2 client preface string missing or corrupt. Hex dump for received bytes: %s", ByteBufUtil.hexDump(byteBuf, byteBuf.readerIndex(), Math.min(byteBuf.readableBytes(), this.clientPrefaceString.readableBytes())));
    }

    private void sendPreface(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.prefaceSent || !channelHandlerContext.channel().isActive()) {
            return;
        }
        this.prefaceSent = true;
        boolean zIsServer = this.this$0.connection().isServer();
        if (!zIsServer) {
            channelHandlerContext.write(Http2CodecUtil.connectionPrefaceBuf()).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
        }
        Http2ConnectionHandler.access$100(this.this$0).writeSettings(channelHandlerContext, Http2ConnectionHandler.access$700(this.this$0), channelHandlerContext.newPromise()).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
        if (zIsServer) {
            return;
        }
        this.this$0.userEventTriggered(channelHandlerContext, Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE);
    }

    private boolean verifyFirstFrameIsSettings(ByteBuf byteBuf) throws Http2Exception {
        if (byteBuf.readableBytes() < 5) {
            return false;
        }
        short unsignedByte = byteBuf.getUnsignedByte(byteBuf.readerIndex() + 3);
        short unsignedByte2 = byteBuf.getUnsignedByte(byteBuf.readerIndex() + 4);
        if (unsignedByte == 4 && (unsignedByte2 & 1) == 0) {
            return true;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "First received frame was not SETTINGS. Hex dump for first 5 bytes: %s", ByteBufUtil.hexDump(byteBuf, byteBuf.readerIndex(), 5));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        sendPreface(channelHandlerContext);
        if (Http2ConnectionHandler.access$500(this.this$0)) {
            channelHandlerContext.flush();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanup();
        super.channelInactive(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        try {
            if (channelHandlerContext.channel().isActive() && readClientPrefaceString(byteBuf) && verifyFirstFrameIsSettings(byteBuf)) {
                Http2ConnectionHandler http2ConnectionHandler = this.this$0;
                Http2ConnectionHandler.access$302(http2ConnectionHandler, new Http2ConnectionHandler$FrameDecoder(http2ConnectionHandler, null));
                Http2ConnectionHandler.access$300(this.this$0).decode(channelHandlerContext, byteBuf, list);
            }
        } catch (Throwable th) {
            this.this$0.onError(channelHandlerContext, false, th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanup();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder
    public boolean prefaceSent() {
        return this.prefaceSent;
    }
}
