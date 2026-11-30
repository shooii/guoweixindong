package defpackage;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g9 implements nd1 {
    public static final sd1 s = new f9();
    public static final int[] t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] v = f85.s0("#!AMR\n");
    public static final byte[] w = f85.s0("#!AMR-WB\n");
    public final byte[] a;
    public final int b;
    public final g25 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public pd1 l;
    public g25 m;
    public g25 n;
    public xd4 o;
    public boolean p;
    public long q;
    public boolean r;

    public g9(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        c21 c21Var = new c21();
        this.c = c21Var;
        this.n = c21Var;
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new g9()};
    }

    public static int i(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    public static boolean r(od1 od1Var, byte[] bArr) {
        od1Var.g();
        byte[] bArr2 = new byte[bArr.length];
        od1Var.o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        xd4 xd4Var = this.o;
        if (!(xd4Var instanceof y82)) {
            if (j == 0 || !(xd4Var instanceof qi0)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((qi0) xd4Var).j(j);
                return;
            }
        }
        long jF = ((y82) xd4Var).f(j);
        this.k = jF;
        if (m(jF, this.q)) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        h();
        if (od1Var.getPosition() == 0 && !t(od1Var)) {
            throw rp3.createForMalformedContainer("Could not find AMR header.", null);
        }
        p();
        int iU = u(od1Var);
        q(od1Var.c(), iU);
        if (iU == -1) {
            xd4 xd4Var = this.o;
            if (xd4Var instanceof y82) {
                long j = this.k + this.e;
                ((y82) xd4Var).k(j);
                this.l.j(this.o);
                this.m.e(j);
            }
        }
        return iU;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        return t(od1Var);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.l = pd1Var;
        g25 g25VarQ = pd1Var.q(0, 1);
        this.m = g25VarQ;
        this.n = g25VarQ;
        pd1Var.m();
    }

    public final void h() {
        fw3.n(this.m);
        f85.h(this.l);
    }

    public final xd4 j(long j, boolean z) {
        return new qi0(j, this.h, i(this.i, 20000L), this.i, z);
    }

    public final int k(int i) throws rp3 {
        boolean zN = n(i);
        boolean z = this.d;
        if (zN) {
            return z ? u[i] : t[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(z ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw rp3.createForMalformedContainer(sb.toString(), null);
    }

    public final boolean l(int i) {
        if (this.d) {
            return false;
        }
        return i < 12 || i > 14;
    }

    public final boolean m(long j, long j2) {
        return Math.abs(j2 - j) < 20000;
    }

    public final boolean n(int i) {
        if (i < 0 || i > 15) {
            return false;
        }
        return o(i) || l(i);
    }

    public final boolean o(int i) {
        if (this.d) {
            return i < 10 || i > 13;
        }
        return false;
    }

    public final void p() {
        if (this.r) {
            return;
        }
        this.r = true;
        boolean z = this.d;
        String str = z ? "audio/amr-wb" : "audio/amr";
        this.m.g(new zr1$b().W(str).y0(z ? "audio/amr-wb" : "audio/3gpp").o0(z ? u[8] : t[7]).T(1).z0(z ? 16000 : 8000).P());
    }

    public final void q(long j, int i) {
        int i2;
        if (this.o != null) {
            return;
        }
        int i3 = this.b;
        if ((i3 & 4) != 0) {
            this.o = new y82(new long[]{this.h}, new long[]{0}, -9223372036854775807L);
        } else if ((i3 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
            this.o = new xd4$b(-9223372036854775807L);
        } else if (this.j >= 20 || i == -1) {
            xd4 xd4VarJ = j(j, (i3 & 2) != 0);
            this.o = xd4VarJ;
            this.m.e(xd4VarJ.h());
        }
        xd4 xd4Var = this.o;
        if (xd4Var != null) {
            this.l.j(xd4Var);
        }
    }

    public final int s(od1 od1Var) throws rp3 {
        od1Var.g();
        od1Var.o(this.a, 0, 1);
        byte b = this.a[0];
        if ((b & 131) <= 0) {
            return k((b >> 3) & 15);
        }
        throw rp3.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean t(od1 od1Var) {
        byte[] bArr = v;
        if (r(od1Var, bArr)) {
            this.d = false;
            od1Var.m(bArr.length);
            return true;
        }
        byte[] bArr2 = w;
        if (!r(od1Var, bArr2)) {
            return false;
        }
        this.d = true;
        od1Var.m(bArr2.length);
        return true;
    }

    public final int u(od1 od1Var) throws rp3 {
        if (this.g == 0) {
            try {
                int iS = s(od1Var);
                this.f = iS;
                this.g = iS;
                int i = this.i;
                if (i == -1) {
                    this.h = od1Var.getPosition();
                    iS = this.f;
                    this.i = iS;
                    i = iS;
                }
                if (i == iS) {
                    this.j++;
                }
                xd4 xd4Var = this.o;
                if (xd4Var instanceof y82) {
                    y82 y82Var = (y82) xd4Var;
                    long j = this.k + this.e + 20000;
                    long position = od1Var.getPosition() + ((long) this.f);
                    if (!y82Var.j(j, 100000L)) {
                        y82Var.i(j, position);
                    }
                    if (this.p && m(j, this.q)) {
                        this.p = false;
                        this.n = this.m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iD = this.n.d(od1Var, this.g, true);
        if (iD == -1) {
            return -1;
        }
        int i2 = this.g - iD;
        this.g = i2;
        if (i2 > 0) {
            return 0;
        }
        this.n.b(this.k + this.e, 1, this.f, 0, null);
        this.e += 20000;
        return 0;
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public g9() {
        this(0);
    }
}
