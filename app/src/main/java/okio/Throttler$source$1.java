package okio;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Throttler$source$1 extends ForwardingSource {
    final /* synthetic */ Throttler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Throttler$source$1(Source source, Throttler throttler) {
        super(source);
        this.this$0 = throttler;
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws InterruptedIOException {
        buffer.getClass();
        try {
            return super.read(buffer, this.this$0.take$okio(j));
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
