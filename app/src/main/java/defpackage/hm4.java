package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.util.Log;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hm4 implements kx1 {
    public static final String u = "hm4";
    public int[] a;
    public final int[] b;
    public final kx1$a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int[] j;
    public int k;
    public tx1 l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Boolean s;
    public Bitmap$Config t;

    public hm4(kx1$a kx1_a) {
        this.b = new int[256];
        this.t = Bitmap$Config.ARGB_8888;
        this.c = kx1_a;
        this.l = new tx1();
    }

    @Override // defpackage.kx1
    public synchronized Bitmap a() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable(u, 3)) {
                    int i = this.l.c;
                }
                this.o = 1;
            }
            int i2 = this.o;
            if (i2 != 1 && i2 != 2) {
                this.o = 0;
                if (this.e == null) {
                    this.e = this.c.b(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                }
                qx1 qx1Var = (qx1) this.l.e.get(this.k);
                int i3 = this.k - 1;
                qx1 qx1Var2 = i3 >= 0 ? (qx1) this.l.e.get(i3) : null;
                int[] iArr = qx1Var.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    Log.isLoggable(u, 3);
                    this.o = 1;
                    return null;
                }
                if (qx1Var.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[qx1Var.h] = 0;
                    if (qx1Var.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return s(qx1Var, qx1Var2);
            }
            Log.isLoggable(u, 3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.kx1
    public void b() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // defpackage.kx1
    public int c() {
        return this.l.c;
    }

    @Override // defpackage.kx1
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.c.e(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.c.a(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.e(bArr2);
        }
    }

    @Override // defpackage.kx1
    public void d(Bitmap$Config bitmap$Config) {
        Bitmap$Config bitmap$Config2;
        Bitmap$Config bitmap$Config3 = Bitmap$Config.ARGB_8888;
        if (bitmap$Config == bitmap$Config3 || bitmap$Config == (bitmap$Config2 = Bitmap$Config.RGB_565)) {
            this.t = bitmap$Config;
        } else {
            a55.a("Unsupported format: ", bitmap$Config, ", must be one of ", bitmap$Config3, " or ", bitmap$Config2);
        }
    }

    @Override // defpackage.kx1
    public ByteBuffer e() {
        return this.d;
    }

    @Override // defpackage.kx1
    public int f() {
        int i;
        if (this.l.c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return n(i);
    }

    @Override // defpackage.kx1
    public void g() {
        this.k = -1;
    }

    @Override // defpackage.kx1
    public int h() {
        return this.k;
    }

    @Override // defpackage.kx1
    public int i() {
        return this.d.limit() + this.i.length + (this.j.length * 4);
    }

    public final int j(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & Command.INFO_MAX_PACKET_SIZE];
            if (i10 != 0) {
                i4 += (i10 >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i5 += (i10 >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i6 += (i10 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i7 += i10 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & Command.INFO_MAX_PACKET_SIZE];
            if (i13 != 0) {
                i4 += (i13 >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i5 += (i13 >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i6 += (i13 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i7 += i13 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    public final void k(qx1 qx1Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.j;
        int i5 = qx1Var.d;
        int i6 = this.p;
        int i7 = i5 / i6;
        int i8 = qx1Var.b / i6;
        int i9 = qx1Var.c / i6;
        int i10 = qx1Var.a / i6;
        boolean z = this.k == 0;
        int i11 = this.r;
        int i12 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        Boolean bool = this.s;
        int i13 = 8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        while (i15 < i7) {
            int[] iArr3 = iArr;
            if (qx1Var.e) {
                if (i14 >= i7) {
                    int i17 = i16 + 1;
                    i = i7;
                    if (i17 == 2) {
                        i16 = i17;
                        i14 = 4;
                    } else if (i17 == 3) {
                        i16 = i17;
                        i13 = 4;
                        i14 = 2;
                    } else if (i17 != 4) {
                        i16 = i17;
                    } else {
                        i16 = i17;
                        i14 = 1;
                        i13 = 2;
                    }
                } else {
                    i = i7;
                }
                i2 = i14 + i13;
            } else {
                i = i7;
                i2 = i14;
                i14 = i15;
            }
            int i18 = i14 + i8;
            boolean z2 = i6 == 1;
            if (i18 < i12) {
                int i19 = i18 * i11;
                int i20 = i19 + i10;
                int i21 = i20 + i9;
                int i22 = i19 + i11;
                if (i22 < i21) {
                    i21 = i22;
                }
                i3 = i2;
                int i23 = i15 * i6 * qx1Var.c;
                if (z2) {
                    int i24 = i20;
                    while (i24 < i21) {
                        int i25 = i24;
                        int i26 = iArr2[bArr[i23] & Command.INFO_MAX_PACKET_SIZE];
                        if (i26 != 0) {
                            iArr3[i25] = i26;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i6;
                        i24 = i25 + 1;
                    }
                } else {
                    int i27 = ((i21 - i20) * i6) + i23;
                    i4 = i6;
                    int i28 = i20;
                    while (i28 < i21) {
                        int i29 = i21;
                        int iJ = j(i23, i27, qx1Var.c);
                        if (iJ != 0) {
                            iArr3[i28] = iJ;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i4;
                        i28++;
                        i21 = i29;
                    }
                }
                i15++;
                i6 = i4;
                iArr = iArr3;
                i7 = i;
                i14 = i3;
            } else {
                i3 = i2;
            }
            i4 = i6;
            i15++;
            i6 = i4;
            iArr = iArr3;
            i7 = i;
            i14 = i3;
        }
        if (this.s == null) {
            this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public final void l(qx1 qx1Var) {
        qx1 qx1Var2 = qx1Var;
        int[] iArr = this.j;
        int i = qx1Var2.d;
        int i2 = qx1Var2.b;
        int i3 = qx1Var2.c;
        int i4 = qx1Var2.a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = qx1Var2.c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int[] iArr3 = iArr;
                int i13 = b2 & Command.INFO_MAX_PACKET_SIZE;
                if (i13 != b) {
                    int i14 = iArr2[i13];
                    if (i14 != 0) {
                        iArr3[i12] = i14;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                iArr = iArr3;
            }
            i6++;
            qx1Var2 = qx1Var;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void m(qx1 qx1Var) {
        int i;
        int i2;
        short s;
        hm4 hm4Var = this;
        if (qx1Var != null) {
            hm4Var.d.position(qx1Var.j);
        }
        if (qx1Var == null) {
            tx1 tx1Var = hm4Var.l;
            i = tx1Var.f;
            i2 = tx1Var.g;
        } else {
            i = qx1Var.c;
            i2 = qx1Var.d;
        }
        int i3 = i * i2;
        byte[] bArrB = hm4Var.i;
        if (bArrB == null || bArrB.length < i3) {
            bArrB = hm4Var.c.b(i3);
            hm4Var.i = bArrB;
        }
        short[] sArr = hm4Var.f;
        if (sArr == null) {
            sArr = new short[4096];
            hm4Var.f = sArr;
        }
        byte[] bArr = hm4Var.g;
        if (bArr == null) {
            bArr = new byte[4096];
            hm4Var.g = bArr;
        }
        byte[] bArr2 = hm4Var.h;
        if (bArr2 == null) {
            bArr2 = new byte[4097];
            hm4Var.h = bArr2;
        }
        int iQ = hm4Var.q();
        int i4 = 1 << iQ;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iQ + 1;
        int i8 = (1 << i7) - 1;
        byte b = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            sArr[i9] = 0;
            bArr[i9] = (byte) i9;
        }
        byte[] bArr3 = hm4Var.e;
        int i10 = i7;
        int i11 = i6;
        int i12 = i8;
        int i13 = 0;
        int iP = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        while (i13 < i3) {
            if (iP == 0) {
                iP = hm4Var.p();
                if (iP <= 0) {
                    hm4Var.o = 3;
                    break;
                }
                i14 = b;
            }
            i16 += (bArr3[i14] & Command.INFO_MAX_PACKET_SIZE) << i15;
            i14++;
            iP--;
            int i21 = i15 + 8;
            i11 = i11;
            int i22 = i10;
            int i23 = i20;
            short[] sArr2 = sArr;
            int i24 = i18;
            while (true) {
                bArr = bArr;
                if (i21 < i22) {
                    i18 = i24;
                    break;
                }
                int i25 = i16 & i12;
                i16 >>= i22;
                i21 -= i22;
                if (i25 == i4) {
                    i22 = i7;
                    i11 = i6;
                    i12 = i8;
                    i23 = -1;
                } else {
                    if (i25 == i5) {
                        i18 = i24;
                        break;
                    }
                    byte[] bArr4 = bArr2;
                    if (i23 == -1) {
                        bArrB[i17] = bArr[i25];
                        i17++;
                        i13++;
                        i23 = i25;
                        i24 = i23;
                        bArr2 = bArr4;
                    } else {
                        if (i25 >= i11) {
                            bArr4[i19] = (byte) i24;
                            i19++;
                            s = i23;
                        } else {
                            s = i25;
                        }
                        while (s >= i4) {
                            bArr4[i19] = bArr[s];
                            i19++;
                            s = sArr2[s];
                        }
                        int i26 = bArr[s] & Command.INFO_MAX_PACKET_SIZE;
                        byte b2 = (byte) i26;
                        bArrB[i17] = b2;
                        while (true) {
                            i17++;
                            i13++;
                            if (i19 <= 0) {
                                break;
                            }
                            i19--;
                            bArrB[i17] = bArr4[i19];
                        }
                        if (i11 < 4096) {
                            sArr2[i11] = (short) i23;
                            bArr[i11] = b2;
                            i11++;
                            if ((i11 & i12) == 0 && i11 < 4096) {
                                i22++;
                                i12 += i11;
                            }
                        }
                        i23 = i25;
                        bArr2 = bArr4;
                        i24 = i26;
                    }
                }
            }
            i15 = i21;
            sArr = sArr2;
            bArr = bArr;
            b = 0;
            i20 = i23;
            i10 = i22;
            hm4Var = this;
        }
        Arrays.fill(bArrB, i17, i3, b);
    }

    public int n(int i) {
        if (i < 0) {
            return -1;
        }
        tx1 tx1Var = this.l;
        if (i < tx1Var.c) {
            return ((qx1) tx1Var.e.get(i)).i;
        }
        return -1;
    }

    public final Bitmap o() {
        Boolean bool = this.s;
        Bitmap bitmapC = this.c.c(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap$Config.ARGB_8888 : this.t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    public final int p() {
        int iQ = q();
        if (iQ <= 0) {
            return iQ;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iQ, byteBuffer.remaining()));
        return iQ;
    }

    public final int q() {
        return this.d.get() & Command.INFO_MAX_PACKET_SIZE;
    }

    public synchronized void r(tx1 tx1Var, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = tx1Var;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator it = tx1Var.e.iterator();
            while (it.hasNext()) {
                if (((qx1) it.next()).g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i2 = tx1Var.f;
            this.r = i2 / iHighestOneBit;
            int i3 = tx1Var.g;
            this.q = i3 / iHighestOneBit;
            this.i = this.c.b(i2 * i3);
            this.j = this.c.d(this.r * this.q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Bitmap s(qx1 qx1Var, qx1 qx1Var2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (qx1Var2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.c.a(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (qx1Var2 != null && qx1Var2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (qx1Var2 != null && (i2 = qx1Var2.g) > 0) {
            if (i2 == 2) {
                if (!qx1Var.f) {
                    tx1 tx1Var = this.l;
                    int i4 = tx1Var.l;
                    if (qx1Var.k == null || tx1Var.j != qx1Var.h) {
                        i3 = i4;
                    }
                }
                int i5 = qx1Var2.d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = qx1Var2.b / i6;
                int i9 = qx1Var2.c / i6;
                int i10 = qx1Var2.a / i6;
                int i11 = this.r;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i16 = this.r;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.q);
            }
        }
        m(qx1Var);
        if (qx1Var.e || this.p != 1) {
            k(qx1Var);
        } else {
            l(qx1Var);
        }
        if (this.n && ((i = qx1Var.g) == 0 || i == 1)) {
            Bitmap bitmapO = this.m;
            if (bitmapO == null) {
                bitmapO = o();
                this.m = bitmapO;
            }
            int i17 = this.r;
            bitmapO.setPixels(iArr, 0, i17, 0, 0, i17, this.q);
        }
        Bitmap bitmapO2 = o();
        int i18 = this.r;
        bitmapO2.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return bitmapO2;
    }

    public hm4(kx1$a kx1_a, tx1 tx1Var, ByteBuffer byteBuffer, int i) {
        this(kx1_a);
        r(tx1Var, byteBuffer, i);
    }
}
