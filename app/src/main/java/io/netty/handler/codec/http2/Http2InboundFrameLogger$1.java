package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2InboundFrameLogger$1 implements Http2FrameListener {
    final /* synthetic */ Http2InboundFrameLogger this$0;
    final /* synthetic */ Http2FrameListener val$listener;

    public Http2InboundFrameLogger$1(Http2InboundFrameLogger http2InboundFrameLogger, Http2FrameListener http2FrameListener) {
        this.this$0 = http2InboundFrameLogger;
        this.val$listener = http2FrameListener;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logData(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, byteBuf, i2, z);
        return this.val$listener.onDataRead(channelHandlerContext, i, byteBuf, i2, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logGoAway(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, j, byteBuf);
        this.val$listener.onGoAwayRead(channelHandlerContext, i, j, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logHeaders(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, http2Headers, i2, s, z, i3, z2);
        this.val$listener.onHeadersRead(channelHandlerContext, i, http2Headers, i2, s, z, i3, z2);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logPingAck(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, j);
        this.val$listener.onPingAckRead(channelHandlerContext, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logPing(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, j);
        this.val$listener.onPingRead(channelHandlerContext, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logPriority(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, i2, s, z);
        this.val$listener.onPriorityRead(channelHandlerContext, i, i2, s, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logPushPromise(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, i2, http2Headers, i3);
        this.val$listener.onPushPromiseRead(channelHandlerContext, i, i2, http2Headers, i3);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i, long j) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logRstStream(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, j);
        this.val$listener.onRstStreamRead(channelHandlerContext, i, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logSettingsAck(Http2FrameLogger$Direction.INBOUND, channelHandlerContext);
        this.val$listener.onSettingsAckRead(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logSettings(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, http2Settings);
        this.val$listener.onSettingsRead(channelHandlerContext, http2Settings);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logUnknownFrame(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, b, i, http2Flags, byteBuf);
        this.val$listener.onUnknownFrame(channelHandlerContext, b, i, http2Flags, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i, int i2) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logWindowsUpdate(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, i2);
        this.val$listener.onWindowUpdateRead(channelHandlerContext, i, i2);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z) throws Http2Exception {
        Http2InboundFrameLogger.access$000(this.this$0).logHeaders(Http2FrameLogger$Direction.INBOUND, channelHandlerContext, i, http2Headers, i2, z);
        this.val$listener.onHeadersRead(channelHandlerContext, i, http2Headers, i2, z);
    }
}
