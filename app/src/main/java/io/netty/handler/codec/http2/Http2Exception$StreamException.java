package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2Exception$StreamException extends Http2Exception {
    private static final long serialVersionUID = 602472544416984384L;
    private final int streamId;

    public Http2Exception$StreamException(int i, Http2Error http2Error, String str) {
        super(http2Error, str, Http2Exception$ShutdownHint.NO_SHUTDOWN);
        this.streamId = i;
    }

    public int streamId() {
        return this.streamId;
    }

    public Http2Exception$StreamException(int i, Http2Error http2Error, String str, Throwable th) {
        super(http2Error, str, th, Http2Exception$ShutdownHint.NO_SHUTDOWN);
        this.streamId = i;
    }
}
