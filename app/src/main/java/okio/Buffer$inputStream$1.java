package okio;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Buffer$inputStream$1 extends InputStream {
    final /* synthetic */ Buffer this$0;

    public Buffer$inputStream$1(Buffer buffer) {
        this.this$0 = buffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.this$0.size(), 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.this$0.size() > 0) {
            return this.this$0.readByte() & 255;
        }
        return -1;
    }

    public String toString() {
        return this.this$0 + ".inputStream()";
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return this.this$0.read(bArr, i, i2);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
