package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Connection$ConnectionStream extends DefaultHttp2Connection$DefaultStream {
    final /* synthetic */ DefaultHttp2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2Connection$ConnectionStream(DefaultHttp2Connection defaultHttp2Connection) {
        super(defaultHttp2Connection, 0, Http2Stream$State.IDLE);
        this.this$0 = defaultHttp2Connection;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream close() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream closeLocalSide() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream closeRemoteSide() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream
    public DefaultHttp2Connection$DefaultEndpoint<? extends Http2FlowController> createdBy() {
        return null;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream headersSent(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public boolean isHeadersSent() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public boolean isPushPromiseSent() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public boolean isResetSent() {
        return false;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream open(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream pushPromiseSent() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$DefaultStream, io.netty.handler.codec.http2.Http2Stream
    public Http2Stream resetSent() {
        throw new UnsupportedOperationException();
    }
}
