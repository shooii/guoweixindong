package okhttp3.internal.http1;

import defpackage.lt3;
import java.io.IOException;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http1ExchangeCodec$UnknownLengthSource extends Http1ExchangeCodec$AbstractSource {
    private boolean inputExhausted;
    final /* synthetic */ Http1ExchangeCodec this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http1ExchangeCodec$UnknownLengthSource(Http1ExchangeCodec http1ExchangeCodec) {
        super(http1ExchangeCodec);
        this.this$0 = http1ExchangeCodec;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (getClosed()) {
            return;
        }
        if (!this.inputExhausted) {
            responseBodyComplete();
        }
        setClosed(true);
    }

    @Override // okhttp3.internal.http1.Http1ExchangeCodec$AbstractSource, okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (j < 0) {
            lt3.a("byteCount < 0: ", j);
            return 0L;
        }
        if (getClosed()) {
            uk5.a("closed");
            return 0L;
        }
        if (this.inputExhausted) {
            return -1L;
        }
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            return j2;
        }
        this.inputExhausted = true;
        responseBodyComplete();
        return -1L;
    }
}
