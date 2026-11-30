package okio;

import defpackage.lt3;
import defpackage.y55;
import defpackage.zu;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class FileHandle implements Closeable {
    private boolean closed;
    private final ReentrantLock lock = _JvmPlatformKt.newLock();
    private int openStreamCount;
    private final boolean readWrite;

    public FileHandle(boolean z) {
        this.readWrite = z;
    }

    public static final /* synthetic */ boolean access$getClosed$p(FileHandle fileHandle) {
        return fileHandle.closed;
    }

    public static final /* synthetic */ int access$getOpenStreamCount$p(FileHandle fileHandle) {
        return fileHandle.openStreamCount;
    }

    public static final /* synthetic */ long access$readNoCloseCheck(FileHandle fileHandle, long j, Buffer buffer, long j2) throws IOException {
        return fileHandle.readNoCloseCheck(j, buffer, j2);
    }

    public static final /* synthetic */ void access$setOpenStreamCount$p(FileHandle fileHandle, int i) {
        fileHandle.openStreamCount = i;
    }

    public static final /* synthetic */ void access$writeNoCloseCheck(FileHandle fileHandle, long j, Buffer buffer, long j2) {
        fileHandle.writeNoCloseCheck(j, buffer, j2);
    }

    private final long readNoCloseCheck(long j, Buffer buffer, long j2) throws IOException {
        if (j2 < 0) {
            lt3.a("byteCount < 0: ", j2);
            return 0L;
        }
        long j3 = j2 + j;
        long j4 = j;
        while (j4 < j3) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i = segmentWritableSegment$okio.limit;
            int iProtectedRead = protectedRead(j4, bArr, i, (int) Math.min(j3 - j4, 8192 - i));
            if (iProtectedRead == -1) {
                if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                    buffer.head = segmentWritableSegment$okio.pop();
                    SegmentPool.recycle(segmentWritableSegment$okio);
                }
                if (j != j4) {
                    break;
                }
                return -1L;
            }
            segmentWritableSegment$okio.limit += iProtectedRead;
            long j5 = iProtectedRead;
            j4 += j5;
            buffer.setSize$okio(buffer.size() + j5);
        }
        return j4 - j;
    }

    public static /* synthetic */ Sink sink$default(FileHandle fileHandle, long j, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: sink");
            return null;
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        return fileHandle.sink(j);
    }

    public static /* synthetic */ Source source$default(FileHandle fileHandle, long j, int i, Object obj) throws IOException {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: source");
            return null;
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        return fileHandle.source(j);
    }

    private final void writeNoCloseCheck(long j, Buffer buffer, long j2) throws IOException {
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, j2);
        long j3 = j + j2;
        long j4 = j;
        while (j4 < j3) {
            Segment segment = buffer.head;
            segment.getClass();
            int iMin = (int) Math.min(j3 - j4, segment.limit - segment.pos);
            FileHandle fileHandle = this;
            fileHandle.protectedWrite(j4, segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j5 = iMin;
            j4 += j5;
            buffer.setSize$okio(buffer.size() - j5);
            if (segment.pos == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
            this = fileHandle;
        }
    }

    public final Sink appendingSink() throws IOException {
        return sink(size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                reentrantLock.unlock();
                return;
            }
            this.closed = true;
            if (this.openStreamCount != 0) {
                reentrantLock.unlock();
                return;
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            protectedClose();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() throws IOException {
        if (!this.readWrite) {
            uk5.a("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            protectedFlush();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final ReentrantLock getLock() {
        return this.lock;
    }

    public final boolean getReadWrite() {
        return this.readWrite;
    }

    public final long position(Source source) throws IOException {
        long size;
        source.getClass();
        if (source instanceof RealBufferedSource) {
            RealBufferedSource realBufferedSource = (RealBufferedSource) source;
            size = realBufferedSource.bufferField.size();
            source = realBufferedSource.source;
        } else {
            size = 0;
        }
        if (!(source instanceof FileHandle$FileHandleSource) || ((FileHandle$FileHandleSource) source).getFileHandle() != this) {
            xm5.a("source was not created by this FileHandle");
            return 0L;
        }
        FileHandle$FileHandleSource fileHandle$FileHandleSource = (FileHandle$FileHandleSource) source;
        if (!fileHandle$FileHandleSource.getClosed()) {
            return fileHandle$FileHandleSource.getPosition() - size;
        }
        uk5.a("closed");
        return 0L;
    }

    public abstract void protectedClose() throws IOException;

    public abstract void protectedFlush() throws IOException;

    public abstract int protectedRead(long j, byte[] bArr, int i, int i2) throws IOException;

    public abstract void protectedResize(long j) throws IOException;

    public abstract long protectedSize() throws IOException;

    public abstract void protectedWrite(long j, byte[] bArr, int i, int i2) throws IOException;

    public final int read(long j, byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            return protectedRead(j, bArr, i, i2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void reposition(Source source, long j) throws IOException {
        source.getClass();
        if (!(source instanceof RealBufferedSource)) {
            if (!(source instanceof FileHandle$FileHandleSource) || ((FileHandle$FileHandleSource) source).getFileHandle() != this) {
                xm5.a("source was not created by this FileHandle");
                return;
            }
            FileHandle$FileHandleSource fileHandle$FileHandleSource = (FileHandle$FileHandleSource) source;
            if (fileHandle$FileHandleSource.getClosed()) {
                uk5.a("closed");
                return;
            } else {
                fileHandle$FileHandleSource.setPosition(j);
                return;
            }
        }
        RealBufferedSource realBufferedSource = (RealBufferedSource) source;
        Source source2 = realBufferedSource.source;
        if (!(source2 instanceof FileHandle$FileHandleSource) || ((FileHandle$FileHandleSource) source2).getFileHandle() != this) {
            xm5.a("source was not created by this FileHandle");
            return;
        }
        FileHandle$FileHandleSource fileHandle$FileHandleSource2 = (FileHandle$FileHandleSource) source2;
        if (fileHandle$FileHandleSource2.getClosed()) {
            uk5.a("closed");
            return;
        }
        long size = realBufferedSource.bufferField.size();
        long position = j - (fileHandle$FileHandleSource2.getPosition() - size);
        if (0 <= position && position < size) {
            realBufferedSource.skip(position);
        } else {
            realBufferedSource.bufferField.clear();
            fileHandle$FileHandleSource2.setPosition(j);
        }
    }

    public final void resize(long j) throws IOException {
        if (!this.readWrite) {
            uk5.a("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            protectedResize(j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Sink sink(long j) throws IOException {
        if (!this.readWrite) {
            uk5.a("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
            reentrantLock.unlock();
            return new FileHandle$FileHandleSink(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            return protectedSize();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Source source(long j) throws IOException {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            this.openStreamCount++;
            reentrantLock.unlock();
            return new FileHandle$FileHandleSource(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void write(long j, byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (!this.readWrite) {
            uk5.a("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            y55 y55Var = y55.a;
            reentrantLock.unlock();
            protectedWrite(j, bArr, i, i2);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long read(long j, Buffer buffer, long j2) throws IOException {
        buffer.getClass();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed) {
                y55 y55Var = y55.a;
                reentrantLock.unlock();
                return readNoCloseCheck(j, buffer, j2);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void write(long j, Buffer buffer, long j2) throws IOException {
        buffer.getClass();
        if (this.readWrite) {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (!this.closed) {
                    y55 y55Var = y55.a;
                    reentrantLock.unlock();
                    writeNoCloseCheck(j, buffer, j2);
                    return;
                }
                throw new IllegalStateException("closed");
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        uk5.a("file handle is read-only");
    }

    public final long position(Sink sink) throws IOException {
        long size;
        sink.getClass();
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            size = realBufferedSink.bufferField.size();
            sink = realBufferedSink.sink;
        } else {
            size = 0;
        }
        if ((sink instanceof FileHandle$FileHandleSink) && ((FileHandle$FileHandleSink) sink).getFileHandle() == this) {
            FileHandle$FileHandleSink fileHandle$FileHandleSink = (FileHandle$FileHandleSink) sink;
            if (!fileHandle$FileHandleSink.getClosed()) {
                return fileHandle$FileHandleSink.getPosition() + size;
            }
            uk5.a("closed");
            return 0L;
        }
        xm5.a("sink was not created by this FileHandle");
        return 0L;
    }

    public final void reposition(Sink sink, long j) throws IOException {
        sink.getClass();
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            Sink sink2 = realBufferedSink.sink;
            if ((sink2 instanceof FileHandle$FileHandleSink) && ((FileHandle$FileHandleSink) sink2).getFileHandle() == this) {
                FileHandle$FileHandleSink fileHandle$FileHandleSink = (FileHandle$FileHandleSink) sink2;
                if (!fileHandle$FileHandleSink.getClosed()) {
                    realBufferedSink.emit();
                    fileHandle$FileHandleSink.setPosition(j);
                    return;
                } else {
                    uk5.a("closed");
                    return;
                }
            }
            xm5.a("sink was not created by this FileHandle");
            return;
        }
        if ((sink instanceof FileHandle$FileHandleSink) && ((FileHandle$FileHandleSink) sink).getFileHandle() == this) {
            FileHandle$FileHandleSink fileHandle$FileHandleSink2 = (FileHandle$FileHandleSink) sink;
            if (!fileHandle$FileHandleSink2.getClosed()) {
                fileHandle$FileHandleSink2.setPosition(j);
                return;
            } else {
                uk5.a("closed");
                return;
            }
        }
        xm5.a("sink was not created by this FileHandle");
    }
}
