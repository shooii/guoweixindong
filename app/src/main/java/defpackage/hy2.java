package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hy2 {
    public static hy2$b a(hy2$c hy2_c) {
        long jC;
        hy2_c.b(4);
        int unsignedShort = hy2_c.readUnsignedShort();
        if (unsignedShort > 100) {
            sk5.a("Cannot read metadata.");
            return null;
        }
        hy2_c.b(6);
        int i = 0;
        while (true) {
            if (i >= unsignedShort) {
                jC = -1;
                break;
            }
            int iA = hy2_c.a();
            hy2_c.b(4);
            jC = hy2_c.c();
            hy2_c.b(4);
            if (1835365473 == iA) {
                break;
            }
            i++;
        }
        if (jC != -1) {
            hy2_c.b((int) (jC - hy2_c.getPosition()));
            hy2_c.b(12);
            long jC2 = hy2_c.c();
            for (int i2 = 0; i2 < jC2; i2++) {
                int iA2 = hy2_c.a();
                long jC3 = hy2_c.c();
                long jC4 = hy2_c.c();
                if (1164798569 == iA2 || 1701669481 == iA2) {
                    return new hy2$b(jC3 + jC, jC4);
                }
            }
        }
        sk5.a("Cannot read metadata.");
        return null;
    }

    public static gy2 b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new hy2$a(byteBufferDuplicate)).a());
        return gy2.h(byteBufferDuplicate);
    }

    public static long c(int i) {
        return ((long) i) & 4294967295L;
    }

    public static int d(short s) {
        return s & 65535;
    }
}
