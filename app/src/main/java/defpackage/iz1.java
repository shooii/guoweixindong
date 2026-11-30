package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iz1 implements x61 {
    public final fe4 a;
    public final String b;
    public String c;
    public g25 d;
    public iz1$a e;
    public boolean f;
    public long m;
    public final boolean[] g = new boolean[3];
    public final n33 h = new n33(32, 128);
    public final n33 i = new n33(33, 128);
    public final n33 j = new n33(34, 128);
    public final n33 k = new n33(39, 128);
    public final n33 l = new n33(40, 128);
    public long n = -9223372036854775807L;
    public final op3 o = new op3();

    public iz1(fe4 fe4Var, String str) {
        this.a = fe4Var;
        this.b = str;
    }

    private void b() {
        fw3.n(this.d);
        f85.h(this.e);
    }

    private void g(long j, int i, int i2, long j2) {
        this.e.a(j, i, this.f);
        if (!this.f) {
            this.h.b(i2);
            this.i.b(i2);
            this.j.b(i2);
            if (this.h.c() && this.i.c() && this.j.c()) {
                zr1 zr1VarI = i(this.c, this.h, this.i, this.j, this.b);
                this.d.g(zr1VarI);
                fw3.s(zr1VarI.q != -1);
                this.a.f(zr1VarI.q);
                this.f = true;
            }
        }
        if (this.k.b(i2)) {
            n33 n33Var = this.k;
            this.o.d0(this.k.d, o33.M(n33Var.d, n33Var.e));
            this.o.g0(5);
            this.a.c(j2, this.o);
        }
        if (this.l.b(i2)) {
            n33 n33Var2 = this.l;
            this.o.d0(this.l.d, o33.M(n33Var2.d, n33Var2.e));
            this.o.g0(5);
            this.a.c(j2, this.o);
        }
    }

    private void h(byte[] bArr, int i, int i2) {
        this.e.e(bArr, i, i2);
        if (!this.f) {
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
            this.j.a(bArr, i, i2);
        }
        this.k.a(bArr, i, i2);
        this.l.a(bArr, i, i2);
    }

    public static zr1 i(String str, n33 n33Var, n33 n33Var2, n33 n33Var3, String str2) {
        int i = n33Var.e;
        byte[] bArr = new byte[n33Var2.e + i + n33Var3.e];
        System.arraycopy(n33Var.d, 0, bArr, 0, i);
        System.arraycopy(n33Var2.d, 0, bArr, n33Var.e, n33Var2.e);
        System.arraycopy(n33Var3.d, 0, bArr, n33Var.e + n33Var2.e, n33Var3.e);
        o33$h o33_hV = o33.v(n33Var2.d, 3, n33Var2.e, null);
        o33$c o33_c = o33_hV.c;
        return new zr1$b().j0(str).W(str2).y0("video/hevc").U(o33_c != null ? zc0.i(o33_c.a, o33_c.b, o33_c.c, o33_c.d, o33_c.e, o33_c.f) : null).D0(o33_hV.h).h0(o33_hV.i).b0(o33_hV.j).a0(o33_hV.k).V(new rf0$b().d(o33_hV.n).c(o33_hV.o).e(o33_hV.p).g(o33_hV.e + 8).b(o33_hV.f + 8).a()).u0(o33_hV.l).p0(o33_hV.m).q0(o33_hV.b + 1).k0(Collections.singletonList(bArr)).P();
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        int i;
        b();
        while (op3Var.a() > 0) {
            int iG = op3Var.g();
            int iJ = op3Var.j();
            byte[] bArrF = op3Var.f();
            this.m += (long) op3Var.a();
            this.d.a(op3Var, op3Var.a());
            while (iG < iJ) {
                int iE = o33.e(bArrF, iG, iJ, this.g);
                if (iE == iJ) {
                    h(bArrF, iG, iJ);
                    return;
                }
                int i2 = o33.i(bArrF, iE);
                if (iE <= 0 || bArrF[iE - 1] != 0) {
                    i = 3;
                } else {
                    iE--;
                    i = 4;
                }
                int i3 = iE;
                int i4 = i;
                int i5 = i3 - iG;
                if (i5 > 0) {
                    h(bArrF, iG, i3);
                }
                int i6 = iJ - i3;
                long j = this.m - ((long) i6);
                g(j, i6, i5 < 0 ? -i5 : 0, this.n);
                j(j, i6, i2, this.n);
                iG = i3 + i4;
            }
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.m = 0L;
        this.n = -9223372036854775807L;
        o33.c(this.g);
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        this.l.d();
        this.a.b();
        iz1$a iz1_a = this.e;
        if (iz1_a != null) {
            iz1_a.f();
        }
    }

    @Override // defpackage.x61
    public void d(boolean z) {
        b();
        if (z) {
            this.a.e();
            g(this.m, 0, 0, this.n);
            j(this.m, 0, 48, this.n);
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.c = i45_d.b();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 2);
        this.d = g25VarQ;
        this.e = new iz1$a(g25VarQ);
        this.a.d(pd1Var, i45_d);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.n = j;
    }

    public final void j(long j, int i, int i2, long j2) {
        this.e.g(j, i, i2, j2, this.f);
        if (!this.f) {
            this.h.e(i2);
            this.i.e(i2);
            this.j.e(i2);
        }
        this.k.e(i2);
        this.l.e(i2);
    }
}
