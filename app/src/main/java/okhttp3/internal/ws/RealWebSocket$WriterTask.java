package okhttp3.internal.ws;

import java.io.IOException;
import okhttp3.internal.concurrent.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealWebSocket$WriterTask extends Task {
    final /* synthetic */ RealWebSocket this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealWebSocket$WriterTask(RealWebSocket realWebSocket) {
        super(RealWebSocket.access$getName$p(realWebSocket) + " writer", false, 2, null);
        this.this$0 = realWebSocket;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        try {
            return this.this$0.writeOneFrame$okhttp() ? 0L : -1L;
        } catch (IOException e) {
            this.this$0.failWebSocket(e, null);
            return -1L;
        }
    }
}
