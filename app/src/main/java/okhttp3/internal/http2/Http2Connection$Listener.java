package okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class Http2Connection$Listener {
    public static final Http2Connection$Listener$Companion Companion = new Http2Connection$Listener$Companion(null);
    public static final Http2Connection$Listener REFUSE_INCOMING_STREAMS = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

    public void onSettings(Http2Connection http2Connection, Settings settings) {
        http2Connection.getClass();
        settings.getClass();
    }

    public abstract void onStream(Http2Stream http2Stream) throws IOException;
}
