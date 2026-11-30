package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2FrameCodec$ConnectionListener extends Http2ConnectionAdapter {
    final /* synthetic */ Http2FrameCodec this$0;

    private Http2FrameCodec$ConnectionListener(Http2FrameCodec http2FrameCodec) {
        this.this$0 = http2FrameCodec;
    }

    private void onHttp2StreamStateChanged0(Http2Stream http2Stream) {
        Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream = (Http2FrameCodec$DefaultHttp2FrameStream) http2Stream.getProperty(this.this$0.streamKey);
        if (http2FrameCodec$DefaultHttp2FrameStream != null) {
            Http2FrameCodec http2FrameCodec = this.this$0;
            http2FrameCodec.onHttp2StreamStateChanged(http2FrameCodec.ctx, http2FrameCodec$DefaultHttp2FrameStream);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamActive(Http2Stream http2Stream) {
        Http2FrameCodec.access$700(this.this$0, http2Stream);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamAdded(Http2Stream http2Stream) {
        Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream = (Http2FrameCodec$DefaultHttp2FrameStream) Http2FrameCodec.access$600(this.this$0).remove(http2Stream.id());
        if (http2FrameCodec$DefaultHttp2FrameStream != null) {
            http2FrameCodec$DefaultHttp2FrameStream.setStreamAndProperty(this.this$0.streamKey, http2Stream);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        onHttp2StreamStateChanged0(http2Stream);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamHalfClosed(Http2Stream http2Stream) {
        onHttp2StreamStateChanged0(http2Stream);
    }

    public /* synthetic */ Http2FrameCodec$ConnectionListener(Http2FrameCodec http2FrameCodec, Http2FrameCodec$1 http2FrameCodec$1) {
        this(http2FrameCodec);
    }
}
