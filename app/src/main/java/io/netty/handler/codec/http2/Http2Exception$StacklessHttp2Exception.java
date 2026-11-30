package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Exception$StacklessHttp2Exception extends Http2Exception {
    private static final long serialVersionUID = 1077888485687219443L;

    public Http2Exception$StacklessHttp2Exception(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint, boolean z) {
        super(http2Error, str, http2Exception$ShutdownHint, z, null);
    }

    public Http2Exception$StacklessHttp2Exception(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint) {
        super(http2Error, str, http2Exception$ShutdownHint);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
