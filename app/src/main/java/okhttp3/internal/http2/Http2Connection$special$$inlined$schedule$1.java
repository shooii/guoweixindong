package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Connection$special$$inlined$schedule$1 extends Task {
    final /* synthetic */ long $pingIntervalNanos$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$special$$inlined$schedule$1(String str, Http2Connection http2Connection, long j) {
        super(str, false, 2, null);
        this.this$0 = http2Connection;
        this.$pingIntervalNanos$inlined = j;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        boolean z;
        synchronized (this.this$0) {
            if (Http2Connection.access$getIntervalPongsReceived$p(this.this$0) < Http2Connection.access$getIntervalPingsSent$p(this.this$0)) {
                z = true;
            } else {
                Http2Connection.access$setIntervalPingsSent$p(this.this$0, Http2Connection.access$getIntervalPingsSent$p(this.this$0) + 1);
                z = false;
            }
        }
        Http2Connection http2Connection = this.this$0;
        if (z) {
            Http2Connection.access$failConnection(http2Connection, null);
            return -1L;
        }
        http2Connection.writePing(false, 1, 0);
        return this.$pingIntervalNanos$inlined;
    }
}
