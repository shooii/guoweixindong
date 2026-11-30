package okhttp3;

import defpackage.lt3;
import defpackage.nc2;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartReader$PartSource implements Source {
    final /* synthetic */ MultipartReader this$0;
    private final Timeout timeout = new Timeout();

    public MultipartReader$PartSource(MultipartReader multipartReader) {
        this.this$0 = multipartReader;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (nc2.a(MultipartReader.access$getCurrentPart$p(this.this$0), this)) {
            MultipartReader.access$setCurrentPart$p(this.this$0, null);
        }
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) {
        buffer.getClass();
        if (j < 0) {
            lt3.a("byteCount < 0: ", j);
            return 0L;
        }
        if (!nc2.a(MultipartReader.access$getCurrentPart$p(this.this$0), this)) {
            uk5.a("closed");
            return 0L;
        }
        Timeout timeout = MultipartReader.access$getSource$p(this.this$0).timeout();
        Timeout timeout2 = this.timeout;
        MultipartReader multipartReader = this.this$0;
        long jTimeoutNanos = timeout.timeoutNanos();
        long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout.timeout(jMinTimeout, timeUnit);
        if (!timeout.hasDeadline()) {
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
            }
            try {
                long jAccess$currentPartBytesRemaining = MultipartReader.access$currentPartBytesRemaining(multipartReader, j);
                return jAccess$currentPartBytesRemaining == 0 ? -1L : MultipartReader.access$getSource$p(multipartReader).read(buffer, jAccess$currentPartBytesRemaining);
            } finally {
                timeout.timeout(jTimeoutNanos, timeUnit);
                if (timeout2.hasDeadline()) {
                    timeout.clearDeadline();
                }
            }
        }
        long jDeadlineNanoTime = timeout.deadlineNanoTime();
        if (timeout2.hasDeadline()) {
            timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
        }
        try {
            long jAccess$currentPartBytesRemaining2 = MultipartReader.access$currentPartBytesRemaining(multipartReader, j);
            return jAccess$currentPartBytesRemaining2 == 0 ? -1L : MultipartReader.access$getSource$p(multipartReader).read(buffer, jAccess$currentPartBytesRemaining2);
        } finally {
            timeout.timeout(jTimeoutNanos, timeUnit);
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(jDeadlineNanoTime);
            }
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }
}
