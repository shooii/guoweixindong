package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tt0$b {
    public final ByteBuffer a;

    public tt0$b(byte[] bArr, int i) {
        this.a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
    }

    public short a(int i) {
        if (c(i, 2)) {
            return this.a.getShort(i);
        }
        return (short) -1;
    }

    public int b(int i) {
        if (c(i, 4)) {
            return this.a.getInt(i);
        }
        return -1;
    }

    public final boolean c(int i, int i2) {
        return this.a.remaining() - i >= i2;
    }

    public int d() {
        return this.a.remaining();
    }

    public void e(ByteOrder byteOrder) {
        this.a.order(byteOrder);
    }
}
