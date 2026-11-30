package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xk3 {
    public static final byte[] d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, Command.INFO_ANC_GAIN_NUM, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, Command.COMMAND_LE_AUDIO_BIS_SELECT, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, Command.INFO_AUTO_ANSWER, -103, 87, 83, 1, Command.INFO_FW_CHECKSUM, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public ByteBuffer a = ng.a;
    public int c = 0;
    public int b = 2;

    public void a(ip0 ip0Var, List list) {
        fw3.n(ip0Var.d);
        if (ip0Var.d.limit() - ip0Var.d.position() == 0) {
            return;
        }
        this.a = b(ip0Var.d, (this.b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        ip0Var.f();
        ip0Var.u(this.a.remaining());
        ip0Var.d.put(this.a);
        ip0Var.v();
    }

    public final ByteBuffer b(ByteBuffer byteBuffer, byte[] bArr) {
        int i;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = (i2 + BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) / BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        int length = i3 + 27 + i2;
        if (this.b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : d.length;
            length += e.length + length2;
            i = length2;
        } else {
            i = 0;
        }
        ByteBuffer byteBufferC = c(length);
        if (this.b == 2) {
            if (bArr != null) {
                e(byteBufferC, bArr);
            } else {
                byteBufferC.put(d);
            }
            byteBufferC.put(e);
        }
        int iJ = this.c + wn3.j(byteBuffer);
        this.c = iJ;
        f(byteBufferC, iJ, this.b, i3, false);
        for (int i4 = 0; i4 < i3; i4++) {
            if (i2 >= 255) {
                byteBufferC.put((byte) -1);
                i2 -= 255;
            } else {
                byteBufferC.put((byte) i2);
                i2 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferC.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferC.flip();
        if (this.b == 2) {
            byte[] bArrArray = byteBufferC.array();
            int iArrayOffset = byteBufferC.arrayOffset() + i;
            byte[] bArr2 = e;
            byteBufferC.putInt(i + bArr2.length + 22, f85.w(bArrArray, iArrayOffset + bArr2.length, byteBufferC.limit() - byteBufferC.position(), 0));
        } else {
            byteBufferC.putInt(22, f85.w(byteBufferC.array(), byteBufferC.arrayOffset(), byteBufferC.limit() - byteBufferC.position(), 0));
        }
        this.b++;
        return byteBufferC;
    }

    public final ByteBuffer c(int i) {
        if (this.a.capacity() < i) {
            this.a = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.a.clear();
        }
        return this.a;
    }

    public void d() {
        this.a = ng.a;
        this.c = 0;
        this.b = 2;
    }

    public final void e(ByteBuffer byteBuffer, byte[] bArr) {
        f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(k65.a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, f85.w(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    public final void f(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(k65.a(i2));
    }
}
