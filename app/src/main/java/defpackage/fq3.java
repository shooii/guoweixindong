package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fq3 {
    public static ByteBuffer a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && i3 < i4) {
            c(byteBufferOrder, (int) ((((long) b(byteBuffer, i)) * ((long) i3)) / ((long) i4)), i);
            if (byteBuffer.position() == iPosition + i2) {
                i3++;
                iPosition = byteBuffer.position();
            }
        }
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    public static int b(ByteBuffer byteBuffer, int i) {
        if (i == 2) {
            return ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16);
        }
        if (i == 3) {
            return (byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24;
        }
        if (i == 4) {
            float fM = f85.m(byteBuffer.getFloat(), -1.0f, 1.0f);
            return fM < BitmapDescriptorFactory.HUE_RED ? (int) ((-fM) * (-2.1474836E9f)) : (int) (fM * 2.1474836E9f);
        }
        if (i == 21) {
            return ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16);
        }
        if (i == 22) {
            return ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24) | (byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16);
        }
        if (i == 268435456) {
            return ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24);
        }
        if (i == 1342177280) {
            return ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 8) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16);
        }
        if (i == 1610612736) {
            return (byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 24) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 16) | ((byteBuffer.get() & Command.INFO_MAX_PACKET_SIZE) << 8);
        }
        mq5.a();
        return 0;
    }

    public static void c(ByteBuffer byteBuffer, int i, int i2) {
        if (i2 == 2) {
            byteBuffer.put((byte) (i >> 16));
            byteBuffer.put((byte) (i >> 24));
            return;
        }
        if (i2 == 3) {
            byteBuffer.put((byte) (i >> 24));
            return;
        }
        if (i2 == 4) {
            if (i < 0) {
                byteBuffer.putFloat((-i) / (-2.1474836E9f));
                return;
            } else {
                byteBuffer.putFloat(i / 2.1474836E9f);
                return;
            }
        }
        if (i2 == 21) {
            byteBuffer.put((byte) (i >> 8));
            byteBuffer.put((byte) (i >> 16));
            byteBuffer.put((byte) (i >> 24));
            return;
        }
        if (i2 == 22) {
            byteBuffer.put((byte) i);
            byteBuffer.put((byte) (i >> 8));
            byteBuffer.put((byte) (i >> 16));
            byteBuffer.put((byte) (i >> 24));
            return;
        }
        if (i2 == 268435456) {
            byteBuffer.put((byte) (i >> 24));
            byteBuffer.put((byte) (i >> 16));
            return;
        }
        if (i2 == 1342177280) {
            byteBuffer.put((byte) (i >> 24));
            byteBuffer.put((byte) (i >> 16));
            byteBuffer.put((byte) (i >> 8));
        } else {
            if (i2 != 1610612736) {
                mq5.a();
                return;
            }
            byteBuffer.put((byte) (i >> 24));
            byteBuffer.put((byte) (i >> 16));
            byteBuffer.put((byte) (i >> 8));
            byteBuffer.put((byte) i);
        }
    }
}
