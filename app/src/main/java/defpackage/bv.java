package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv {
    public byte[] a;
    public int b;

    public bv(int i) {
        this.a = new byte[i];
    }

    public final void a(String str, int i) {
        int length = str.length();
        int i2 = i;
        int i3 = i2;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 1 || cCharAt > 127) {
                i3 = cCharAt <= 2047 ? i3 + 2 : i3 + 3;
            } else {
                i3++;
            }
            i2++;
        }
        if (i3 > 65535) {
            xm5.a("UTF8 string too large");
            return;
        }
        int i4 = this.b;
        int i5 = i4 - i;
        int i6 = i5 - 2;
        if (i6 >= 0) {
            byte[] bArr = this.a;
            bArr[i6] = (byte) (i3 >>> 8);
            bArr[i5 - 1] = (byte) i3;
        }
        if ((i4 + i3) - i > this.a.length) {
            b(i3 - i);
        }
        int i7 = this.b;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 1 || cCharAt2 > 127) {
                byte[] bArr2 = this.a;
                if (cCharAt2 <= 2047) {
                    int i8 = i7 + 1;
                    bArr2[i7] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                    i7 += 2;
                    bArr2[i8] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    bArr2[i7] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                    int i9 = i7 + 2;
                    bArr2[i7 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    i7 += 3;
                    bArr2[i9] = (byte) ((cCharAt2 & '?') | 128);
                }
            } else {
                this.a[i7] = (byte) cCharAt2;
                i7++;
            }
            i++;
        }
        this.b = i7;
    }

    public final void b(int i) {
        byte[] bArr = new byte[Math.max(this.a.length * 2, this.b + i)];
        System.arraycopy(this.a, 0, bArr, 0, this.b);
        this.a = bArr;
    }

    public final void c(int i, int i2) {
        int i3 = this.b;
        if (i3 + 2 > this.a.length) {
            b(2);
        }
        byte[] bArr = this.a;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) i2;
        this.b = i3 + 2;
    }

    public final bv d(int i, int i2) {
        int i3 = this.b;
        if (i3 + 3 > this.a.length) {
            b(3);
        }
        byte[] bArr = this.a;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) i2;
        this.b = i3 + 3;
        return this;
    }

    public final void e(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 + 5 > this.a.length) {
            b(5);
        }
        byte[] bArr = this.a;
        bArr[i4] = (byte) i;
        bArr[i4 + 1] = (byte) (i2 >>> 8);
        bArr[i4 + 2] = (byte) i2;
        bArr[i4 + 3] = (byte) (i3 >>> 8);
        bArr[i4 + 4] = (byte) i3;
        this.b = i4 + 5;
    }

    public bv f(int i) {
        int i2 = this.b;
        int i3 = i2 + 1;
        if (i3 > this.a.length) {
            b(1);
        }
        this.a[i2] = (byte) i;
        this.b = i3;
        return this;
    }

    public void g(byte[] bArr, int i, int i2) {
        if (this.b + i2 > this.a.length) {
            b(i2);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i, this.a, this.b, i2);
        }
        this.b += i2;
    }

    public bv h(int i) {
        int i2 = this.b;
        if (i2 + 4 > this.a.length) {
            b(4);
        }
        byte[] bArr = this.a;
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        this.b = i2 + 4;
        return this;
    }

    public void i(long j) {
        int i = this.b;
        if (i + 8 > this.a.length) {
            b(8);
        }
        byte[] bArr = this.a;
        int i2 = (int) (j >>> 32);
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 3] = (byte) i2;
        int i3 = (int) j;
        bArr[i + 4] = (byte) (i3 >>> 24);
        bArr[i + 5] = (byte) (i3 >>> 16);
        bArr[i + 6] = (byte) (i3 >>> 8);
        bArr[i + 7] = (byte) i3;
        this.b = i + 8;
    }

    public bv j(int i) {
        int i2 = this.b;
        if (i2 + 2 > this.a.length) {
            b(2);
        }
        byte[] bArr = this.a;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        this.b = i2 + 2;
        return this;
    }

    public void k(String str) {
        int length = str.length();
        if (length > 65535) {
            xm5.a("UTF8 string too large");
            return;
        }
        int i = this.b;
        if (i + 2 + length > this.a.length) {
            b(length + 2);
        }
        byte[] bArr = this.a;
        int i2 = i + 1;
        bArr[i] = (byte) (length >>> 8);
        int i3 = i + 2;
        bArr[i2] = (byte) length;
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < 1 || cCharAt > 127) {
                this.b = i3;
                a(str, i4);
                return;
            } else {
                bArr[i3] = (byte) cCharAt;
                i4++;
                i3++;
            }
        }
        this.b = i3;
    }
}
