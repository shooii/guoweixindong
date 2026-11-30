package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yj4$c implements yj4$b {
    public final short[] a;
    public short[] b;
    public short[] c;
    public short[] d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ yj4 h;

    public yj4$c(yj4 yj4Var) {
        this.h = yj4Var;
        this.a = new short[yj4.a(yj4Var)];
        this.b = new short[yj4.a(yj4Var) * yj4.b(yj4Var)];
        this.c = new short[yj4.a(yj4Var) * yj4.b(yj4Var)];
        this.d = new short[yj4.a(yj4Var) * yj4.b(yj4Var)];
    }

    @Override // defpackage.yj4$b
    public void a(int i, int i2) {
        for (int i3 = 0; i3 < yj4.b(this.h) * i2; i3++) {
            this.b[i + i3] = 0;
        }
    }

    @Override // defpackage.yj4$b
    public void b(int i, int i2) {
        short[] sArr = this.b;
        int iA = yj4.a(this.h) / i2;
        int iB = yj4.b(this.h) * i2;
        int iB2 = i * yj4.b(this.h);
        for (int i3 = 0; i3 < iA; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < iB; i5++) {
                i4 += sArr[(i3 * iB) + iB2 + i5];
            }
            this.a[i3] = (short) (i4 / iB);
        }
    }

    @Override // defpackage.yj4$b
    public int c(int i, int i2, int i3) {
        return s(this.b, i, i2, i3);
    }

    @Override // defpackage.yj4$b
    public void d(int i) {
        this.c = r(this.c, yj4.c(this.h), i);
    }

    @Override // defpackage.yj4$b
    public boolean e() {
        if (this.e == 0 || yj4.d(this.h) == 0) {
            return false;
        }
        int i = this.f;
        int i2 = this.e;
        return i <= i2 * 3 && i2 * 2 > this.g * 3;
    }

    @Override // defpackage.yj4$b
    public void f(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = this.c;
        short[] sArr2 = this.b;
        x(i, i2, sArr, i3, sArr2, i4, sArr2, i5);
    }

    @Override // defpackage.yj4$b
    public void flush() {
        this.g = 0;
        this.e = 0;
        this.f = 0;
    }

    @Override // defpackage.yj4$b
    public void g(int i) {
        this.b = r(this.b, yj4.e(this.h), i);
    }

    @Override // defpackage.yj4$b
    public int h(int i, int i2, int i3) {
        return s(this.a, i, i2, i3);
    }

    @Override // defpackage.yj4$b
    public void i(int i, long j, long j2) {
        int i2 = 0;
        while (i2 < yj4.b(this.h)) {
            yj4$c yj4_c = this;
            this.c[(yj4.c(this.h) * yj4.b(this.h)) + i2] = yj4_c.w(this.d, (yj4.b(this.h) * i) + i2, j, j2);
            i2++;
            this = yj4_c;
        }
    }

    @Override // defpackage.yj4$b
    public void j() {
        this.g = this.e;
    }

    @Override // defpackage.yj4$b
    public /* bridge */ /* synthetic */ Object k() {
        return t();
    }

    @Override // defpackage.yj4$b
    public /* bridge */ /* synthetic */ Object l() {
        return u();
    }

    @Override // defpackage.yj4$b
    public /* bridge */ /* synthetic */ Object m() {
        return v();
    }

    @Override // defpackage.yj4$b
    public void n(ByteBuffer byteBuffer, int i) {
        byteBuffer.asShortBuffer().get(this.b, yj4.e(this.h) * yj4.b(this.h), i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.yj4$b
    public void o(int i) {
        this.d = r(this.d, yj4.f(this.h), i);
    }

    @Override // defpackage.yj4$b
    public int p() {
        return 2;
    }

    @Override // defpackage.yj4$b
    public void q(ByteBuffer byteBuffer, int i) {
        byteBuffer.asShortBuffer().put(this.c, 0, yj4.b(this.h) * i);
        byteBuffer.position(byteBuffer.position() + (i * p() * yj4.b(this.h)));
    }

    public final short[] r(short[] sArr, int i, int i2) {
        int length = sArr.length / yj4.b(this.h);
        return i + i2 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i2) * yj4.b(this.h));
    }

    public final int s(short[] sArr, int i, int i2, int i3) {
        int iB = i * yj4.b(this.h);
        int i4 = BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                iAbs += Math.abs(sArr[iB + i8] - sArr[(iB + i2) + i8]);
            }
            if (iAbs * i6 < i5 * i2) {
                i6 = i2;
                i5 = iAbs;
            }
            if (iAbs * i4 > i7 * i2) {
                i4 = i2;
                i7 = iAbs;
            }
            i2++;
        }
        this.e = i5 / i6;
        this.f = i7 / i4;
        return i6;
    }

    public short[] t() {
        return this.b;
    }

    public short[] u() {
        return this.c;
    }

    public short[] v() {
        return this.d;
    }

    public final short w(short[] sArr, int i, long j, long j2) {
        short s = sArr[i];
        short s2 = sArr[i + yj4.b(this.h)];
        long jG = ((long) yj4.g(this.h)) * j;
        long jH = ((long) yj4.h(this.h)) * j2;
        long jH2 = ((long) (yj4.h(this.h) + 1)) * j2;
        long j3 = jH2 - jG;
        long j4 = jH2 - jH;
        return (short) (((((long) s) * j3) + ((j4 - j3) * ((long) s2))) / j4);
    }

    public final void x(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
