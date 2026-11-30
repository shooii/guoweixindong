package okhttp3.internal.cache;

import defpackage.nc2;
import defpackage.y55;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$Editor {
    private boolean done;
    private final DiskLruCache$Entry entry;
    final /* synthetic */ DiskLruCache this$0;
    private final boolean[] written;

    public DiskLruCache$Editor(DiskLruCache diskLruCache, DiskLruCache$Entry diskLruCache$Entry) {
        diskLruCache$Entry.getClass();
        this.this$0 = diskLruCache;
        this.entry = diskLruCache$Entry;
        this.written = diskLruCache$Entry.getReadable$okhttp() ? null : new boolean[diskLruCache.getValueCount$okhttp()];
    }

    public final void abort() throws IOException {
        DiskLruCache diskLruCache = this.this$0;
        synchronized (diskLruCache) {
            try {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                if (nc2.a(this.entry.getCurrentEditor$okhttp(), this)) {
                    diskLruCache.completeEdit$okhttp(this, false);
                }
                this.done = true;
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void commit() throws IOException {
        DiskLruCache diskLruCache = this.this$0;
        synchronized (diskLruCache) {
            try {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                if (nc2.a(this.entry.getCurrentEditor$okhttp(), this)) {
                    diskLruCache.completeEdit$okhttp(this, true);
                }
                this.done = true;
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void detach$okhttp() {
        if (nc2.a(this.entry.getCurrentEditor$okhttp(), this)) {
            if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0)) {
                this.this$0.completeEdit$okhttp(this, false);
            } else {
                this.entry.setZombie$okhttp(true);
            }
        }
    }

    public final DiskLruCache$Entry getEntry$okhttp() {
        return this.entry;
    }

    public final boolean[] getWritten$okhttp() {
        return this.written;
    }

    public final Sink newSink(int i) {
        DiskLruCache diskLruCache = this.this$0;
        synchronized (diskLruCache) {
            if (this.done) {
                throw new IllegalStateException("Check failed.");
            }
            if (!nc2.a(this.entry.getCurrentEditor$okhttp(), this)) {
                return Okio.blackhole();
            }
            if (!this.entry.getReadable$okhttp()) {
                boolean[] zArr = this.written;
                zArr.getClass();
                zArr[i] = true;
            }
            try {
                return new FaultHidingSink(diskLruCache.getFileSystem$okhttp().sink(this.entry.getDirtyFiles$okhttp().get(i)), new DiskLruCache$Editor$newSink$1$1(diskLruCache, this));
            } catch (FileNotFoundException unused) {
                return Okio.blackhole();
            }
        }
    }

    public final Source newSource(int i) {
        DiskLruCache diskLruCache = this.this$0;
        synchronized (diskLruCache) {
            if (this.done) {
                throw new IllegalStateException("Check failed.");
            }
            Source source = null;
            if (!this.entry.getReadable$okhttp() || !nc2.a(this.entry.getCurrentEditor$okhttp(), this) || this.entry.getZombie$okhttp()) {
                return null;
            }
            try {
                source = diskLruCache.getFileSystem$okhttp().source(this.entry.getCleanFiles$okhttp().get(i));
            } catch (FileNotFoundException unused) {
            }
            return source;
        }
    }
}
