package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2ConnectionDecoder$ContentLength {
    private final long expected;
    private long seen;

    public DefaultHttp2ConnectionDecoder$ContentLength(long j) {
        this.expected = j;
    }

    public void increaseReceivedBytes(boolean z, int i, int i2, boolean z2) throws Http2Exception {
        long j = this.seen + ((long) i2);
        this.seen = j;
        if (j < 0) {
            throw Http2Exception.streamError(i, Http2Error.PROTOCOL_ERROR, "Received amount of data did overflow and so not match content-length header %d", Long.valueOf(this.expected));
        }
        long j2 = this.expected;
        if (j > j2) {
            throw Http2Exception.streamError(i, Http2Error.PROTOCOL_ERROR, "Received amount of data %d does not match content-length header %d", Long.valueOf(j), Long.valueOf(this.expected));
        }
        if (z2) {
            if ((j != 0 || z) && j2 > j) {
                throw Http2Exception.streamError(i, Http2Error.PROTOCOL_ERROR, "Received amount of data %d does not match content-length header %d", Long.valueOf(j), Long.valueOf(this.expected));
            }
        }
    }
}
