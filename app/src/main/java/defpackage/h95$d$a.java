package defpackage;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h95$d$a extends MediaDataSource {
    public final /* synthetic */ ByteBuffer a;
    public final /* synthetic */ h95$d b;

    public h95$d$a(h95$d h95_d, ByteBuffer byteBuffer) {
        this.b = h95_d;
        this.a = byteBuffer;
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.a.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.a.limit()) {
            return -1;
        }
        this.a.position((int) j);
        int iMin = Math.min(i2, this.a.remaining());
        this.a.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
