package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2FrameCodec$FrameListener implements Http2FrameListener {
    final /* synthetic */ Http2FrameCodec this$0;

    private Http2FrameCodec$FrameListener(Http2FrameCodec http2FrameCodec) {
        this.this$0 = http2FrameCodec;
    }

    private Http2FrameStream requireStream(int i) {
        Http2FrameStream http2FrameStream = (Http2FrameStream) this.this$0.connection().stream(i).getProperty(this.this$0.streamKey);
        if (http2FrameStream != null) {
            return http2FrameStream;
        }
        ih2.a("Stream object required for identifier: ", i);
        return null;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2DataFrame(byteBuf, z, i2).stream(requireStream(i)).retain());
        return 0;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2GoAwayFrame(i, j, byteBuf).retain());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2HeadersFrame(http2Headers, z, i2).stream(requireStream(i)));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2PingFrame(j, true));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingRead(ChannelHandlerContext channelHandlerContext, long j) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2PingFrame(j, false));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z) {
        if (this.this$0.connection().stream(i) == null) {
            return;
        }
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2PriorityFrame(i2, s, z).stream(requireStream(i)));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3) {
        Http2FrameCodec http2FrameCodec = this.this$0;
        DefaultHttp2PushPromiseFrame defaultHttp2PushPromiseFrame = new DefaultHttp2PushPromiseFrame(http2Headers, i3, i2);
        Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream = new Http2FrameCodec$DefaultHttp2FrameStream();
        Http2FrameCodec http2FrameCodec2 = this.this$0;
        http2FrameCodec.onHttp2Frame(channelHandlerContext, defaultHttp2PushPromiseFrame.pushStream(http2FrameCodec$DefaultHttp2FrameStream.setStreamAndProperty(http2FrameCodec2.streamKey, http2FrameCodec2.connection().stream(i2))).stream(requireStream(i)));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i, long j) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2ResetFrame(j).stream(requireStream(i)));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) {
        this.this$0.onHttp2Frame(channelHandlerContext, Http2SettingsAckFrame.INSTANCE);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) {
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2SettingsFrame(http2Settings));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf) {
        if (i == 0) {
            return;
        }
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2UnknownFrame(b, http2Flags, byteBuf).stream(requireStream(i)).retain());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i, int i2) {
        if (i == 0) {
            return;
        }
        this.this$0.onHttp2Frame(channelHandlerContext, new DefaultHttp2WindowUpdateFrame(i2).stream(requireStream(i)));
    }

    public /* synthetic */ Http2FrameCodec$FrameListener(Http2FrameCodec http2FrameCodec, Http2FrameCodec$1 http2FrameCodec$1) {
        this(http2FrameCodec);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2) {
        onHeadersRead(channelHandlerContext, i, http2Headers, i3, z2);
    }
}
