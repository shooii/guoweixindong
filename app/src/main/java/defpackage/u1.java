package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u1 implements x61 {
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
    public boolean k;
    public long l;
    public zr1 m;
    public int n;
    public long o;

    public u1(String str, int i, String str2) {
        np3 np3Var = new np3(new byte[16]);
        this.a = np3Var;
        this.b = new op3(np3Var.a);
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    private boolean b(op3 op3Var, byte[] bArr, int i) {
        int iMin = Math.min(op3Var.a(), i - this.i);
        op3Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void g() {
        this.a.p(0);
        v1$c v1_cG = v1.g(this.a);
        zr1 zr1Var = this.m;
        if (zr1Var == null || v1_cG.c != zr1Var.G || v1_cG.b != zr1Var.H || !"audio/ac4".equals(zr1Var.o)) {
            zr1 zr1VarP = new zr1$b().j0(this.f).W(this.e).y0("audio/ac4").T(v1_cG.c).z0(v1_cG.b).n0(this.c).w0(this.d).P();
            this.m = zr1VarP;
            this.g.g(zr1VarP);
        }
        this.n = v1_cG.d;
        this.l = (((long) v1_cG.e) * 1000000) / ((long) this.m.H);
    }

    private boolean h(op3 op3Var) {
        while (true) {
            if (op3Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = op3Var.Q();
                this.j = iQ == 172;
                if (iQ == 64 || iQ == 65) {
                    this.k = iQ == 65;
                    return true;
                }
            } else {
                this.j = op3Var.Q() == 172;
            }
        }
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        fw3.n(this.g);
        while (op3Var.a() > 0) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(op3Var.a(), this.n - this.i);
                        this.g.a(op3Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.n) {
                            fw3.s(this.o != -9223372036854775807L);
                            this.g.b(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.h = 0;
                        }
                    }
                } else if (b(op3Var, this.b.f(), 16)) {
                    g();
                    this.b.f0(0);
                    this.g.a(this.b, 16);
                    this.h = 2;
                }
            } else if (h(op3Var)) {
                this.h = 1;
                this.b.f()[0] = -84;
                this.b.f()[1] = (byte) (this.k ? 65 : 64);
                this.i = 2;
            }
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.f = i45_d.b();
        this.g = pd1Var.q(i45_d.c(), 1);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.o = j;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }

    public u1(String str) {
        this(null, 0, str);
    }
}
