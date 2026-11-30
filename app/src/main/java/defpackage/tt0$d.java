package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tt0$d implements tt0$c {
    public final InputStream a;

    public tt0$d(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // defpackage.tt0$c
    public int a() {
        return c() | (c() << 8);
    }

    @Override // defpackage.tt0$c
    public int b(byte[] bArr, int i) throws tt0$c$a {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = this.a.read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new tt0$c$a();
        }
        return i2;
    }

    @Override // defpackage.tt0$c
    public short c() throws IOException {
        int i = this.a.read();
        if (i != -1) {
            return (short) i;
        }
        throw new tt0$c$a();
    }

    @Override // defpackage.tt0$c
    public long skip(long j) throws IOException {
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = this.a.skip(j2);
            if (jSkip <= 0) {
                if (this.a.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }
}
