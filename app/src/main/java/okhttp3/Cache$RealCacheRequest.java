package okhttp3;

import java.io.IOException;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache$Editor;
import okio.Sink;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$RealCacheRequest implements CacheRequest {
    private final Sink body;
    private final Sink cacheOut;
    private boolean done;
    private final DiskLruCache$Editor editor;
    final /* synthetic */ Cache this$0;

    public Cache$RealCacheRequest(Cache cache, DiskLruCache$Editor diskLruCache$Editor) {
        diskLruCache$Editor.getClass();
        this.this$0 = cache;
        this.editor = diskLruCache$Editor;
        Sink sinkNewSink = diskLruCache$Editor.newSink(1);
        this.cacheOut = sinkNewSink;
        this.body = new Cache$RealCacheRequest$1(cache, this, sinkNewSink);
    }

    public static final /* synthetic */ DiskLruCache$Editor access$getEditor$p(Cache$RealCacheRequest cache$RealCacheRequest) {
        return cache$RealCacheRequest.editor;
    }

    @Override // okhttp3.internal.cache.CacheRequest
    public void abort() {
        Cache cache = this.this$0;
        synchronized (cache) {
            if (this.done) {
                return;
            }
            this.done = true;
            cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
            Util.closeQuietly(this.cacheOut);
            try {
                this.editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    @Override // okhttp3.internal.cache.CacheRequest
    public Sink body() {
        return this.body;
    }

    public final boolean getDone() {
        return this.done;
    }

    public final void setDone(boolean z) {
        this.done = z;
    }
}
