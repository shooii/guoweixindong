package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdyProtocolException$StacklessSpdyProtocolException extends SpdyProtocolException {
    private static final long serialVersionUID = -6302754207557485099L;

    public SpdyProtocolException$StacklessSpdyProtocolException(String str, boolean z) {
        super(str, z, null);
    }

    public SpdyProtocolException$StacklessSpdyProtocolException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
