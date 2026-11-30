package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2FrameStreamEvent {
    private final Http2FrameStream stream;
    private final Http2FrameStreamEvent$Type type;

    private Http2FrameStreamEvent(Http2FrameStream http2FrameStream, Http2FrameStreamEvent$Type http2FrameStreamEvent$Type) {
        this.stream = http2FrameStream;
        this.type = http2FrameStreamEvent$Type;
    }

    public static Http2FrameStreamEvent stateChanged(Http2FrameStream http2FrameStream) {
        return new Http2FrameStreamEvent(http2FrameStream, Http2FrameStreamEvent$Type.State);
    }

    public static Http2FrameStreamEvent writabilityChanged(Http2FrameStream http2FrameStream) {
        return new Http2FrameStreamEvent(http2FrameStream, Http2FrameStreamEvent$Type.Writability);
    }

    public Http2FrameStream stream() {
        return this.stream;
    }

    public Http2FrameStreamEvent$Type type() {
        return this.type;
    }
}
