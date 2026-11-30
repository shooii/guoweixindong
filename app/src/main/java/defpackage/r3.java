package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r3 implements nd1 {
    public static final sd1 m = new q3();
    public final int a;
    public final s3 b;
    public final op3 c;
    public final op3 d;
    public final np3 e;
    public pd1 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public r3(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new s3(true, "audio/mp4a-latm");
        this.c = new op3(2048);
        this.i = -1;
        this.h = -1L;
        op3 op3Var = new op3(10);
        this.d = op3Var;
        this.e = new np3(op3Var.f());
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new r3()};
    }

    private static int i(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private xd4 j(long j, boolean z) {
        return new qi0(j, this.h, i(this.i, this.b.k()), this.i, z);
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        fw3.n(this.f);
        long jC = od1Var.c();
        int i = this.a;
        if ((i & 2) != 0 || ((i & 1) != 0 && jC != -1)) {
            h(od1Var);
        }
        int i2 = od1Var.read(this.c.f(), 0, 2048);
        boolean z = i2 == -1;
        k(jC, z);
        if (z) {
            return -1;
        }
        this.c.f0(0);
        this.c.e0(i2);
        if (!this.k) {
            this.b.f(this.g, 4);
            this.k = true;
        }
        this.b.a(this.c);
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        int iL = l(od1Var);
        int i = iL;
        int i2 = 0;
        int i3 = 0;
        do {
            od1Var.o(this.d.f(), 0, 2);
            this.d.f0(0);
            if (s3.m(this.d.Y())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                od1Var.o(this.d.f(), 0, 4);
                this.e.p(14);
                int iH = this.e.h(13);
                if (iH <= 6) {
                    i++;
                    od1Var.g();
                    od1Var.k(i);
                } else {
                    od1Var.k(iH - 6);
                    i3 += iH;
                }
            } else {
                i++;
                od1Var.g();
                od1Var.k(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iL < 8192);
        return false;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.f = pd1Var;
        this.b.e(pd1Var, new i45$d(0, 1));
        pd1Var.m();
    }

    public final void h(od1 od1Var) throws rp3 {
        if (this.j) {
            return;
        }
        this.i = -1;
        od1Var.g();
        long j = 0;
        if (od1Var.getPosition() == 0) {
            l(od1Var);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (od1Var.e(this.d.f(), 0, 2, true)) {
                    this.d.f0(0);
                    if (!s3.m(this.d.Y())) {
                        break;
                    }
                    if (od1Var.e(this.d.f(), 0, 4, true)) {
                        this.e.p(14);
                        int iH = this.e.h(13);
                        if (iH <= 6) {
                            this.j = true;
                            throw rp3.createForMalformedContainer("Malformed ADTS stream", null);
                        }
                        j += (long) iH;
                        i2++;
                        if (i2 != 1000 && od1Var.n(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        od1Var.g();
        if (i > 0) {
            this.i = (int) (j / ((long) i));
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    public final void k(long j, boolean z) {
        if (this.l) {
            return;
        }
        boolean z2 = (this.a & 1) != 0 && this.i > 0;
        if (z2 && this.b.k() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.b.k() == -9223372036854775807L) {
            this.f.j(new xd4$b(-9223372036854775807L));
        } else {
            this.f.j(j(j, (this.a & 2) != 0));
        }
        this.l = true;
    }

    public final int l(od1 od1Var) {
        int i = 0;
        while (true) {
            od1Var.o(this.d.f(), 0, 10);
            this.d.f0(0);
            if (this.d.T() != 4801587) {
                break;
            }
            this.d.g0(3);
            int iP = this.d.P();
            i += iP + 10;
            od1Var.k(iP);
        }
        od1Var.g();
        od1Var.k(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public r3() {
        this(0);
    }
}
