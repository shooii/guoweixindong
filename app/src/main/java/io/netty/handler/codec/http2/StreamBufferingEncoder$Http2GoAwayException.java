package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$Http2GoAwayException extends Http2Exception {
    private static final long serialVersionUID = 1326785622777291198L;
    private final StreamBufferingEncoder$GoAwayDetail goAwayDetail;

    public StreamBufferingEncoder$Http2GoAwayException(int i, long j, byte[] bArr) {
        this(new StreamBufferingEncoder$GoAwayDetail(i, j, bArr));
    }

    public byte[] debugData() {
        return (byte[]) StreamBufferingEncoder$GoAwayDetail.access$200(this.goAwayDetail).clone();
    }

    public long errorCode() {
        return StreamBufferingEncoder$GoAwayDetail.access$100(this.goAwayDetail);
    }

    public int lastStreamId() {
        return StreamBufferingEncoder$GoAwayDetail.access$000(this.goAwayDetail);
    }

    public StreamBufferingEncoder$Http2GoAwayException(StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        super(Http2Error.STREAM_CLOSED);
        this.goAwayDetail = streamBufferingEncoder$GoAwayDetail;
    }
}
