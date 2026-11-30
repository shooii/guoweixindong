package okhttp3.internal.ws;

import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealWebSocket$Close {
    private final long cancelAfterCloseMillis;
    private final int code;
    private final ByteString reason;

    public RealWebSocket$Close(int i, ByteString byteString, long j) {
        this.code = i;
        this.reason = byteString;
        this.cancelAfterCloseMillis = j;
    }

    public final long getCancelAfterCloseMillis() {
        return this.cancelAfterCloseMillis;
    }

    public final int getCode() {
        return this.code;
    }

    public final ByteString getReason() {
        return this.reason;
    }
}
