package okhttp3.internal.cache;

import defpackage.y55;
import java.io.IOException;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$Entry$newSource$1 extends ForwardingSource {
    private boolean closed;
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache$Entry this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Entry$newSource$1(Source source, DiskLruCache diskLruCache, DiskLruCache$Entry diskLruCache$Entry) {
        super(source);
        this.this$0 = diskLruCache;
        this.this$1 = diskLruCache$Entry;
    }

    @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.closed) {
            return;
        }
        this.closed = true;
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache$Entry diskLruCache$Entry = this.this$1;
        synchronized (diskLruCache) {
            try {
                diskLruCache$Entry.setLockingSourceCount$okhttp(diskLruCache$Entry.getLockingSourceCount$okhttp() - 1);
                if (diskLruCache$Entry.getLockingSourceCount$okhttp() == 0 && diskLruCache$Entry.getZombie$okhttp()) {
                    diskLruCache.removeEntry$okhttp(diskLruCache$Entry);
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
