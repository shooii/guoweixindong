package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StreamBufferingEncoder$GoAwayDetail {
    private final byte[] debugData;
    private final long errorCode;
    private final int lastStreamId;

    public StreamBufferingEncoder$GoAwayDetail(int i, long j, byte[] bArr) {
        this.lastStreamId = i;
        this.errorCode = j;
        this.debugData = (byte[]) bArr.clone();
    }

    public static /* synthetic */ int access$000(StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        return streamBufferingEncoder$GoAwayDetail.lastStreamId;
    }

    public static /* synthetic */ long access$100(StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        return streamBufferingEncoder$GoAwayDetail.errorCode;
    }

    public static /* synthetic */ byte[] access$200(StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        return streamBufferingEncoder$GoAwayDetail.debugData;
    }
}
