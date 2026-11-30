package okhttp3;

import java.io.IOException;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$CacheResponseBody$1 extends ForwardingSource {
    final /* synthetic */ Cache$CacheResponseBody this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cache$CacheResponseBody$1(Source source, Cache$CacheResponseBody cache$CacheResponseBody) {
        super(source);
        this.this$0 = cache$CacheResponseBody;
    }

    @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.this$0.getSnapshot().close();
        super.close();
    }
}
