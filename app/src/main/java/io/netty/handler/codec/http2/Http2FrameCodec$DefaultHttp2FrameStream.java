package io.netty.handler.codec.http2;

import io.netty.channel.Channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2FrameCodec$DefaultHttp2FrameStream implements Http2FrameStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    Channel attachment;
    private volatile Http2Stream stream;
    private volatile int id = -1;
    final Http2FrameStreamEvent stateChanged = Http2FrameStreamEvent.stateChanged(this);
    final Http2FrameStreamEvent writabilityChanged = Http2FrameStreamEvent.writabilityChanged(this);

    public static /* synthetic */ int access$502(Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, int i) {
        http2FrameCodec$DefaultHttp2FrameStream.id = i;
        return i;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameStream
    public int id() {
        Http2Stream http2Stream = this.stream;
        return http2Stream == null ? this.id : http2Stream.id();
    }

    public Http2FrameCodec$DefaultHttp2FrameStream setStreamAndProperty(Http2Connection$PropertyKey http2Connection$PropertyKey, Http2Stream http2Stream) {
        this.stream = http2Stream;
        http2Stream.setProperty(http2Connection$PropertyKey, this);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameStream
    public Http2Stream$State state() {
        Http2Stream http2Stream = this.stream;
        return http2Stream == null ? Http2Stream$State.IDLE : http2Stream.state();
    }

    public String toString() {
        return String.valueOf(id());
    }
}
