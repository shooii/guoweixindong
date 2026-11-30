package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q1 implements x61 {
    public final np3 a;
    public final op3 b;
    public final String c;
    public final int d;
    public final String e;
    public String f;
    public g25 g;
    public int h;
    public int i;
    public boolean j;
    public long k;
    public zr1 l;
    public int m;
    public long n;

    public q1(String str, int i, String str2) {
        np3 np3Var = new np3(new byte[128]);
        this.a = np3Var;
        this.b = new op3(np3Var.a);
        this.h = 0;
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        fw3.n(this.g);
        while (op3Var.a() > 0) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(op3Var.a(), this.m - this.i);
                        this.g.a(op3Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.m) {
                            fw3.s(this.n != -9223372036854775807L);
                            this.g.b(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                } else if (b(op3Var, this.b.f(), 128)) {
                    g();
                    this.b.f0(0);
                    this.g.a(this.b, 128);
                    this.h = 2;
                }
            } else if (h(op3Var)) {
                this.h = 1;
                this.b.f()[0] = Command.INFO_AUTO_ANSWER;
                this.b.f()[1] = 119;
                this.i = 2;
            }
        }
    }

    public final boolean b(op3 op3Var, byte[] bArr, int i) {
        int iMin = Math.min(op3Var.a(), i - this.i);
        op3Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    @Override // defpackage.x61
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.f = i45_d.b();
        this.g = pd1Var.q(i45_d.c(), 1);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.n = j;
    }

    public final void g() {
        this.a.p(0);
        r1$b r1_bF = r1.f(this.a);
        zr1 zr1Var = this.l;
        if (zr1Var == null || r1_bF.d != zr1Var.G || r1_bF.c != zr1Var.H || !Objects.equals(r1_bF.a, zr1Var.o)) {
            zr1$b zr1_bT0 = new zr1$b().j0(this.f).W(this.e).y0(r1_bF.a).T(r1_bF.d).z0(r1_bF.c).n0(this.c).w0(this.d).t0(r1_bF.g);
            if ("audio/ac3".equals(r1_bF.a)) {
                zr1_bT0.S(r1_bF.g);
            }
            zr1 zr1VarP = zr1_bT0.P();
            this.l = zr1VarP;
            this.g.g(zr1VarP);
        }
        this.m = r1_bF.e;
        this.k = (((long) r1_bF.f) * 1000000) / ((long) this.l.H);
    }

    public final boolean h(op3 op3Var) {
        while (true) {
            if (op3Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = op3Var.Q();
                if (iQ == 119) {
                    this.j = false;
                    return true;
                }
                this.j = iQ == 11;
            } else {
                this.j = op3Var.Q() == 11;
            }
        }
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }

    public q1(String str) {
        this(null, 0, str);
    }
}
