package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Exception$ClosedStreamCreationException extends Http2Exception {
    private static final long serialVersionUID = -6746542974372246206L;

    public Http2Exception$ClosedStreamCreationException(Http2Error http2Error) {
        super(http2Error);
    }

    public Http2Exception$ClosedStreamCreationException(Http2Error http2Error, String str) {
        super(http2Error, str);
    }

    public Http2Exception$ClosedStreamCreationException(Http2Error http2Error, String str, Throwable th) {
        super(http2Error, str, th);
    }
}
