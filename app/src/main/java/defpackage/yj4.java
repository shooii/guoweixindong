package defpackage;

import com.amap.api.services.core.AMapException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yj4 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final yj4$b i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public double q;

    public yj4(int i, int i2, float f, float f2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        this.h = i4 * 2;
        this.i = z ? new yj4$a(this) : new yj4$c(this);
    }

    public static /* synthetic */ int a(yj4 yj4Var) {
        return yj4Var.h;
    }

    public static /* synthetic */ int b(yj4 yj4Var) {
        return yj4Var.b;
    }

    public static /* synthetic */ int c(yj4 yj4Var) {
        return yj4Var.k;
    }

    public static /* synthetic */ int d(yj4 yj4Var) {
        return yj4Var.p;
    }

    public static /* synthetic */ int e(yj4 yj4Var) {
        return yj4Var.j;
    }

    public static /* synthetic */ int f(yj4 yj4Var) {
        return yj4Var.l;
    }

    public static /* synthetic */ int g(yj4 yj4Var) {
        return yj4Var.n;
    }

    public static /* synthetic */ int h(yj4 yj4Var) {
        return yj4Var.m;
    }

    public final void i(float f, int i) {
        int i2;
        int i3;
        if (this.k == i) {
            return;
        }
        int i4 = this.a;
        long j = (long) (i4 / f);
        long j2 = i4;
        while (j != 0 && j2 != 0 && j % 2 == 0 && j2 % 2 == 0) {
            j /= 2;
            j2 /= 2;
        }
        s(i);
        int i5 = 0;
        while (true) {
            int i6 = this.l;
            if (i5 >= i6 - 1) {
                w(i6 - 1);
                return;
            }
            while (true) {
                i2 = this.m;
                long j3 = ((long) (i2 + 1)) * j;
                i3 = this.n;
                if (j3 <= ((long) i3) * j2) {
                    break;
                }
                this.i.d(1);
                this.i.i(i5, j2, j);
                this.n++;
                this.k++;
            }
            int i7 = i2 + 1;
            this.m = i7;
            if (i7 == j2) {
                this.m = 0;
                fw3.s(((long) i3) == j);
                this.n = 0;
            }
            i5++;
        }
    }

    public final void j(double d) {
        int iY;
        int i = this.j;
        if (i < this.h) {
            return;
        }
        int i2 = 0;
        do {
            if (this.o > 0) {
                iY = k(i2);
            } else {
                int iM = m(i2);
                iY = d > 1.0d ? iM + y(i2, d, iM) : r(i2, d, iM);
            }
            i2 += iY;
        } while (this.h + i2 <= i);
        x(i2);
    }

    public final int k(int i) {
        int iMin = Math.min(this.h, this.o);
        l(i, iMin);
        this.o -= iMin;
        return iMin;
    }

    public final void l(int i, int i2) {
        this.i.d(i2);
        Object objK = this.i.k();
        int i3 = i * this.b;
        Object objL = this.i.l();
        int i4 = this.k;
        int i5 = this.b;
        System.arraycopy(objK, i3, objL, i4 * i5, i5 * i2);
        this.k += i2;
    }

    public final int m(int i) {
        int iH;
        int i2 = this.a;
        int i3 = i2 > 4000 ? i2 / AMapException.CODE_AMAP_SHARE_LICENSE_IS_EXPIRED : 1;
        if (this.b == 1 && i3 == 1) {
            iH = this.i.c(i, this.f, this.g);
        } else {
            this.i.b(i, i3);
            int iH2 = this.i.h(0, this.f / i3, this.g / i3);
            if (i3 != 1) {
                int i4 = iH2 * i3;
                int i5 = i3 * 4;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.f;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.g;
                if (i7 > i9) {
                    i7 = i9;
                }
                int i10 = this.b;
                yj4$b yj4_b = this.i;
                if (i10 == 1) {
                    iH = yj4_b.c(i, i6, i7);
                } else {
                    yj4_b.b(i, 1);
                    iH = this.i.h(0, i6, i7);
                }
            } else {
                iH = iH2;
            }
        }
        int i11 = this.i.e() ? this.p : iH;
        this.i.j();
        this.p = iH;
        return i11;
    }

    public void n() {
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0.0d;
        this.i.flush();
    }

    public void o(ByteBuffer byteBuffer) {
        fw3.s(this.k >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.b * this.i.p()), this.k);
        this.i.q(byteBuffer, iMin);
        this.k -= iMin;
        System.arraycopy(this.i.l(), iMin * this.b, this.i.l(), 0, this.k * this.b);
    }

    public int p() {
        fw3.s(this.k >= 0);
        return this.k * this.b * this.i.p();
    }

    public int q() {
        return this.j * this.b * this.i.p();
    }

    public final int r(int i, double d, int i2) {
        int iRound;
        double d2 = this.q;
        if (d < 0.5d) {
            double d3 = ((((double) i2) * d) / (1.0d - d)) + d2;
            iRound = (int) Math.round(d3);
            this.q = d3 - ((double) iRound);
        } else {
            double d4 = ((((double) i2) * ((2.0d * d) - 1.0d)) / (1.0d - d)) + d2;
            int iRound2 = (int) Math.round(d4);
            this.o = iRound2;
            this.q = d4 - ((double) iRound2);
            iRound = i2;
        }
        int i3 = i2 + iRound;
        this.i.d(i3);
        Object objK = this.i.k();
        int i4 = this.b * i;
        Object objL = this.i.l();
        int i5 = this.k;
        int i6 = this.b;
        System.arraycopy(objK, i4, objL, i5 * i6, i6 * i2);
        this.i.f(iRound, this.b, this.k + i2, i + i2, i);
        this.k += i3;
        return iRound;
    }

    public final void s(int i) {
        int i2 = this.k - i;
        this.i.o(i2);
        Object objL = this.i.l();
        int i3 = this.b * i;
        Object objM = this.i.m();
        int i4 = this.l;
        int i5 = this.b;
        System.arraycopy(objL, i3, objM, i4 * i5, i5 * i2);
        this.k = i;
        this.l += i2;
    }

    public final void t() {
        int i = this.k;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        float f3 = this.e * f2;
        if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
            j(d);
        } else {
            l(0, this.j);
            this.j = 0;
        }
        if (f3 != 1.0f) {
            i(f3, i);
        }
    }

    public void u() {
        int i = this.j;
        float f = this.c;
        float f2 = this.d;
        double d = f / f2;
        double d2 = this.e * f2;
        int i2 = this.o;
        int i3 = this.k + ((int) ((((((((double) (i - i2)) / d) + ((double) i2)) + this.q) + ((double) this.l)) / d2) + 0.5d));
        this.q = 0.0d;
        this.i.g((this.h * 2) + i);
        this.i.a(i * this.b, this.h * 2);
        this.j += this.h * 2;
        t();
        if (this.k > i3) {
            this.k = Math.max(i3, 0);
        }
        this.j = 0;
        this.o = 0;
        this.l = 0;
    }

    public void v(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iP = iRemaining / (this.b * this.i.p());
        this.i.g(iP);
        this.i.n(byteBuffer, iRemaining);
        this.j += iP;
        t();
    }

    public final void w(int i) {
        if (i == 0) {
            return;
        }
        System.arraycopy(this.i.m(), this.b * i, this.i.m(), 0, (this.l - i) * this.b);
        this.l -= i;
    }

    public final void x(int i) {
        int i2 = this.j - i;
        System.arraycopy(this.i.k(), i * this.b, this.i.k(), 0, this.b * i2);
        this.j = i2;
    }

    public final int y(int i, double d, int i2) {
        int i3;
        double d2 = this.q;
        if (d >= 2.0d) {
            double d3 = (((double) i2) / (d - 1.0d)) + d2;
            int iRound = (int) Math.round(d3);
            this.q = d3 - ((double) iRound);
            i3 = iRound;
        } else {
            double d4 = ((((double) i2) * (2.0d - d)) / (d - 1.0d)) + d2;
            int iRound2 = (int) Math.round(d4);
            this.o = iRound2;
            this.q = d4 - ((double) iRound2);
            i3 = i2;
        }
        this.i.d(i3);
        this.i.f(i3, this.b, this.k, i, i + i2);
        this.k += i3;
        return i3;
    }
}
