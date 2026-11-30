package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sa1 extends FilterOutputStream {
    public static final byte[] g = "Exif\u0000\u0000".getBytes(ma1.e);
    public final na1 a;
    public final byte[] b;
    public final ByteBuffer c;
    public int d;
    public int e;
    public int f;

    public sa1(OutputStream outputStream, na1 na1Var) {
        super(new BufferedOutputStream(outputStream, DataUtil.SIZE_64K));
        this.b = new byte[1];
        this.c = ByteBuffer.allocate(4);
        this.d = 0;
        this.a = na1Var;
    }

    public final int a(int i, byte[] bArr, int i2, int i3) {
        int iMin = Math.min(i3, i - this.c.position());
        this.c.put(bArr, i2, iMin);
        return iMin;
    }

    public final void b(xu xuVar) throws IOException {
        na1 na1Var;
        ua1[][] ua1VarArr = na1.i;
        int[] iArr = new int[ua1VarArr.length];
        int[] iArr2 = new int[ua1VarArr.length];
        for (ua1 ua1Var : na1.g) {
            for (int i = 0; i < na1.i.length; i++) {
                this.a.d(i).remove(ua1Var.b);
            }
        }
        if (!this.a.d(1).isEmpty()) {
            this.a.d(0).put(na1.g[1].b, ma1.f(0L, this.a.e()));
        }
        if (!this.a.d(2).isEmpty()) {
            this.a.d(0).put(na1.g[2].b, ma1.f(0L, this.a.e()));
        }
        if (!this.a.d(3).isEmpty()) {
            this.a.d(1).put(na1.g[3].b, ma1.f(0L, this.a.e()));
        }
        for (int i2 = 0; i2 < na1.i.length; i2++) {
            Iterator it = this.a.d(i2).entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iJ = ((ma1) ((Map$Entry) it.next()).getValue()).j();
                if (iJ > 4) {
                    i3 += iJ;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        int i4 = 0;
        while (true) {
            int length = na1.i.length;
            na1Var = this.a;
            if (i4 >= length) {
                break;
            }
            if (!na1Var.d(i4).isEmpty()) {
                iArr[i4] = size;
                size += (this.a.d(i4).size() * 12) + 6 + iArr2[i4];
            }
            i4++;
        }
        int i5 = size + 8;
        if (!na1Var.d(1).isEmpty()) {
            this.a.d(0).put(na1.g[1].b, ma1.f(iArr[1], this.a.e()));
        }
        if (!this.a.d(2).isEmpty()) {
            this.a.d(0).put(na1.g[2].b, ma1.f(iArr[2], this.a.e()));
        }
        if (!this.a.d(3).isEmpty()) {
            this.a.d(1).put(na1.g[3].b, ma1.f(iArr[3], this.a.e()));
        }
        xuVar.k(i5);
        xuVar.write(g);
        xuVar.i(this.a.e() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        xuVar.a(this.a.e());
        xuVar.k(42);
        xuVar.j(8L);
        for (int i6 = 0; i6 < na1.i.length; i6++) {
            if (!this.a.d(i6).isEmpty()) {
                xuVar.k(this.a.d(i6).size());
                int size2 = iArr[i6] + 2 + (this.a.d(i6).size() * 12) + 4;
                for (Map$Entry map$Entry : this.a.d(i6).entrySet()) {
                    int i7 = ((ua1) hw3.h((ua1) ((HashMap) na1$b.f.get(i6)).get(map$Entry.getKey()), "Tag not supported: " + ((String) map$Entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).a;
                    ma1 ma1Var = (ma1) map$Entry.getValue();
                    int iJ2 = ma1Var.j();
                    xuVar.k(i7);
                    xuVar.k(ma1Var.a);
                    xuVar.e(ma1Var.b);
                    if (iJ2 > 4) {
                        xuVar.j(size2);
                        size2 += iJ2;
                    } else {
                        xuVar.write(ma1Var.d);
                        if (iJ2 < 4) {
                            while (iJ2 < 4) {
                                xuVar.b(0);
                                iJ2++;
                            }
                        }
                    }
                }
                xuVar.j(0L);
                Iterator it2 = this.a.d(i6).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((ma1) ((Map$Entry) it2.next()).getValue()).d;
                    if (bArr.length > 4) {
                        xuVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        xuVar.a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        while (true) {
            int i3 = this.e;
            if ((i3 <= 0 && this.f <= 0 && this.d == 2) || i2 <= 0) {
                break;
            }
            if (i3 > 0) {
                int iMin = Math.min(i2, i3);
                i2 -= iMin;
                this.e -= iMin;
                i += iMin;
            }
            int i4 = this.f;
            if (i4 > 0) {
                int iMin2 = Math.min(i2, i4);
                ((FilterOutputStream) this).out.write(bArr, i, iMin2);
                i2 -= iMin2;
                this.f -= iMin2;
                i += iMin2;
            }
            if (i2 == 0) {
                return;
            }
            int i5 = this.d;
            if (i5 == 0) {
                int iA = a(2, bArr, i, i2);
                i += iA;
                i2 -= iA;
                if (this.c.position() < 2) {
                    return;
                }
                this.c.rewind();
                if (this.c.getShort() != -40) {
                    sk5.a("Not a valid jpeg image, cannot write exif");
                    return;
                }
                ((FilterOutputStream) this).out.write(this.c.array(), 0, 2);
                this.d = 1;
                this.c.rewind();
                xu xuVar = new xu(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                xuVar.i((short) -31);
                b(xuVar);
            } else if (i5 != 1) {
                continue;
            } else {
                int iA2 = a(4, bArr, i, i2);
                i += iA2;
                i2 -= iA2;
                if (this.c.position() == 2 && this.c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.c.array(), 0, 2);
                    this.c.rewind();
                }
                if (this.c.position() < 4) {
                    return;
                }
                this.c.rewind();
                short s = this.c.getShort();
                if (s == -31) {
                    this.e = (this.c.getShort() & 65535) - 2;
                    this.d = 2;
                } else {
                    boolean zA = sa1$a.a(s);
                    OutputStream outputStream = ((FilterOutputStream) this).out;
                    if (zA) {
                        outputStream.write(this.c.array(), 0, 4);
                        this.d = 2;
                    } else {
                        outputStream.write(this.c.array(), 0, 4);
                        this.f = (this.c.getShort() & 65535) - 2;
                    }
                }
                this.c.rewind();
            }
        }
        if (i2 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
