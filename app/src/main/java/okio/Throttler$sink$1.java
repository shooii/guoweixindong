package okio;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Throttler$sink$1 extends ForwardingSink {
    final /* synthetic */ Throttler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Throttler$sink$1(Sink sink, Throttler throttler) {
        super(sink);
        this.this$0 = throttler;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        while (j > 0) {
            try {
                long jTake$okio = this.this$0.take$okio(j);
                super.write(buffer, jTake$okio);
                j -= jTake$okio;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
        }
    }
}
