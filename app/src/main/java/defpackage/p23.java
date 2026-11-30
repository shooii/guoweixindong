package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p23 implements x61 {
    public final op3 a;
    public final q23$a b;
    public final String c;
    public final int d;
    public final String e;
    public g25 f;
    public String g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public p23(String str, int i, String str2) {
        this.h = 0;
        op3 op3Var = new op3(4);
        this.a = op3Var;
        op3Var.f()[0] = -1;
        this.b = new q23$a();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        fw3.n(this.f);
        while (op3Var.a() > 0) {
            int i = this.h;
            if (i == 0) {
                b(op3Var);
            } else if (i == 1) {
                h(op3Var);
            } else {
                if (i != 2) {
                    mq5.a();
                    return;
                }
                g(op3Var);
            }
        }
    }

    public final void b(op3 op3Var) {
        byte[] bArrF = op3Var.f();
        int iJ = op3Var.j();
        for (int iG = op3Var.g(); iG < iJ; iG++) {
            byte b = bArrF[iG];
            boolean z = (b & Command.INFO_MAX_PACKET_SIZE) == 255;
            boolean z2 = this.k && (b & 224) == 224;
            this.k = z;
            if (z2) {
                op3Var.f0(iG + 1);
                this.k = false;
                this.a.f()[1] = bArrF[iG];
                this.i = 2;
                this.h = 1;
                return;
            }
        }
        op3Var.f0(iJ);
    }

    @Override // defpackage.x61
    public void c() {
        this.h = 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.g = i45_d.b();
        this.f = pd1Var.q(i45_d.c(), 1);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.n = j;
    }

    public final void g(op3 op3Var) {
        int iMin = Math.min(op3Var.a(), this.m - this.i);
        this.f.a(op3Var, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < this.m) {
            return;
        }
        fw3.s(this.n != -9223372036854775807L);
        this.f.b(this.n, 1, this.m, 0, null);
        this.n += this.l;
        this.i = 0;
        this.h = 0;
    }

    public final void h(op3 op3Var) {
        int iMin = Math.min(op3Var.a(), 4 - this.i);
        op3Var.u(this.a.f(), this.i, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < 4) {
            return;
        }
        this.a.f0(0);
        if (!this.b.a(this.a.z())) {
            this.i = 0;
            this.h = 1;
            return;
        }
        q23$a q23_a = this.b;
        this.m = q23_a.c;
        if (!this.j) {
            this.l = (((long) q23_a.g) * 1000000) / ((long) q23_a.d);
            this.f.g(new zr1$b().j0(this.g).W(this.e).y0(this.b.b).o0(4096).T(this.b.e).z0(this.b.d).n0(this.c).w0(this.d).P());
            this.j = true;
        }
        this.a.f0(0);
        this.f.a(this.a, 4);
        this.h = 2;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }

    public p23(String str) {
        this(null, 0, str);
    }
}
