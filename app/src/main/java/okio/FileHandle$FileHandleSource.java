package okio;

import defpackage.y55;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FileHandle$FileHandleSource implements Source {
    private boolean closed;
    private final FileHandle fileHandle;
    private long position;

    public FileHandle$FileHandleSource(FileHandle fileHandle, long j) {
        fileHandle.getClass();
        this.fileHandle = fileHandle;
        this.position = j;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        ReentrantLock lock = this.fileHandle.getLock();
        lock.lock();
        try {
            FileHandle fileHandle = this.fileHandle;
            FileHandle.access$setOpenStreamCount$p(fileHandle, FileHandle.access$getOpenStreamCount$p(fileHandle) - 1);
            if (FileHandle.access$getOpenStreamCount$p(this.fileHandle) == 0 && FileHandle.access$getClosed$p(this.fileHandle)) {
                y55 y55Var = y55.a;
                lock.unlock();
                this.fileHandle.protectedClose();
                return;
            }
            lock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final FileHandle getFileHandle() {
        return this.fileHandle;
    }

    public final long getPosition() {
        return this.position;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (this.closed) {
            uk5.a("closed");
            return 0L;
        }
        long jAccess$readNoCloseCheck = FileHandle.access$readNoCloseCheck(this.fileHandle, this.position, buffer, j);
        if (jAccess$readNoCloseCheck != -1) {
            this.position += jAccess$readNoCloseCheck;
        }
        return jAccess$readNoCloseCheck;
    }

    public final void setClosed(boolean z) {
        this.closed = z;
    }

    public final void setPosition(long j) {
        this.position = j;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }
}
