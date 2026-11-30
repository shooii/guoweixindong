package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hj2 implements x61 {
    public final String a;
    public final int b;
    public final String c;
    public final op3 d;
    public final np3 e;
    public g25 f;
    public String g;
    public zr1 h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public long s;
    public int t;
    public long u;
    public int v;
    public String w;

    public hj2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        op3 op3Var = new op3(DataUtil.SIZE_1K);
        this.d = op3Var;
        this.e = new np3(op3Var.f());
        this.m = -9223372036854775807L;
    }

    public static long b(np3 np3Var) {
        return np3Var.h((np3Var.h(2) + 1) * 8);
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) throws rp3 {
        fw3.n(this.f);
        while (op3Var.a() > 0) {
            int i = this.i;
            if (i != 0) {
                if (i == 1) {
                    int iQ = op3Var.Q();
                    if ((iQ & 224) == 224) {
                        this.l = iQ;
                        this.i = 2;
                    } else if (iQ != 86) {
                        this.i = 0;
                    }
                } else if (i == 2) {
                    int iQ2 = ((this.l & (-225)) << 8) | op3Var.Q();
                    this.k = iQ2;
                    if (iQ2 > this.d.f().length) {
                        m(this.k);
                    }
                    this.j = 0;
                    this.i = 3;
                } else {
                    if (i != 3) {
                        mq5.a();
                        return;
                    }
                    int iMin = Math.min(op3Var.a(), this.k - this.j);
                    op3Var.u(this.e.a, this.j, iMin);
                    int i2 = this.j + iMin;
                    this.j = i2;
                    if (i2 == this.k) {
                        this.e.p(0);
                        g(this.e);
                        this.i = 0;
                    }
                }
            } else if (op3Var.Q() == 86) {
                this.i = 1;
            }
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.i = 0;
        this.m = -9223372036854775807L;
        this.n = false;
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.f = pd1Var.q(i45_d.c(), 1);
        this.g = i45_d.b();
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.m = j;
    }

    public final void g(np3 np3Var) throws rp3 {
        if (!np3Var.g()) {
            this.n = true;
            l(np3Var);
        } else if (!this.n) {
            return;
        }
        if (this.o != 0) {
            throw rp3.createForMalformedContainer(null, null);
        }
        if (this.p != 0) {
            throw rp3.createForMalformedContainer(null, null);
        }
        k(np3Var, j(np3Var));
        if (this.r) {
            np3Var.r((int) this.s);
        }
    }

    public final int h(np3 np3Var) throws rp3 {
        int iB = np3Var.b();
        c0$b c0_bD = c0.d(np3Var, true);
        this.w = c0_bD.c;
        this.t = c0_bD.a;
        this.v = c0_bD.b;
        return iB - np3Var.b();
    }

    public final void i(np3 np3Var) {
        int iH = np3Var.h(3);
        this.q = iH;
        if (iH == 0) {
            np3Var.r(8);
            return;
        }
        if (iH == 1) {
            np3Var.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            np3Var.r(6);
        } else if (iH == 6 || iH == 7) {
            np3Var.r(1);
        } else {
            mq5.a();
        }
    }

    public final int j(np3 np3Var) throws rp3 {
        int iH;
        if (this.q != 0) {
            throw rp3.createForMalformedContainer(null, null);
        }
        int i = 0;
        do {
            iH = np3Var.h(8);
            i += iH;
        } while (iH == 255);
        return i;
    }

    public final void k(np3 np3Var, int i) {
        int iE = np3Var.e();
        int i2 = iE & 7;
        op3 op3Var = this.d;
        if (i2 == 0) {
            op3Var.f0(iE >> 3);
        } else {
            np3Var.i(op3Var.f(), 0, i * 8);
            this.d.f0(0);
        }
        this.f.a(this.d, i);
        fw3.s(this.m != -9223372036854775807L);
        this.f.b(this.m, 1, i, 0, null);
        this.m += this.u;
    }

    public final void l(np3 np3Var) throws rp3 {
        boolean zG;
        int iH = np3Var.h(1);
        int iH2 = iH == 1 ? np3Var.h(1) : 0;
        this.o = iH2;
        if (iH2 != 0) {
            throw rp3.createForMalformedContainer(null, null);
        }
        if (iH == 1) {
            b(np3Var);
        }
        if (!np3Var.g()) {
            throw rp3.createForMalformedContainer(null, null);
        }
        this.p = np3Var.h(6);
        int iH3 = np3Var.h(4);
        int iH4 = np3Var.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw rp3.createForMalformedContainer(null, null);
        }
        if (iH == 0) {
            int iE = np3Var.e();
            int iH5 = h(np3Var);
            np3Var.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            np3Var.i(bArr, 0, iH5);
            zr1 zr1VarP = new zr1$b().j0(this.g).W(this.c).y0("audio/mp4a-latm").U(this.w).T(this.v).z0(this.t).k0(Collections.singletonList(bArr)).n0(this.a).w0(this.b).P();
            if (!zr1VarP.equals(this.h)) {
                this.h = zr1VarP;
                this.u = 1024000000 / ((long) zr1VarP.H);
                this.f.g(zr1VarP);
            }
        } else {
            np3Var.r(((int) b(np3Var)) - h(np3Var));
        }
        i(np3Var);
        boolean zG2 = np3Var.g();
        this.r = zG2;
        this.s = 0L;
        if (zG2) {
            if (iH == 1) {
                this.s = b(np3Var);
            } else {
                do {
                    zG = np3Var.g();
                    this.s = (this.s << 8) + ((long) np3Var.h(8));
                } while (zG);
            }
        }
        if (np3Var.g()) {
            np3Var.r(8);
        }
    }

    public final void m(int i) {
        this.d.b0(i);
        this.e.n(this.d.f());
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }
}
