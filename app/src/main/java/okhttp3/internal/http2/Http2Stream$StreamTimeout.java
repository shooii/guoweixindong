package okhttp3.internal.http2;

import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okio.AsyncTimeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Stream$StreamTimeout extends AsyncTimeout {
    final /* synthetic */ Http2Stream this$0;

    public Http2Stream$StreamTimeout(Http2Stream http2Stream) {
        this.this$0 = http2Stream;
    }

    public final void exitAndThrowIfTimedOut() throws IOException {
        if (exit()) {
            throw newTimeoutException(null);
        }
    }

    @Override // okio.AsyncTimeout
    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(RtspHeaders$Values.TIMEOUT);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    public void timedOut() {
        this.this$0.closeLater(ErrorCode.CANCEL);
        this.this$0.getConnection().sendDegradedPingLater$okhttp();
    }
}
