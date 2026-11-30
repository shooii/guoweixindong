package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ma1 {
    public static final Charset e = StandardCharsets.US_ASCII;
    public static final String[] f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] h = {Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 83, 67, 73, 73, 0, 0, 0};
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public ma1(int i, int i2, long j, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static ma1 a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new ma1(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(e);
        return new ma1(1, bytes.length, bytes);
    }

    public static ma1 b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d : dArr) {
            byteBufferWrap.putDouble(d);
        }
        return new ma1(12, dArr.length, byteBufferWrap.array());
    }

    public static ma1 c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putInt(i);
        }
        return new ma1(9, iArr.length, byteBufferWrap.array());
    }

    public static ma1 d(gp2[] gp2VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[10] * gp2VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (gp2 gp2Var : gp2VarArr) {
            byteBufferWrap.putInt((int) gp2Var.b());
            byteBufferWrap.putInt((int) gp2Var.a());
        }
        return new ma1(10, gp2VarArr.length, byteBufferWrap.array());
    }

    public static ma1 e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(e);
        return new ma1(2, bytes.length, bytes);
    }

    public static ma1 f(long j, ByteOrder byteOrder) {
        return g(new long[]{j}, byteOrder);
    }

    public static ma1 g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new ma1(4, jArr.length, byteBufferWrap.array());
    }

    public static ma1 h(gp2[] gp2VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[5] * gp2VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (gp2 gp2Var : gp2VarArr) {
            byteBufferWrap.putInt((int) gp2Var.b());
            byteBufferWrap.putInt((int) gp2Var.a());
        }
        return new ma1(5, gp2VarArr.length, byteBufferWrap.array());
    }

    public static ma1 i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new ma1(3, iArr.length, byteBufferWrap.array());
    }

    public int j() {
        return g[this.a] * this.b;
    }

    public String toString() {
        return "(" + f[this.a] + ", data length:" + this.d.length + ")";
    }

    public ma1(int i, int i2, byte[] bArr) {
        this(i, i2, -1L, bArr);
    }
}
