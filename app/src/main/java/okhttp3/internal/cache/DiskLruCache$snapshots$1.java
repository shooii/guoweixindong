package okhttp3.internal.cache;

import defpackage.gv;
import defpackage.y55;
import defpackage.yh2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$snapshots$1 implements Iterator<DiskLruCache$Snapshot>, yh2 {
    private final Iterator<DiskLruCache$Entry> delegate;
    private DiskLruCache$Snapshot nextSnapshot;
    private DiskLruCache$Snapshot removeSnapshot;
    final /* synthetic */ DiskLruCache this$0;

    public DiskLruCache$snapshots$1(DiskLruCache diskLruCache) {
        this.this$0 = diskLruCache;
        Iterator<DiskLruCache$Entry> it = new ArrayList(diskLruCache.getLruEntries$okhttp().values()).iterator();
        it.getClass();
        this.delegate = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        DiskLruCache$Snapshot diskLruCache$SnapshotSnapshot$okhttp;
        if (this.nextSnapshot != null) {
            return true;
        }
        DiskLruCache diskLruCache = this.this$0;
        synchronized (diskLruCache) {
            if (diskLruCache.getClosed$okhttp()) {
                return false;
            }
            while (this.delegate.hasNext()) {
                DiskLruCache$Entry next = this.delegate.next();
                if (next != null && (diskLruCache$SnapshotSnapshot$okhttp = next.snapshot$okhttp()) != null) {
                    this.nextSnapshot = diskLruCache$SnapshotSnapshot$okhttp;
                    return true;
                }
            }
            y55 y55Var = y55.a;
            return false;
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public DiskLruCache$Snapshot next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        DiskLruCache$Snapshot diskLruCache$Snapshot = this.nextSnapshot;
        this.removeSnapshot = diskLruCache$Snapshot;
        this.nextSnapshot = null;
        diskLruCache$Snapshot.getClass();
        return diskLruCache$Snapshot;
    }

    @Override // java.util.Iterator
    public void remove() {
        DiskLruCache$Snapshot diskLruCache$Snapshot = this.removeSnapshot;
        if (diskLruCache$Snapshot == null) {
            uk5.a("remove() before next()");
            return;
        }
        try {
            this.this$0.remove(diskLruCache$Snapshot.key());
        } catch (IOException unused) {
        } finally {
            this.removeSnapshot = null;
        }
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ DiskLruCache$Snapshot next() {
        return next2();
    }
}
