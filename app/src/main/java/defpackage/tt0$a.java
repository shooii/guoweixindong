package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tt0$a implements tt0$c {
    public final ByteBuffer a;

    public tt0$a(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    @Override // defpackage.tt0$c
    public int a() {
        return c() | (c() << 8);
    }

    @Override // defpackage.tt0$c
    public int b(byte[] bArr, int i) {
        int iMin = Math.min(i, this.a.remaining());
        if (iMin == 0) {
            return -1;
        }
        this.a.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // defpackage.tt0$c
    public short c() throws tt0$c$a {
        if (this.a.remaining() >= 1) {
            return (short) (this.a.get() & Command.INFO_MAX_PACKET_SIZE);
        }
        throw new tt0$c$a();
    }

    @Override // defpackage.tt0$c
    public long skip(long j) {
        int iMin = (int) Math.min(this.a.remaining(), j);
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }
}
