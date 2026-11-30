package defpackage;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hb4 {
    public final c9 a;
    public final int b;
    public final op3 c;
    public hb4$a d;
    public hb4$a e;
    public hb4$a f;
    public long g;

    public hb4(c9 c9Var) {
        this.a = c9Var;
        int iE = c9Var.e();
        this.b = iE;
        this.c = new op3(32);
        hb4$a hb4_a = new hb4$a(0L, iE);
        this.d = hb4_a;
        this.e = hb4_a;
        this.f = hb4_a;
    }

    public static hb4$a c(hb4$a hb4_a, long j) {
        while (j >= hb4_a.b) {
            hb4_a = hb4_a.d;
        }
        return hb4_a;
    }

    public static hb4$a h(hb4$a hb4_a, long j, ByteBuffer byteBuffer, int i) {
        hb4$a hb4_aC = c(hb4_a, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (hb4_aC.b - j));
            byteBuffer.put(hb4_aC.c.a, hb4_aC.e(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == hb4_aC.b) {
                hb4_aC = hb4_aC.d;
            }
        }
        return hb4_aC;
    }

    public static hb4$a i(hb4$a hb4_a, long j, byte[] bArr, int i) {
        hb4$a hb4_aC = c(hb4_a, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (hb4_aC.b - j));
            System.arraycopy(hb4_aC.c.a, hb4_aC.e(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == hb4_aC.b) {
                hb4_aC = hb4_aC.d;
            }
        }
        return hb4_aC;
    }

    public static hb4$a j(hb4$a hb4_a, ip0 ip0Var, jb4$b jb4_b, op3 op3Var) {
        long j = jb4_b.b;
        int iY = 1;
        op3Var.b0(1);
        hb4$a hb4_aI = i(hb4_a, j, op3Var.f(), 1);
        long j2 = j + 1;
        byte b = op3Var.f()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        ul0 ul0Var = ip0Var.c;
        byte[] bArr = ul0Var.a;
        if (bArr == null) {
            ul0Var.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        hb4$a hb4_aI2 = i(hb4_aI, j2, ul0Var.a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            op3Var.b0(2);
            hb4_aI2 = i(hb4_aI2, j3, op3Var.f(), 2);
            j3 += 2;
            iY = op3Var.Y();
        }
        int i2 = iY;
        int[] iArr = ul0Var.d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = ul0Var.e;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            op3Var.b0(i3);
            hb4_aI2 = i(hb4_aI2, j3, op3Var.f(), i3);
            j3 += (long) i3;
            op3Var.f0(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = op3Var.Y();
                iArr4[i4] = op3Var.U();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = jb4_b.a - ((int) (j3 - jb4_b.b));
        }
        g25$a g25_a = (g25$a) f85.h(jb4_b.c);
        ul0Var.c(i2, iArr2, iArr4, g25_a.b, ul0Var.a, g25_a.a, g25_a.c, g25_a.d);
        long j4 = jb4_b.b;
        int i5 = (int) (j3 - j4);
        jb4_b.b = j4 + ((long) i5);
        jb4_b.a -= i5;
        return hb4_aI2;
    }

    public static hb4$a k(hb4$a hb4_a, ip0 ip0Var, jb4$b jb4_b, op3 op3Var) {
        if (ip0Var.w()) {
            hb4_a = j(hb4_a, ip0Var, jb4_b, op3Var);
        }
        if (!ip0Var.h()) {
            ip0Var.u(jb4_b.a);
            return h(hb4_a, jb4_b.b, ip0Var.d, jb4_b.a);
        }
        op3Var.b0(4);
        hb4$a hb4_aI = i(hb4_a, jb4_b.b, op3Var.f(), 4);
        int iU = op3Var.U();
        jb4_b.b += 4;
        jb4_b.a -= 4;
        ip0Var.u(iU);
        hb4$a hb4_aH = h(hb4_aI, jb4_b.b, ip0Var.d, iU);
        jb4_b.b += (long) iU;
        int i = jb4_b.a - iU;
        jb4_b.a = i;
        ip0Var.y(i);
        return h(hb4_aH, jb4_b.b, ip0Var.g, jb4_b.a);
    }

    public final void a(hb4$a hb4_a) {
        if (hb4_a.c == null) {
            return;
        }
        this.a.a(hb4_a);
        hb4_a.b();
    }

    public void b(long j) {
        hb4$a hb4_a;
        if (j == -1) {
            return;
        }
        while (true) {
            hb4_a = this.d;
            if (j < hb4_a.b) {
                break;
            }
            this.a.c(hb4_a.c);
            this.d = this.d.b();
        }
        if (this.e.a < hb4_a.a) {
            this.e = hb4_a;
        }
    }

    public long d() {
        return this.g;
    }

    public void e(ip0 ip0Var, jb4$b jb4_b) {
        k(this.e, ip0Var, jb4_b, this.c);
    }

    public final void f(int i) {
        long j = this.g + ((long) i);
        this.g = j;
        hb4$a hb4_a = this.f;
        if (j == hb4_a.b) {
            this.f = hb4_a.d;
        }
    }

    public final int g(int i) {
        hb4$a hb4_a = this.f;
        if (hb4_a.c == null) {
            hb4_a.c(this.a.b(), new hb4$a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }

    public void l(ip0 ip0Var, jb4$b jb4_b) {
        this.e = k(this.e, ip0Var, jb4_b, this.c);
    }

    public void m() {
        a(this.d);
        this.d.d(0L, this.b);
        hb4$a hb4_a = this.d;
        this.e = hb4_a;
        this.f = hb4_a;
        this.g = 0L;
        this.a.d();
    }

    public void n() {
        this.e = this.d;
    }

    public int o(ln0 ln0Var, int i, boolean z) throws EOFException {
        int iG = g(i);
        hb4$a hb4_a = this.f;
        int i2 = ln0Var.read(hb4_a.c.a, hb4_a.e(this.g), iG);
        if (i2 != -1) {
            f(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        xk5.a();
        return 0;
    }

    public void p(op3 op3Var, int i) {
        while (i > 0) {
            int iG = g(i);
            hb4$a hb4_a = this.f;
            op3Var.u(hb4_a.c.a, hb4_a.e(this.g), iG);
            i -= iG;
            f(iG);
        }
    }
}
