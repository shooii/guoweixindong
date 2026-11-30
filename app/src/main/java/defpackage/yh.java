package defpackage;

import io.netty.handler.codec.dns.DnsRecord;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class yh {
    public static double a;
    public static double[] b = new double[512];
    public static double[] c = new double[512];

    public static void a(byte[] bArr) {
        b(bArr, 2.0f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[PHI: r3
  0x0024: PHI (r3v6 int) = (r3v2 int), (r3v3 int) binds: [B:13:0x0022, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    public static void b(byte[] bArr, float f) {
        if (f == 1.0f || bArr == null || bArr.length < 2) {
            return;
        }
        for (int i = 0; i < bArr.length; i += 2) {
            int i2 = i + 1;
            int i3 = (int) (((bArr[i] & 255) | (bArr[i2] << 8)) * f);
            int i4 = 32767;
            if (i3 > 32767) {
                i3 = i4;
            } else {
                i4 = -32768;
                if (i3 < -32768) {
                    i3 = i4;
                }
            }
            bArr[i] = (byte) (i3 & DnsRecord.CLASS_ANY);
            bArr[i2] = (byte) ((i3 >> 8) & DnsRecord.CLASS_ANY);
        }
    }

    public static double c(double d) {
        double d2 = 0.2d;
        if (d >= 0.25d && d > 0.75d) {
            d2 = 0.4d;
        }
        double d3 = (a * (1.0d - d2)) + (d * d2);
        a = d3;
        return d3;
    }

    public static short[] d(byte[] bArr) {
        short[] sArr = new short[bArr.length / 2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        return sArr;
    }

    public static float e(byte[] bArr) {
        short[] sArrD = d(bArr);
        return (float) f(sArrD, sArrD.length);
    }

    public static double f(short[] sArr, int i) {
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            d += (double) (s * s);
        }
        return c(g(Math.log10(Math.sqrt(d / ((double) i)) / 32767.0d) * 25.0d));
    }

    public static double g(double d) {
        double dMax = Math.max(0.0d, Math.min(1.0d, (d + 40.0d) / 40.0d));
        if (dMax < 0.25d) {
            return Math.sqrt(dMax / 0.25d) * 0.25d;
        }
        return dMax > 0.75d ? (Math.pow((dMax - 0.75d) / 0.25d, 2.0d) * 0.25d) + 0.75d : dMax;
    }
}
