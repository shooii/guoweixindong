package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s3 implements x61 {
    public static final byte[] x = {73, 68, Command.COMMAND_MULTIPOINT};
    public final boolean a;
    public final np3 b;
    public final op3 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public g25 h;
    public g25 i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public long s;
    public int t;
    public long u;
    public g25 v;
    public long w;

    public s3(boolean z, String str, int i, String str2) {
        this.b = new np3(new byte[7]);
        this.c = new op3(Arrays.copyOf(x, 10));
        this.o = -1;
        this.p = -1;
        this.s = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
        s();
    }

    private boolean i(op3 op3Var, byte[] bArr, int i) {
        int iMin = Math.min(op3Var.a(), i - this.k);
        op3Var.u(bArr, this.k, iMin);
        int i2 = this.k + iMin;
        this.k = i2;
        return i2 == i;
    }

    public static boolean m(int i) {
        return (i & 65526) == 65520;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        b();
        while (op3Var.a() > 0) {
            int i = this.j;
            if (i == 0) {
                j(op3Var);
            } else if (i == 1) {
                g(op3Var);
            } else if (i != 2) {
                if (i == 3) {
                    if (i(op3Var, this.b.a, this.m ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i != 4) {
                        mq5.a();
                        return;
                    }
                    p(op3Var);
                }
            } else if (i(op3Var, this.c.f(), 10)) {
                o();
            }
        }
    }

    public final void b() {
        fw3.n(this.h);
        f85.h(this.v);
        f85.h(this.i);
    }

    @Override // defpackage.x61
    public void c() {
        this.u = -9223372036854775807L;
        q();
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.g = i45_d.b();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 1);
        this.h = g25VarQ;
        this.v = g25VarQ;
        if (!this.a) {
            this.i = new c21();
            return;
        }
        i45_d.a();
        g25 g25VarQ2 = pd1Var.q(i45_d.c(), 5);
        this.i = g25VarQ2;
        g25VarQ2.g(new zr1$b().j0(i45_d.b()).W(this.f).y0("application/id3").P());
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.u = j;
    }

    public final void g(op3 op3Var) {
        if (op3Var.a() == 0) {
            return;
        }
        this.b.a[0] = op3Var.f()[op3Var.g()];
        this.b.p(2);
        int iH = this.b.h(4);
        int i = this.p;
        if (i != -1 && iH != i) {
            q();
            return;
        }
        if (!this.n) {
            this.n = true;
            this.o = this.q;
            this.p = iH;
        }
        t();
    }

    public final boolean h(op3 op3Var, int i) {
        op3Var.f0(i + 1);
        if (!w(op3Var, this.b.a, 1)) {
            return false;
        }
        this.b.p(4);
        int iH = this.b.h(1);
        int i2 = this.o;
        if (i2 != -1 && iH != i2) {
            return false;
        }
        if (this.p != -1) {
            if (!w(op3Var, this.b.a, 1)) {
                return true;
            }
            this.b.p(2);
            if (this.b.h(4) != this.p) {
                return false;
            }
            op3Var.f0(i + 2);
        }
        if (!w(op3Var, this.b.a, 4)) {
            return true;
        }
        this.b.p(14);
        int iH2 = this.b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrF = op3Var.f();
        int iJ = op3Var.j();
        int i3 = i + iH2;
        if (i3 >= iJ) {
            return true;
        }
        byte b = bArrF[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == iJ) {
                return true;
            }
            return l((byte) -1, bArrF[i4]) && ((bArrF[i4] & 8) >> 3) == iH;
        }
        if (b != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iJ) {
            return true;
        }
        if (bArrF[i5] != 68) {
            return false;
        }
        int i6 = i3 + 2;
        return i6 == iJ || bArrF[i6] == 51;
    }

    public final void j(op3 op3Var) {
        byte[] bArrF = op3Var.f();
        int iG = op3Var.g();
        int iJ = op3Var.j();
        while (iG < iJ) {
            int i = iG + 1;
            byte b = bArrF[iG];
            int i2 = b & Command.INFO_MAX_PACKET_SIZE;
            if (this.l == 512 && l((byte) -1, (byte) i2) && (this.n || h(op3Var, iG - 1))) {
                this.q = (b & 8) >> 3;
                this.m = (b & 1) == 0;
                if (this.n) {
                    t();
                } else {
                    r();
                }
                op3Var.f0(i);
                return;
            }
            int i3 = this.l;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.l = 768;
            } else if (i4 == 511) {
                this.l = 512;
            } else if (i4 == 836) {
                this.l = DataUtil.SIZE_1K;
            } else if (i4 == 1075) {
                u();
                op3Var.f0(i);
                return;
            } else if (i3 != 256) {
                this.l = 256;
            }
            iG = i;
        }
        op3Var.f0(iG);
    }

    public long k() {
        return this.s;
    }

    public final boolean l(byte b, byte b2) {
        return m(((b & Command.INFO_MAX_PACKET_SIZE) << 8) | (b2 & Command.INFO_MAX_PACKET_SIZE));
    }

    public final void n() {
        this.b.p(0);
        boolean z = this.r;
        np3 np3Var = this.b;
        if (z) {
            np3Var.r(10);
        } else {
            int i = 2;
            int iH = np3Var.h(2) + 1;
            if (iH != 2) {
                nn2.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i = iH;
            }
            this.b.r(5);
            byte[] bArrA = c0.a(i, this.p, this.b.h(3));
            c0$b c0_bE = c0.e(bArrA);
            zr1 zr1VarP = new zr1$b().j0(this.g).W(this.f).y0("audio/mp4a-latm").U(c0_bE.c).T(c0_bE.b).z0(c0_bE.a).k0(Collections.singletonList(bArrA)).n0(this.d).w0(this.e).P();
            this.s = 1024000000 / ((long) zr1VarP.H);
            this.h.g(zr1VarP);
            this.r = true;
        }
        this.b.r(4);
        int iH2 = this.b.h(13);
        int i2 = iH2 - 7;
        if (this.m) {
            i2 = iH2 - 9;
        }
        v(this.h, this.s, 0, i2);
    }

    public final void o() {
        this.i.a(this.c, 10);
        this.c.f0(6);
        v(this.i, 0L, 10, this.c.P() + 10);
    }

    public final void p(op3 op3Var) {
        int iMin = Math.min(op3Var.a(), this.t - this.k);
        this.v.a(op3Var, iMin);
        int i = this.k + iMin;
        this.k = i;
        if (i == this.t) {
            fw3.s(this.u != -9223372036854775807L);
            this.v.b(this.u, 1, this.t, 0, null);
            this.u += this.w;
            s();
        }
    }

    public final void q() {
        this.n = false;
        s();
    }

    public final void r() {
        this.j = 1;
        this.k = 0;
    }

    public final void s() {
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    public final void t() {
        this.j = 3;
        this.k = 0;
    }

    public final void u() {
        this.j = 2;
        this.k = x.length;
        this.t = 0;
        this.c.f0(0);
    }

    public final void v(g25 g25Var, long j, int i, int i2) {
        this.j = 4;
        this.k = i;
        this.v = g25Var;
        this.w = j;
        this.t = i2;
    }

    public final boolean w(op3 op3Var, byte[] bArr, int i) {
        if (op3Var.a() < i) {
            return false;
        }
        op3Var.u(bArr, 0, i);
        return true;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }

    public s3(boolean z, String str) {
        this(z, null, 0, str);
    }
}
