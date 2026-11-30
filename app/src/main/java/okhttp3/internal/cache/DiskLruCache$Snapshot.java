package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.Util;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$Snapshot implements Closeable {
    private final String key;
    private final long[] lengths;
    private final long sequenceNumber;
    private final List<Source> sources;
    final /* synthetic */ DiskLruCache this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public DiskLruCache$Snapshot(DiskLruCache diskLruCache, String str, long j, List<? extends Source> list, long[] jArr) {
        str.getClass();
        list.getClass();
        jArr.getClass();
        this.this$0 = diskLruCache;
        this.key = str;
        this.sequenceNumber = j;
        this.sources = list;
        this.lengths = jArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator<Source> it = this.sources.iterator();
        while (it.hasNext()) {
            Util.closeQuietly(it.next());
        }
    }

    public final DiskLruCache$Editor edit() throws IOException {
        return this.this$0.edit(this.key, this.sequenceNumber);
    }

    public final long getLength(int i) {
        return this.lengths[i];
    }

    public final Source getSource(int i) {
        return this.sources.get(i);
    }

    public final String key() {
        return this.key;
    }
}
