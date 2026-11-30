package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hz1 implements x61 {
    public final fe4 a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public long h;
    public String j;
    public g25 k;
    public hz1$b l;
    public boolean m;
    public boolean o;
    public final boolean[] i = new boolean[3];
    public final n33 e = new n33(7, 128);
    public final n33 f = new n33(8, 128);
    public final n33 g = new n33(6, 128);
    public long n = -9223372036854775807L;
    public final op3 p = new op3();

    public hz1(fe4 fe4Var, boolean z, boolean z2, String str) {
        this.a = fe4Var;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    private void b() {
        fw3.n(this.k);
        f85.h(this.l);
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        int i;
        b();
        int iG = op3Var.g();
        int iJ = op3Var.j();
        byte[] bArrF = op3Var.f();
        this.h += (long) op3Var.a();
        this.k.a(op3Var, op3Var.a());
        while (true) {
            int iE = o33.e(bArrF, iG, iJ, this.i);
            if (iE == iJ) {
                h(bArrF, iG, iJ);
                return;
            }
            int iK = o33.k(bArrF, iE);
            if (iE <= 0 || bArrF[iE - 1] != 0) {
                i = 3;
            } else {
                iE--;
                i = 4;
            }
            int i2 = iE;
            int i3 = i;
            int i4 = i2 - iG;
            if (i4 > 0) {
                h(bArrF, iG, i2);
            }
            int i5 = iJ - i2;
            long j = this.h - ((long) i5);
            g(j, i5, i4 < 0 ? -i4 : 0, this.n);
            i(j, iK, this.n);
            iG = i2 + i3;
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.h = 0L;
        this.o = false;
        this.n = -9223372036854775807L;
        o33.c(this.i);
        this.e.d();
        this.f.d();
        this.g.d();
        this.a.b();
        hz1$b hz1_b = this.l;
        if (hz1_b != null) {
            hz1_b.g();
        }
    }

    @Override // defpackage.x61
    public void d(boolean z) {
        b();
        if (z) {
            this.a.e();
            g(this.h, 0, 0, this.n);
            i(this.h, 9, this.n);
            g(this.h, 0, 0, this.n);
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.j = i45_d.b();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 2);
        this.k = g25VarQ;
        this.l = new hz1$b(g25VarQ, this.b, this.c);
        this.a.d(pd1Var, i45_d);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.n = j;
        this.o |= (i & 2) != 0;
    }

    public final void g(long j, int i, int i2, long j2) {
        if (!this.m || this.l.c()) {
            this.e.b(i2);
            this.f.b(i2);
            boolean z = this.m;
            n33 n33Var = this.e;
            if (z) {
                if (n33Var.c()) {
                    n33 n33Var2 = this.e;
                    o33$m o33_mD = o33.D(n33Var2.d, 3, n33Var2.e);
                    this.a.f(o33_mD.t);
                    this.l.f(o33_mD);
                    this.e.d();
                } else if (this.f.c()) {
                    n33 n33Var3 = this.f;
                    this.l.e(o33.B(n33Var3.d, 3, n33Var3.e));
                    this.f.d();
                }
            } else if (n33Var.c() && this.f.c()) {
                ArrayList arrayList = new ArrayList();
                n33 n33Var4 = this.e;
                arrayList.add(Arrays.copyOf(n33Var4.d, n33Var4.e));
                n33 n33Var5 = this.f;
                arrayList.add(Arrays.copyOf(n33Var5.d, n33Var5.e));
                n33 n33Var6 = this.e;
                o33$m o33_mD2 = o33.D(n33Var6.d, 3, n33Var6.e);
                n33 n33Var7 = this.f;
                o33$l o33_lB = o33.B(n33Var7.d, 3, n33Var7.e);
                this.k.g(new zr1$b().j0(this.j).W(this.d).y0("video/avc").U(zc0.g(o33_mD2.a, o33_mD2.b, o33_mD2.c)).D0(o33_mD2.f).h0(o33_mD2.g).V(new rf0$b().d(o33_mD2.q).c(o33_mD2.r).e(o33_mD2.s).g(o33_mD2.i + 8).b(o33_mD2.j + 8).a()).u0(o33_mD2.h).k0(arrayList).p0(o33_mD2.t).P());
                this.m = true;
                this.a.f(o33_mD2.t);
                this.l.f(o33_mD2);
                this.l.e(o33_lB);
                this.e.d();
                this.f.d();
            }
        }
        if (this.g.b(i2)) {
            n33 n33Var8 = this.g;
            this.p.d0(this.g.d, o33.M(n33Var8.d, n33Var8.e));
            this.p.f0(4);
            this.a.c(j2, this.p);
        }
        if (this.l.b(j, i, this.m)) {
            this.o = false;
        }
    }

    public final void h(byte[] bArr, int i, int i2) {
        if (!this.m || this.l.c()) {
            this.e.a(bArr, i, i2);
            this.f.a(bArr, i, i2);
        }
        this.g.a(bArr, i, i2);
        this.l.a(bArr, i, i2);
    }

    public final void i(long j, int i, long j2) {
        if (!this.m || this.l.c()) {
            this.e.e(i);
            this.f.e(i);
        }
        this.g.e(i);
        this.l.i(j, i, j2, this.o);
    }
}
