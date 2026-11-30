package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wu$a extends InputStream {
    public final ByteBuffer a;
    public int b = -1;

    public wu$a(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.a.remaining();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.b = this.a.position();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (!this.a.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i2, available());
        this.a.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        int i = this.b;
        if (i == -1) {
            throw new IOException("Cannot reset to unset mark position");
        }
        this.a.position(i);
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (!this.a.hasRemaining()) {
            return -1L;
        }
        long jMin = Math.min(j, available());
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
        return jMin;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.a.hasRemaining()) {
            return this.a.get() & Command.INFO_MAX_PACKET_SIZE;
        }
        return -1;
    }
}
