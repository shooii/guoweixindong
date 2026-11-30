package okhttp3.internal.ws;

import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealWebSocket$Message {
    private final ByteString data;
    private final int formatOpcode;

    public RealWebSocket$Message(int i, ByteString byteString) {
        byteString.getClass();
        this.formatOpcode = i;
        this.data = byteString;
    }

    public final ByteString getData() {
        return this.data;
    }

    public final int getFormatOpcode() {
        return this.formatOpcode;
    }
}
