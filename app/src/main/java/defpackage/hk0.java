package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hk0 extends FilterInputStream {
    public final long a;
    public int b;

    public hk0(InputStream inputStream, long j) {
        super(inputStream);
        this.a = j;
    }

    public static InputStream b(InputStream inputStream, long j) {
        return new hk0(inputStream, j);
    }

    public final int a(int i) throws IOException {
        if (i >= 0) {
            this.b += i;
            return i;
        }
        if (this.a - ((long) this.b) <= 0) {
            return i;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.a + ", but read: " + this.b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.a - ((long) this.b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i;
        i = super.read();
        a(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        return a(super.read(bArr, i, i2));
    }
}
