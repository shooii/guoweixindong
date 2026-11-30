package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yu$a extends OutputStream {
    public String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        fw3.n(bArr);
        fw3.r(i, i2 + i, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        fw3.n(bArr);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
    }
}
