package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$Http2ChannelClosedException extends Http2Exception {
    private static final long serialVersionUID = 4768543442094476971L;

    public StreamBufferingEncoder$Http2ChannelClosedException() {
        super(Http2Error.REFUSED_STREAM, "Connection closed");
    }
}
