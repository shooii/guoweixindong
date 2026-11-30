package okio;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Timeout$Companion$NONE$1 extends Timeout {
    @Override // okio.Timeout
    public Timeout timeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this;
    }

    @Override // okio.Timeout
    public void throwIfReached() {
    }

    @Override // okio.Timeout
    public Timeout deadlineNanoTime(long j) {
        return this;
    }
}
