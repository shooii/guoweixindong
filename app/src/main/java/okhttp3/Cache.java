package okhttp3;

import defpackage.nc2;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.cache.DiskLruCache$Editor;
import okhttp3.internal.cache.DiskLruCache$Snapshot;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.io.FileSystem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache implements Closeable, Flushable {
    public static final Cache$Companion Companion = new Cache$Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    public Cache(File file, long j, FileSystem fileSystem) {
        file.getClass();
        fileSystem.getClass();
        this.cache = new DiskLruCache(fileSystem, file, VERSION, 2, j, TaskRunner.INSTANCE);
    }

    private final void abortQuietly(DiskLruCache$Editor diskLruCache$Editor) {
        if (diskLruCache$Editor != null) {
            try {
                diskLruCache$Editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public static final String key(HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    /* JADX INFO: renamed from: -deprecated_directory, reason: not valid java name */
    public final File m126deprecated_directory() {
        return this.cache.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    public final Response get$okhttp(Request request) {
        request.getClass();
        try {
            DiskLruCache$Snapshot diskLruCache$Snapshot = this.cache.get(Companion.key(request.url()));
            if (diskLruCache$Snapshot == null) {
                return null;
            }
            try {
                Cache$Entry cache$Entry = new Cache$Entry(diskLruCache$Snapshot.getSource(0));
                Response response = cache$Entry.response(diskLruCache$Snapshot);
                if (cache$Entry.matches(request, response)) {
                    return response;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    Util.closeQuietly(responseBodyBody);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(diskLruCache$Snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final CacheRequest put$okhttp(Response response) {
        DiskLruCache$Editor diskLruCache$EditorEdit$default;
        response.getClass();
        String strMethod = response.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!nc2.a(strMethod, "GET")) {
            return null;
        }
        Cache$Companion cache$Companion = Companion;
        if (cache$Companion.hasVaryAll(response)) {
            return null;
        }
        Cache$Entry cache$Entry = new Cache$Entry(response);
        try {
            diskLruCache$EditorEdit$default = DiskLruCache.edit$default(this.cache, cache$Companion.key(response.request().url()), 0L, 2, null);
            if (diskLruCache$EditorEdit$default == null) {
                return null;
            }
            try {
                cache$Entry.writeTo(diskLruCache$EditorEdit$default);
                return new Cache$RealCacheRequest(this, diskLruCache$EditorEdit$default);
            } catch (IOException unused2) {
                abortQuietly(diskLruCache$EditorEdit$default);
                return null;
            }
        } catch (IOException unused3) {
            diskLruCache$EditorEdit$default = null;
        }
    }

    public final void remove$okhttp(Request request) throws IOException {
        request.getClass();
        this.cache.remove(Companion.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final void setWriteAbortCount$okhttp(int i) {
        this.writeAbortCount = i;
    }

    public final void setWriteSuccessCount$okhttp(int i) {
        this.writeSuccessCount = i;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(CacheStrategy cacheStrategy) {
        try {
            cacheStrategy.getClass();
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void update$okhttp(Response response, Response response2) {
        DiskLruCache$Editor diskLruCache$EditorEdit;
        response.getClass();
        response2.getClass();
        Cache$Entry cache$Entry = new Cache$Entry(response2);
        ResponseBody responseBodyBody = response.body();
        responseBodyBody.getClass();
        try {
            diskLruCache$EditorEdit = ((Cache$CacheResponseBody) responseBodyBody).getSnapshot().edit();
            if (diskLruCache$EditorEdit == null) {
                return;
            }
            try {
                cache$Entry.writeTo(diskLruCache$EditorEdit);
                diskLruCache$EditorEdit.commit();
            } catch (IOException unused) {
                abortQuietly(diskLruCache$EditorEdit);
            }
        } catch (IOException unused2) {
            diskLruCache$EditorEdit = null;
        }
    }

    public final Iterator<String> urls() throws IOException {
        return new Cache$urls$1(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(File file, long j) {
        this(file, j, FileSystem.SYSTEM);
        file.getClass();
    }
}
