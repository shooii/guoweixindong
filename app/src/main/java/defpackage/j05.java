package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j05 extends ln {
    public static final int i = Float.floatToIntBits(Float.NaN);

    public static void o(int i2, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i2) * 4.656612875245797E-10d));
        if (iFloatToIntBits == i) {
            iFloatToIntBits = Float.floatToIntBits(BitmapDescriptorFactory.HUE_RED);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // defpackage.ln
    public ng$a b(ng$a ng_a) throws ng$c {
        int i2 = ng_a.c;
        if (f85.D0(i2) || i2 == 2) {
            return i2 != 4 ? new ng$a(ng_a.a, ng_a.b, 4) : ng$a.e;
        }
        throw new ng$c(ng_a);
    }

    @Override // defpackage.ng
    public void g(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferN;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = this.b.c;
        if (i3 == 2) {
            byteBufferN = n(i2 * 2);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get(iPosition + 1) & Command.INFO_MAX_PACKET_SIZE) << 24), byteBufferN);
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            byteBufferN = n((i2 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition + 2) & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get(iPosition + 1) & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) << 24), byteBufferN);
                iPosition += 3;
            }
        } else if (i3 == 1610612736) {
            byteBufferN = n(i2);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition + 3) & Command.INFO_MAX_PACKET_SIZE) | ((byteBuffer.get(iPosition + 2) & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get(iPosition + 1) & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) << 24), byteBufferN);
                iPosition += 4;
            }
        } else if (i3 == 21) {
            byteBufferN = n((i2 / 3) * 4);
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get(iPosition + 1) & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get(iPosition + 2) & Command.INFO_MAX_PACKET_SIZE) << 24), byteBufferN);
                iPosition += 3;
            }
        } else {
            if (i3 != 22) {
                mq5.a();
                return;
            }
            byteBufferN = n(i2);
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition) & Command.INFO_MAX_PACKET_SIZE) | ((byteBuffer.get(iPosition + 1) & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get(iPosition + 2) & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get(iPosition + 3) & Command.INFO_MAX_PACKET_SIZE) << 24), byteBufferN);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferN.flip();
    }
}
