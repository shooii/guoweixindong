package okio;

import defpackage.y55;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FileHandle$FileHandleSink implements Sink {
    private boolean closed;
    private final FileHandle fileHandle;
    private long position;

    public FileHandle$FileHandleSink(FileHandle fileHandle, long j) {
        fileHandle.getClass();
        this.fileHandle = fileHandle;
        this.position = j;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (this.closed) {
            uk5.a("closed");
        } else {
            this.fileHandle.protectedFlush();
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

    public final void setClosed(boolean z) {
        this.closed = z;
    }

    public final void setPosition(long j) {
        this.position = j;
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) {
        buffer.getClass();
        if (this.closed) {
            uk5.a("closed");
        } else {
            FileHandle.access$writeNoCloseCheck(this.fileHandle, this.position, buffer, j);
            this.position += j;
        }
    }
}
