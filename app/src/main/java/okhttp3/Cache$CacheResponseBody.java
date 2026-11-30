package okhttp3;

import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache$Snapshot;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$CacheResponseBody extends ResponseBody {
    private final BufferedSource bodySource;
    private final String contentLength;
    private final String contentType;
    private final DiskLruCache$Snapshot snapshot;

    public Cache$CacheResponseBody(DiskLruCache$Snapshot diskLruCache$Snapshot, String str, String str2) {
        diskLruCache$Snapshot.getClass();
        this.snapshot = diskLruCache$Snapshot;
        this.contentType = str;
        this.contentLength = str2;
        this.bodySource = Okio.buffer(new Cache$CacheResponseBody$1(diskLruCache$Snapshot.getSource(1), this));
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        String str = this.contentLength;
        if (str != null) {
            return Util.toLongOrDefault(str, -1L);
        }
        return -1L;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        String str = this.contentType;
        if (str != null) {
            return MediaType.Companion.parse(str);
        }
        return null;
    }

    public final DiskLruCache$Snapshot getSnapshot() {
        return this.snapshot;
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        return this.bodySource;
    }
}
