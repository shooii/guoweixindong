package defpackage;

import android.util.Log;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oa1$c {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public oa1$c(int i, int i2, long j, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static oa1$c a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new oa1$c(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(oa1.o0);
        return new oa1$c(1, bytes.length, bytes);
    }

    public static oa1$c b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d : dArr) {
            byteBufferWrap.putDouble(d);
        }
        return new oa1$c(12, dArr.length, byteBufferWrap.array());
    }

    public static oa1$c c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putInt(i);
        }
        return new oa1$c(9, iArr.length, byteBufferWrap.array());
    }

    public static oa1$c d(oa1$e[] oa1_eArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[10] * oa1_eArr.length]);
        byteBufferWrap.order(byteOrder);
        for (oa1$e oa1_e : oa1_eArr) {
            byteBufferWrap.putInt((int) oa1_e.a);
            byteBufferWrap.putInt((int) oa1_e.b);
        }
        return new oa1$c(10, oa1_eArr.length, byteBufferWrap.array());
    }

    public static oa1$c e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(oa1.o0);
        return new oa1$c(2, bytes.length, bytes);
    }

    public static oa1$c f(long j, ByteOrder byteOrder) {
        return g(new long[]{j}, byteOrder);
    }

    public static oa1$c g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new oa1$c(4, jArr.length, byteBufferWrap.array());
    }

    public static oa1$c h(oa1$e oa1_e, ByteOrder byteOrder) {
        return i(new oa1$e[]{oa1_e}, byteOrder);
    }

    public static oa1$c i(oa1$e[] oa1_eArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[5] * oa1_eArr.length]);
        byteBufferWrap.order(byteOrder);
        for (oa1$e oa1_e : oa1_eArr) {
            byteBufferWrap.putInt((int) oa1_e.a);
            byteBufferWrap.putInt((int) oa1_e.b);
        }
        return new oa1$c(5, oa1_eArr.length, byteBufferWrap.array());
    }

    public static oa1$c j(int i, ByteOrder byteOrder) {
        return k(new int[]{i}, byteOrder);
    }

    public static oa1$c k(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[oa1.W[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new oa1$c(3, iArr.length, byteBufferWrap.array());
    }

    public double l(ByteOrder byteOrder) throws Throwable {
        Object objO = o(byteOrder);
        if (objO == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objO instanceof String) {
            return Double.parseDouble((String) objO);
        }
        if (objO instanceof long[]) {
            long[] jArr = (long[]) objO;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objO instanceof int[]) {
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objO instanceof double[]) {
            double[] dArr = (double[]) objO;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objO instanceof oa1$e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        oa1$e[] oa1_eArr = (oa1$e[]) objO;
        if (oa1_eArr.length == 1) {
            return oa1_eArr[0].a();
        }
        throw new NumberFormatException("There are more than one component");
    }

    public int m(ByteOrder byteOrder) throws Throwable {
        Object objO = o(byteOrder);
        if (objO == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objO instanceof String) {
            return Integer.parseInt((String) objO);
        }
        if (objO instanceof long[]) {
            long[] jArr = (long[]) objO;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objO instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objO;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public String n(ByteOrder byteOrder) throws Throwable {
        Object objO = o(byteOrder);
        if (objO == null) {
            return null;
        }
        if (objO instanceof String) {
            return (String) objO;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objO instanceof long[]) {
            long[] jArr = (long[]) objO;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objO instanceof int[]) {
            int[] iArr = (int[]) objO;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objO instanceof double[]) {
            double[] dArr = (double[]) objO;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objO instanceof oa1$e[])) {
            return null;
        }
        oa1$e[] oa1_eArr = (oa1$e[]) objO;
        while (i < oa1_eArr.length) {
            sb.append(oa1_eArr[i].a);
            sb.append('/');
            sb.append(oa1_eArr[i].b);
            i++;
            if (i != oa1_eArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
    public Object o(ByteOrder byteOrder) throws Throwable {
        oa1$b oa1_b;
        InputStream inputStream;
        byte b;
        String str;
        byte b2;
        Object str2;
        InputStream inputStream2 = null;
        try {
            try {
                oa1_b = new oa1$b(this.d);
                try {
                    oa1_b.e(byteOrder);
                    int length = 0;
                    switch (this.a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.d;
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str2 = new String(bArr, oa1.o0);
                                try {
                                    oa1_b.close();
                                    return str2;
                                } catch (IOException e) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str2;
                                }
                            }
                            str = new String(new char[]{(char) (b + Command.COMMAND_ANC_GAIN)});
                            try {
                                oa1_b.close();
                                return str;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str;
                            }
                        case 2:
                        case 7:
                            if (this.b >= oa1.X.length) {
                                int i = 0;
                                while (true) {
                                    byte[] bArr2 = oa1.X;
                                    if (i >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (this.d[i] == bArr2[i]) {
                                        i++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.b && (b2 = this.d[length]) != 0) {
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            str = sb.toString();
                            oa1_b.close();
                            return str;
                        case 3:
                            int[] iArr = new int[this.b];
                            while (true) {
                                str2 = iArr;
                                if (length < this.b) {
                                    iArr[length] = oa1_b.readUnsignedShort();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 4:
                            long[] jArr = new long[this.b];
                            while (true) {
                                str2 = jArr;
                                if (length < this.b) {
                                    jArr[length] = oa1_b.b();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 5:
                            oa1$e[] oa1_eArr = new oa1$e[this.b];
                            while (true) {
                                str2 = oa1_eArr;
                                if (length < this.b) {
                                    oa1_eArr[length] = new oa1$e(oa1_b.b(), oa1_b.b());
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 8:
                            int[] iArr2 = new int[this.b];
                            while (true) {
                                str2 = iArr2;
                                if (length < this.b) {
                                    iArr2[length] = oa1_b.readShort();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 9:
                            int[] iArr3 = new int[this.b];
                            while (true) {
                                str2 = iArr3;
                                if (length < this.b) {
                                    iArr3[length] = oa1_b.readInt();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 10:
                            oa1$e[] oa1_eArr2 = new oa1$e[this.b];
                            while (true) {
                                str2 = oa1_eArr2;
                                if (length < this.b) {
                                    oa1_eArr2[length] = new oa1$e(oa1_b.readInt(), oa1_b.readInt());
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 11:
                            double[] dArr = new double[this.b];
                            while (true) {
                                str2 = dArr;
                                if (length < this.b) {
                                    dArr[length] = oa1_b.readFloat();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        case 12:
                            double[] dArr2 = new double[this.b];
                            while (true) {
                                str2 = dArr2;
                                if (length < this.b) {
                                    dArr2[length] = oa1_b.readDouble();
                                    length++;
                                }
                                oa1_b.close();
                                return str2;
                            }
                        default:
                            try {
                                oa1_b.close();
                                return null;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return null;
                            }
                    }
                } catch (IOException e4) {
                    e = e4;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (oa1_b != null) {
                        try {
                            oa1_b.close();
                        } catch (IOException e5) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e6) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                    }
                }
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            oa1_b = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public String toString() {
        return "(" + oa1.V[this.a] + ", data length:" + this.d.length + ")";
    }

    public oa1$c(int i, int i2, byte[] bArr) {
        this(i, i2, -1L, bArr);
    }
}
