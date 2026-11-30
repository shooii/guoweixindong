package okhttp3.internal.cache;

import defpackage.ki2;
import defpackage.l21;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$Entry {
    private final List<File> cleanFiles;
    private DiskLruCache$Editor currentEditor;
    private final List<File> dirtyFiles;
    private final String key;
    private final long[] lengths;
    private int lockingSourceCount;
    private boolean readable;
    private long sequenceNumber;
    final /* synthetic */ DiskLruCache this$0;
    private boolean zombie;

    public DiskLruCache$Entry(DiskLruCache diskLruCache, String str) {
        str.getClass();
        this.this$0 = diskLruCache;
        this.key = str;
        this.lengths = new long[diskLruCache.getValueCount$okhttp()];
        this.cleanFiles = new ArrayList();
        this.dirtyFiles = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        int valueCount$okhttp = diskLruCache.getValueCount$okhttp();
        for (int i = 0; i < valueCount$okhttp; i++) {
            sb.append(i);
            this.cleanFiles.add(new File(this.this$0.getDirectory(), sb.toString()));
            sb.append(DiskFileUpload.postfix);
            this.dirtyFiles.add(new File(this.this$0.getDirectory(), sb.toString()));
            sb.setLength(length);
        }
    }

    private final Void invalidLengths(List<String> list) throws IOException {
        throw new IOException("unexpected journal line: " + list);
    }

    private final Source newSource(int i) throws FileNotFoundException {
        Source source = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(i));
        if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0)) {
            return source;
        }
        this.lockingSourceCount++;
        return new DiskLruCache$Entry$newSource$1(source, this.this$0, this);
    }

    public final List<File> getCleanFiles$okhttp() {
        return this.cleanFiles;
    }

    public final DiskLruCache$Editor getCurrentEditor$okhttp() {
        return this.currentEditor;
    }

    public final List<File> getDirtyFiles$okhttp() {
        return this.dirtyFiles;
    }

    public final String getKey$okhttp() {
        return this.key;
    }

    public final long[] getLengths$okhttp() {
        return this.lengths;
    }

    public final int getLockingSourceCount$okhttp() {
        return this.lockingSourceCount;
    }

    public final boolean getReadable$okhttp() {
        return this.readable;
    }

    public final long getSequenceNumber$okhttp() {
        return this.sequenceNumber;
    }

    public final boolean getZombie$okhttp() {
        return this.zombie;
    }

    public final void setCurrentEditor$okhttp(DiskLruCache$Editor diskLruCache$Editor) {
        this.currentEditor = diskLruCache$Editor;
    }

    public final void setLengths$okhttp(List<String> list) throws IOException {
        list.getClass();
        if (list.size() != this.this$0.getValueCount$okhttp()) {
            invalidLengths(list);
            throw new ki2();
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.lengths[i] = Long.parseLong(list.get(i));
            }
        } catch (NumberFormatException unused) {
            invalidLengths(list);
            throw new ki2();
        }
    }

    public final void setLockingSourceCount$okhttp(int i) {
        this.lockingSourceCount = i;
    }

    public final void setReadable$okhttp(boolean z) {
        this.readable = z;
    }

    public final void setSequenceNumber$okhttp(long j) {
        this.sequenceNumber = j;
    }

    public final void setZombie$okhttp(boolean z) {
        this.zombie = z;
    }

    public final DiskLruCache$Snapshot snapshot$okhttp() {
        DiskLruCache diskLruCache = this.this$0;
        if (Util.assertionsEnabled && !Thread.holdsLock(diskLruCache)) {
            l21.a(Thread.currentThread().getName(), " MUST hold lock on ", diskLruCache);
            return null;
        }
        if (!this.readable) {
            return null;
        }
        if (!DiskLruCache.access$getCivilizedFileSystem$p(this.this$0) && (this.currentEditor != null || this.zombie)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.lengths.clone();
        int i = 0;
        try {
            int valueCount$okhttp = this.this$0.getValueCount$okhttp();
            for (int i2 = 0; i2 < valueCount$okhttp; i2++) {
                arrayList.add(newSource(i2));
            }
            return new DiskLruCache$Snapshot(this.this$0, this.key, this.sequenceNumber, arrayList, jArr);
        } catch (FileNotFoundException unused) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Util.closeQuietly((Source) obj);
            }
            try {
                this.this$0.removeEntry$okhttp(this);
            } catch (IOException unused2) {
            }
            return null;
        }
    }

    public final void writeLengths$okhttp(BufferedSink bufferedSink) throws IOException {
        bufferedSink.getClass();
        for (long j : this.lengths) {
            bufferedSink.writeByte(32).writeDecimalLong(j);
        }
    }
}
