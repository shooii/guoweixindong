package okio;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealBufferedSink$outputStream$1 extends OutputStream {
    final /* synthetic */ RealBufferedSink this$0;

    public RealBufferedSink$outputStream$1(RealBufferedSink realBufferedSink) {
        this.this$0 = realBufferedSink;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.this$0.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        RealBufferedSink realBufferedSink = this.this$0;
        if (realBufferedSink.closed) {
            return;
        }
        realBufferedSink.flush();
    }

    public String toString() {
        return this.this$0 + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        RealBufferedSink realBufferedSink = this.this$0;
        if (realBufferedSink.closed) {
            sk5.a("closed");
        } else {
            realBufferedSink.bufferField.write(bArr, i, i2);
            this.this$0.emitCompleteSegments();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        RealBufferedSink realBufferedSink = this.this$0;
        if (!realBufferedSink.closed) {
            realBufferedSink.bufferField.writeByte((int) ((byte) i));
            this.this$0.emitCompleteSegments();
        } else {
            sk5.a("closed");
        }
    }
}
