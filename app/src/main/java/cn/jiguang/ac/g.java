package cn.jiguang.ac;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g implements Serializable, Comparable {
    public static final g a;
    public static final g b;
    private static final byte[] f = {0};
    private static final byte[] g = {1, Command.COMMAND_FIND_DEVICE};
    private static final DecimalFormat h;
    private static final byte[] i;
    private static final g j;
    private byte[] c;
    private long d;
    private int e;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        h = decimalFormat;
        i = new byte[256];
        decimalFormat.setMinimumIntegerDigits(3);
        int i2 = 0;
        while (true) {
            byte[] bArr = i;
            if (i2 >= bArr.length) {
                g gVar = new g();
                a = gVar;
                gVar.b(f, 0, 1);
                g gVar2 = new g();
                b = gVar2;
                gVar2.c = new byte[0];
                g gVar3 = new g();
                j = gVar3;
                gVar3.b(g, 0, 1);
                return;
            }
            if (i2 < 65 || i2 > 90) {
                bArr[i2] = (byte) i2;
            } else {
                bArr[i2] = (byte) (i2 + 32);
            }
            i2++;
        }
    }

    public g(String str, g gVar) throws IOException {
        int i2;
        boolean z;
        int i3;
        if (str.equals("")) {
            throw a(str, "empty name");
        }
        if (str.equals("@")) {
            if (gVar == null) {
                b(b, this);
                return;
            } else {
                b(gVar, this);
                return;
            }
        }
        if (str.equals(".")) {
            b(a, this);
            return;
        }
        byte[] bArr = new byte[64];
        int i4 = 0;
        boolean z2 = false;
        int i5 = -1;
        int i6 = 1;
        int i7 = 0;
        for (int i8 = 0; i8 < str.length(); i8++) {
            byte bCharAt = (byte) str.charAt(i8);
            if (z2) {
                if (bCharAt >= 48 && bCharAt <= 57 && i4 < 3) {
                    i4++;
                    i7 = (i7 * 10) + (bCharAt - 48);
                    if (i7 > 255) {
                        throw a(str, "bad escape");
                    }
                    if (i4 < 3) {
                        continue;
                    } else {
                        bCharAt = (byte) i7;
                    }
                } else if (i4 > 0 && i4 < 3) {
                    throw a(str, "bad escape");
                }
                if (i6 > 63) {
                    throw a(str, "label too long");
                }
                i3 = i6 + 1;
                bArr[i6] = bCharAt;
                i5 = i6;
                z2 = false;
                i6 = i3;
            } else if (bCharAt == 92) {
                i4 = 0;
                i7 = 0;
                z2 = true;
            } else if (bCharAt != 46) {
                i5 = i5 == -1 ? i8 : i5;
                if (i6 > 63) {
                    throw a(str, "label too long");
                }
                i3 = i6 + 1;
                bArr[i6] = bCharAt;
                i6 = i3;
            } else {
                if (i5 == -1) {
                    throw a(str, "invalid empty label");
                }
                bArr[0] = (byte) (i6 - 1);
                a(str, bArr, 0, 1);
                i5 = -1;
                i6 = 1;
            }
        }
        if (i4 > 0 && i4 < 3) {
            throw a(str, "bad escape");
        }
        if (z2) {
            throw a(str, "bad escape");
        }
        if (i5 == -1) {
            z = true;
            i2 = 0;
            a(str, f, 0, 1);
        } else {
            i2 = 0;
            bArr[0] = (byte) (i6 - 1);
            a(str, bArr, 0, 1);
            z = false;
        }
        if (gVar == null || z) {
            return;
        }
        a(str, gVar.c, gVar.a(i2), gVar.d());
    }

    private final void a(byte[] bArr, int i2, int i3) throws IOException {
        String str;
        byte[] bArr2 = this.c;
        int length = bArr2 == null ? 0 : bArr2.length - a(0);
        int i4 = i2;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = bArr[i4];
            if (i7 > 63) {
                str = "invalid label";
                uk5.a(str);
                return;
            } else {
                int i8 = i7 + 1;
                i4 += i8;
                i5 += i8;
            }
        }
        int i9 = length + i5;
        if (i9 > 255) {
            throw new IOException();
        }
        int iD = d();
        int i10 = iD + i3;
        if (i10 > 128) {
            str = "too many labels";
            uk5.a(str);
            return;
        }
        byte[] bArr3 = new byte[i9];
        if (length != 0) {
            System.arraycopy(this.c, a(0), bArr3, 0, length);
        }
        System.arraycopy(bArr, i2, bArr3, length, i5);
        this.c = bArr3;
        for (int i11 = 0; i11 < i3; i11++) {
            a(iD + i11, length);
            length += bArr3[length] + 1;
        }
        b(i10);
    }

    private final boolean b(byte[] bArr, int i2) {
        int iB = b();
        int iA = a(0);
        for (int i3 = 0; i3 < iB; i3++) {
            byte b2 = this.c[iA];
            if (b2 != bArr[i2]) {
                return false;
            }
            iA++;
            i2++;
            if (b2 > 63) {
                uk5.a("invalid label");
                return false;
            }
            int i4 = 0;
            while (i4 < b2) {
                byte[] bArr2 = i;
                int i5 = iA + 1;
                int i6 = i2 + 1;
                if (bArr2[this.c[iA] & Command.INFO_MAX_PACKET_SIZE] != bArr2[bArr[i2] & Command.INFO_MAX_PACKET_SIZE]) {
                    return false;
                }
                i4++;
                i2 = i6;
                iA = i5;
            }
        }
        return true;
    }

    private final int d() {
        return (int) (this.d & 255);
    }

    public byte[] c() {
        int iB = b();
        if (iB == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[this.c.length - a(0)];
        int iA = a(0);
        int i2 = 0;
        for (int i3 = 0; i3 < iB; i3++) {
            byte b2 = this.c[iA];
            if (b2 > 63) {
                uk5.a("invalid label");
                return null;
            }
            iA++;
            bArr[i2] = b2;
            i2++;
            int i4 = 0;
            while (i4 < b2) {
                bArr[i2] = i[this.c[iA] & Command.INFO_MAX_PACKET_SIZE];
                i4++;
                i2++;
                iA++;
            }
        }
        return bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g gVar = (g) obj;
        if (this == gVar) {
            return 0;
        }
        int iB = b();
        int iB2 = gVar.b();
        int i2 = iB > iB2 ? iB2 : iB;
        for (int i3 = 1; i3 <= i2; i3++) {
            int iA = a(iB - i3);
            int iA2 = gVar.a(iB2 - i3);
            byte b2 = this.c[iA];
            byte b3 = gVar.c[iA2];
            for (int i4 = 0; i4 < b2 && i4 < b3; i4++) {
                byte[] bArr = i;
                int i5 = bArr[this.c[(i4 + iA) + 1] & Command.INFO_MAX_PACKET_SIZE] - bArr[gVar.c[(i4 + iA2) + 1] & Command.INFO_MAX_PACKET_SIZE];
                if (i5 != 0) {
                    return i5;
                }
            }
            if (b2 != b3) {
                return b2 - b3;
            }
        }
        return iB - iB2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (gVar.e == 0) {
            gVar.hashCode();
        }
        if (this.e == 0) {
            hashCode();
        }
        if (gVar.e == this.e && gVar.b() == b()) {
            return b(gVar.c, gVar.a(0));
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 0;
        int iA = a(0);
        while (true) {
            byte[] bArr = this.c;
            if (iA >= bArr.length) {
                this.e = i3;
                return i3;
            }
            i3 += (i3 << 3) + i[bArr[iA] & Command.INFO_MAX_PACKET_SIZE];
            iA++;
        }
    }

    public String toString() {
        return a(false);
    }

    private final void b(int i2) {
        this.d = (this.d & (-256)) | ((long) i2);
    }

    private static final void b(g gVar, g gVar2) {
        if (gVar.a(0) == 0) {
            gVar2.c = gVar.c;
            gVar2.d = gVar.d;
            return;
        }
        int iA = gVar.a(0);
        int length = gVar.c.length - iA;
        int iB = gVar.b();
        byte[] bArr = new byte[length];
        gVar2.c = bArr;
        System.arraycopy(gVar.c, iA, bArr, 0, length);
        for (int i2 = 0; i2 < iB && i2 < 7; i2++) {
            gVar2.a(i2, gVar.a(i2) - iA);
        }
        gVar2.b(iB);
    }

    private final void b(byte[] bArr, int i2, int i3) {
        try {
            a(bArr, i2, i3);
        } catch (Exception unused) {
        }
    }

    public int b() {
        return d();
    }

    public static g a(g gVar, g gVar2) throws IOException {
        if (gVar.a()) {
            return gVar;
        }
        g gVar3 = new g();
        b(gVar, gVar3);
        gVar3.a(gVar2.c, gVar2.a(0), gVar2.d());
        return gVar3;
    }

    public static g a(String str) {
        return a(str, (g) null);
    }

    public static g a(String str, g gVar) {
        if (!str.equals("@") || gVar == null) {
            return str.equals(".") ? a : new g(str, gVar);
        }
        return gVar;
    }

    private static IOException a(String str, String str2) {
        return new IOException("'" + str + "': " + str2);
    }

    public String a(boolean z) {
        int iB = b();
        if (iB == 0) {
            return "@";
        }
        if (iB == 1 && this.c[a(0)] == 0) {
            return ".";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int iA = a(0);
        for (int i2 = 0; i2 < iB; i2++) {
            byte b2 = this.c[iA];
            if (b2 > 63) {
                uk5.a("invalid label");
                return null;
            }
            if (b2 == 0) {
                if (!z) {
                    stringBuffer.append('.');
                    break;
                }
                break;
            }
            if (i2 > 0) {
                stringBuffer.append('.');
            }
            stringBuffer.append(a(this.c, iA));
            iA += b2 + 1;
        }
        return stringBuffer.toString();
    }

    private String a(byte[] bArr, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = i2 + 1;
        int i4 = bArr[i2];
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            int i6 = bArr[i5] & Command.INFO_MAX_PACKET_SIZE;
            if (i6 <= 32 || i6 >= 127) {
                stringBuffer.append('\\');
                stringBuffer.append(h.format(i6));
            } else {
                if (i6 == 34 || i6 == 40 || i6 == 41 || i6 == 46 || i6 == 59 || i6 == 92 || i6 == 64 || i6 == 36) {
                    stringBuffer.append('\\');
                }
                stringBuffer.append((char) i6);
            }
        }
        return stringBuffer.toString();
    }

    private final void a(int i2, int i3) {
        if (i2 >= 7) {
            return;
        }
        int i4 = (7 - i2) * 8;
        this.d = (((long) i3) << i4) | (this.d & (~(255 << i4)));
    }

    public void a(c cVar) {
        cVar.a(c());
    }

    public void a(c cVar, a aVar) {
        int iB = b();
        int i2 = 0;
        while (i2 < iB - 1) {
            g gVar = i2 == 0 ? this : new g(this, i2);
            int iA = aVar != null ? aVar.a(gVar) : -1;
            if (iA >= 0) {
                cVar.c(49152 | iA);
                return;
            }
            if (aVar != null) {
                aVar.a(cVar.a(), gVar);
            }
            int iA2 = a(i2);
            byte[] bArr = this.c;
            cVar.a(bArr, iA2, bArr[iA2] + 1);
            i2++;
        }
        cVar.b(0);
    }

    public void a(c cVar, a aVar, boolean z) {
        if (z) {
            a(cVar);
        } else {
            a(cVar, aVar);
        }
    }

    private final void a(String str, byte[] bArr, int i2, int i3) throws IOException {
        try {
            a(bArr, i2, i3);
        } catch (Exception unused) {
            throw a(str, "Name too long");
        }
    }

    private final int a(int i2) {
        if (i2 == 0 && d() == 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= d()) {
            xm5.a("label out of range");
            return 0;
        }
        if (i2 < 7) {
            return ((int) (this.d >>> ((7 - i2) * 8))) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        }
        int iA = a(6);
        for (int i3 = 6; i3 < i2; i3++) {
            iA += this.c[iA] + 1;
        }
        return iA;
    }

    public boolean a() {
        int iB = b();
        return iB != 0 && this.c[a(iB - 1)] == 0;
    }

    public g(b bVar) throws IOException {
        byte[] bArr = new byte[64];
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            int iF = bVar.f();
            int i2 = iF & 192;
            if (i2 != 0) {
                if (i2 != 192) {
                    sk5.a("bad label type");
                    throw null;
                }
                int iF2 = bVar.f() + ((iF & (-193)) << 8);
                if (iF2 >= bVar.a() - 2) {
                    sk5.a("bad compression");
                    throw null;
                }
                if (!z2) {
                    bVar.d();
                    z2 = true;
                }
                bVar.b(iF2);
            } else {
                if (d() >= 128) {
                    sk5.a("too many labels");
                    throw null;
                }
                if (iF == 0) {
                    a(f, 0, 1);
                    z = true;
                } else {
                    bArr[0] = (byte) iF;
                    bVar.a(bArr, 1, iF);
                    a(bArr, 0, 1);
                }
            }
        }
        if (z2) {
            bVar.e();
        }
    }

    public g(g gVar, int i2) {
        int iB = gVar.b();
        if (i2 > iB) {
            xm5.a("attempted to remove too many labels");
            throw null;
        }
        this.c = gVar.c;
        int i3 = iB - i2;
        b(i3);
        for (int i4 = 0; i4 < 7 && i4 < i3; i4++) {
            a(i4, gVar.a(i4 + i2));
        }
    }

    private g() {
    }
}
