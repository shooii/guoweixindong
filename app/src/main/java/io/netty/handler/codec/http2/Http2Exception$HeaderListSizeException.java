package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Exception$HeaderListSizeException extends Http2Exception$StreamException {
    private static final long serialVersionUID = -8807603212183882637L;
    private final boolean decode;

    public Http2Exception$HeaderListSizeException(int i, Http2Error http2Error, String str, boolean z) {
        super(i, http2Error, str);
        this.decode = z;
    }

    public boolean duringDecode() {
        return this.decode;
    }
}
