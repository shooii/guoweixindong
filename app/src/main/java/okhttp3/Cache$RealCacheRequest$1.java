package okhttp3;

import java.io.IOException;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$RealCacheRequest$1 extends ForwardingSink {
    final /* synthetic */ Cache this$0;
    final /* synthetic */ Cache$RealCacheRequest this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cache$RealCacheRequest$1(Cache cache, Cache$RealCacheRequest cache$RealCacheRequest, Sink sink) {
        super(sink);
        this.this$0 = cache;
        this.this$1 = cache$RealCacheRequest;
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Cache cache = this.this$0;
        Cache$RealCacheRequest cache$RealCacheRequest = this.this$1;
        synchronized (cache) {
            if (cache$RealCacheRequest.getDone()) {
                return;
            }
            cache$RealCacheRequest.setDone(true);
            cache.setWriteSuccessCount$okhttp(cache.getWriteSuccessCount$okhttp() + 1);
            super.close();
            Cache$RealCacheRequest.access$getEditor$p(this.this$1).commit();
        }
    }
}
