package okio;

import defpackage.lt3;
import defpackage.s75;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Buffer$UnsafeCursor implements Closeable {
    public Buffer buffer;
    public byte[] data;
    public boolean readWrite;
    private Segment segment;
    public long offset = -1;
    public int start = -1;
    public int end = -1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.buffer == null) {
            uk5.a("not attached to a buffer");
            return;
        }
        this.buffer = null;
        setSegment$okio(null);
        this.offset = -1L;
        this.data = null;
        this.start = -1;
        this.end = -1;
    }

    public final long expandBuffer(int i) {
        if (i <= 0) {
            s75.a("minByteCount <= 0: ", i);
            return 0L;
        }
        if (i > 8192) {
            s75.a("minByteCount > Segment.SIZE: ", i);
            return 0L;
        }
        Buffer buffer = this.buffer;
        if (buffer == null) {
            uk5.a("not attached to a buffer");
            return 0L;
        }
        if (!this.readWrite) {
            uk5.a("expandBuffer() only permitted for read/write buffers");
            return 0L;
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
        int i2 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = 8192;
        long j = i2;
        buffer.setSize$okio(size + j);
        setSegment$okio(segmentWritableSegment$okio);
        this.offset = size;
        this.data = segmentWritableSegment$okio.data;
        this.start = 8192 - i2;
        this.end = 8192;
        return j;
    }

    public final Segment getSegment$okio() {
        return this.segment;
    }

    public final int next() {
        long j = this.offset;
        Buffer buffer = this.buffer;
        buffer.getClass();
        if (j != buffer.size()) {
            long j2 = this.offset;
            return j2 == -1 ? seek(0L) : seek(j2 + ((long) (this.end - this.start)));
        }
        uk5.a("no more bytes");
        return 0;
    }

    public final long resizeBuffer(long j) {
        Buffer buffer = this.buffer;
        if (buffer == null) {
            uk5.a("not attached to a buffer");
            return 0L;
        }
        if (!this.readWrite) {
            uk5.a("resizeBuffer() only permitted for read/write buffers");
            return 0L;
        }
        long size = buffer.size();
        if (j <= size) {
            if (j < 0) {
                lt3.a("newSize < 0: ", j);
                return 0L;
            }
            long j2 = size - j;
            while (j2 > 0) {
                Segment segment = buffer.head;
                segment.getClass();
                Segment segment2 = segment.prev;
                segment2.getClass();
                int i = segment2.limit;
                long j3 = i - segment2.pos;
                if (j3 > j2) {
                    segment2.limit = i - ((int) j2);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j2 -= j3;
            }
            setSegment$okio(null);
            this.offset = j;
            this.data = null;
            this.start = -1;
            this.end = -1;
        } else if (j > size) {
            long j4 = j - size;
            boolean z = true;
            while (j4 > 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                int iMin = (int) Math.min(j4, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j4 -= (long) iMin;
                if (z) {
                    setSegment$okio(segmentWritableSegment$okio);
                    this.offset = size;
                    this.data = segmentWritableSegment$okio.data;
                    int i2 = segmentWritableSegment$okio.limit;
                    this.start = i2 - iMin;
                    this.end = i2;
                    z = false;
                }
            }
        }
        buffer.setSize$okio(j);
        return size;
    }

    public final int seek(long j) {
        Segment segmentPush;
        Buffer buffer = this.buffer;
        if (buffer == null) {
            uk5.a("not attached to a buffer");
            return 0;
        }
        if (j < -1 || j > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + buffer.size());
        }
        if (j == -1 || j == buffer.size()) {
            setSegment$okio(null);
            this.offset = j;
            this.data = null;
            this.start = -1;
            this.end = -1;
            return -1;
        }
        long size = buffer.size();
        Segment segment$okio = buffer.head;
        long j2 = 0;
        if (getSegment$okio() != null) {
            long j3 = this.offset;
            int i = this.start;
            Segment segment$okio2 = getSegment$okio();
            segment$okio2.getClass();
            long j4 = j3 - ((long) (i - segment$okio2.pos));
            if (j4 > j) {
                segmentPush = segment$okio;
                segment$okio = getSegment$okio();
                size = j4;
            } else {
                segmentPush = getSegment$okio();
                j2 = j4;
            }
        } else {
            segmentPush = segment$okio;
        }
        if (size - j > j - j2) {
            while (true) {
                segmentPush.getClass();
                int i2 = segmentPush.limit;
                int i3 = segmentPush.pos;
                if (j < ((long) (i2 - i3)) + j2) {
                    break;
                }
                j2 += (long) (i2 - i3);
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j) {
                segment$okio.getClass();
                segment$okio = segment$okio.prev;
                segment$okio.getClass();
                size -= (long) (segment$okio.limit - segment$okio.pos);
            }
            j2 = size;
            segmentPush = segment$okio;
        }
        if (this.readWrite) {
            segmentPush.getClass();
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment = segmentPush.prev;
                segment.getClass();
                segment.pop();
            }
        }
        setSegment$okio(segmentPush);
        this.offset = j;
        segmentPush.getClass();
        this.data = segmentPush.data;
        int i4 = segmentPush.pos + ((int) (j - j2));
        this.start = i4;
        int i5 = segmentPush.limit;
        this.end = i5;
        return i5 - i4;
    }

    public final void setSegment$okio(Segment segment) {
        this.segment = segment;
    }
}
