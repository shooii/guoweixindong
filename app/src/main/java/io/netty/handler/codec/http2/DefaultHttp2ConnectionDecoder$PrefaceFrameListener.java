package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2ConnectionDecoder$PrefaceFrameListener implements Http2FrameListener {
    final /* synthetic */ DefaultHttp2ConnectionDecoder this$0;

    private DefaultHttp2ConnectionDecoder$PrefaceFrameListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        this.this$0 = defaultHttp2ConnectionDecoder;
    }

    private void verifyPrefaceReceived() throws Http2Exception {
        if (!this.this$0.prefaceReceived()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received non-SETTINGS as first frame.", new Object[0]);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z) throws Http2Exception {
        verifyPrefaceReceived();
        return DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onDataRead(channelHandlerContext, i, byteBuf, i2, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) throws Http2Exception {
        this.this$0.onGoAwayRead0(channelHandlerContext, i, j, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onHeadersRead(channelHandlerContext, i, http2Headers, i2, s, z, i3, z2);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onPingAckRead(channelHandlerContext, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onPingRead(channelHandlerContext, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onPriorityRead(channelHandlerContext, i, i2, s, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onPushPromiseRead(channelHandlerContext, i, i2, http2Headers, i3);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i, long j) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onRstStreamRead(channelHandlerContext, i, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onSettingsAckRead(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
        if (!this.this$0.prefaceReceived()) {
            DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder = this.this$0;
            DefaultHttp2ConnectionDecoder.access$1302(defaultHttp2ConnectionDecoder, new DefaultHttp2ConnectionDecoder$FrameReadListener(defaultHttp2ConnectionDecoder, null));
        }
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onSettingsRead(channelHandlerContext, http2Settings);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
        this.this$0.onUnknownFrame0(channelHandlerContext, b, i, http2Flags, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i, int i2) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onWindowUpdateRead(channelHandlerContext, i, i2);
    }

    public /* synthetic */ DefaultHttp2ConnectionDecoder$PrefaceFrameListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, DefaultHttp2ConnectionDecoder$1 defaultHttp2ConnectionDecoder$1) {
        this(defaultHttp2ConnectionDecoder);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z) throws Http2Exception {
        verifyPrefaceReceived();
        DefaultHttp2ConnectionDecoder.access$1300(this.this$0).onHeadersRead(channelHandlerContext, i, http2Headers, i2, z);
    }
}
