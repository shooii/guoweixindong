package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yj4$a implements yj4$b {
    public final float[] a;
    public float[] b;
    public float[] c;
    public float[] d;
    public double e;
    public double f;
    public double g;
    public final /* synthetic */ yj4 h;

    public yj4$a(yj4 yj4Var) {
        this.h = yj4Var;
        this.a = new float[yj4.a(yj4Var)];
        this.b = new float[yj4.a(yj4Var) * yj4.b(yj4Var)];
        this.c = new float[yj4.a(yj4Var) * yj4.b(yj4Var)];
        this.d = new float[yj4.a(yj4Var) * yj4.b(yj4Var)];
    }

    @Override // defpackage.yj4$b
    public void a(int i, int i2) {
        for (int i3 = 0; i3 < yj4.b(this.h) * i2; i3++) {
            this.b[i + i3] = 0.0f;
        }
    }

    @Override // defpackage.yj4$b
    public void b(int i, int i2) {
        int iA = yj4.a(this.h) / i2;
        int iB = yj4.b(this.h) * i2;
        int iB2 = i * yj4.b(this.h);
        for (int i3 = 0; i3 < iA; i3++) {
            double d = 0.0d;
            for (int i4 = 0; i4 < iB; i4++) {
                d += (double) this.b[(i3 * iB) + iB2 + i4];
            }
            this.a[i3] = (float) (d / ((double) iB));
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
        if (this.e == 0.0d || yj4.d(this.h) == 0) {
            return false;
        }
        double d = this.f;
        double d2 = this.e;
        return d <= d2 * 3.0d && d2 * 2.0d > this.g * 3.0d;
    }

    @Override // defpackage.yj4$b
    public void f(int i, int i2, int i3, int i4, int i5) {
        float[] fArr = this.c;
        float[] fArr2 = this.b;
        x(i, i2, fArr, i3, fArr2, i4, fArr2, i5);
    }

    @Override // defpackage.yj4$b
    public void flush() {
        this.g = 0.0d;
        this.e = 0.0d;
        this.f = 0.0d;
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
            yj4$a yj4_a = this;
            this.c[(yj4.c(this.h) * yj4.b(this.h)) + i2] = yj4_a.w(this.d, (yj4.b(this.h) * i) + i2, j, j2);
            i2++;
            this = yj4_a;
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
        byteBuffer.asFloatBuffer().get(this.b, yj4.e(this.h) * yj4.b(this.h), i / p());
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.yj4$b
    public void o(int i) {
        this.d = r(this.d, yj4.f(this.h), i);
    }

    @Override // defpackage.yj4$b
    public int p() {
        return 4;
    }

    @Override // defpackage.yj4$b
    public void q(ByteBuffer byteBuffer, int i) {
        byteBuffer.asFloatBuffer().put(this.c, 0, yj4.b(this.h) * i);
        byteBuffer.position(byteBuffer.position() + (i * p() * yj4.b(this.h)));
    }

    public final float[] r(float[] fArr, int i, int i2) {
        int length = fArr.length / yj4.b(this.h);
        return i + i2 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i2) * yj4.b(this.h));
    }

    public final int s(float[] fArr, int i, int i2, int i3) {
        int iB = yj4.b(this.h) * i;
        double d = 1.0d;
        int i4 = 0;
        double d2 = 0.0d;
        int i5 = 255;
        int i6 = i2;
        while (i6 <= i3) {
            double dAbs = 0.0d;
            for (int i7 = 0; i7 < i6; i7++) {
                dAbs += (double) Math.abs(fArr[iB + i7] - fArr[(iB + i6) + i7]);
            }
            int i8 = iB;
            double d3 = i6;
            if (((double) i4) * dAbs < d * d3) {
                i4 = i6;
                d = dAbs;
            }
            if (((double) i5) * dAbs > d3 * d2) {
                i5 = i6;
                d2 = dAbs;
            }
            i6++;
            iB = i8;
        }
        this.e = d / ((double) i4);
        this.f = d2 / ((double) i5);
        return i4;
    }

    public float[] t() {
        return this.b;
    }

    public float[] u() {
        return this.c;
    }

    public float[] v() {
        return this.d;
    }

    public final float w(float[] fArr, int i, long j, long j2) {
        float f = fArr[i];
        float f2 = fArr[i + yj4.b(this.h)];
        long jG = ((long) yj4.g(this.h)) * j;
        long jH = ((long) yj4.h(this.h)) * j2;
        long jH2 = ((long) (yj4.h(this.h) + 1)) * j2;
        long j3 = jH2 - jG;
        long j4 = jH2 - jH;
        return ((j3 * f) + ((j4 - j3) * f2)) / j4;
    }

    public final void x(int i, int i2, float[] fArr, int i3, float[] fArr2, int i4, float[] fArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                fArr[i7] = ((fArr2[i9] * (i - i10)) + (fArr3[i8] * i10)) / i;
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
