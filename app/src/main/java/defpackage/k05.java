package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k05 extends ln {
    @Override // defpackage.ln
    public ng$a b(ng$a ng_a) throws ng$c {
        int i = ng_a.c;
        if (i == 3 || i == 2 || i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4) {
            return i != 2 ? new ng$a(ng_a.a, ng_a.b, 2) : ng$a.e;
        }
        throw new ng$c(ng_a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.b.c;
        if (i2 == 3) {
            i *= 2;
        } else if (i2 == 4) {
            i /= 2;
        } else {
            if (i2 != 21) {
                if (i2 == 22) {
                    i /= 2;
                } else if (i2 != 268435456) {
                    if (i2 != 1342177280) {
                        if (i2 != 1610612736) {
                            mq5.a();
                            return;
                        }
                        i /= 2;
                    }
                }
            }
            i /= 3;
            i *= 2;
        }
        ByteBuffer byteBufferN = n(i);
        int i3 = this.b.c;
        if (i3 == 3) {
            while (iPosition < iLimit) {
                byteBufferN.put((byte) 0);
                byteBufferN.put((byte) ((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) - 128));
                iPosition++;
            }
        } else if (i3 == 4) {
            while (iPosition < iLimit) {
                short sM = (short) (f85.m(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferN.put((byte) (sM & 255));
                byteBufferN.put((byte) ((sM >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
                iPosition += 4;
            }
        } else if (i3 == 21) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i3 == 22) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 2));
                byteBufferN.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i3 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i3 != 1610612736) {
                mq5.a();
                return;
            }
            while (iPosition < iLimit) {
                byteBufferN.put(byteBuffer.get(iPosition + 1));
                byteBufferN.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferN.flip();
    }
}
