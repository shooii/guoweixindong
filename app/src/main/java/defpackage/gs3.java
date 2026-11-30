package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gs3 implements i45 {
    public final x61 a;
    public final np3 b = new np3(new byte[10]);
    public int c = 0;
    public int d;
    public pz4 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public gs3(x61 x61Var) {
        this.a = x61Var;
    }

    @Override // defpackage.i45
    public void a(op3 op3Var, int i) {
        fw3.n(this.e);
        if ((i & 1) != 0) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    nn2.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i2 != 3) {
                        mq5.a();
                        return;
                    }
                    if (this.j != -1) {
                        nn2.h("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.a.d(op3Var.j() == 0);
                }
            }
            h(1);
        }
        while (op3Var.a() > 0) {
            int i3 = this.c;
            if (i3 == 0) {
                op3Var.g0(op3Var.a());
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (e(op3Var, this.b.a, Math.min(10, this.i)) && e(op3Var, null, this.i)) {
                        g();
                        i |= this.k ? 4 : 0;
                        this.a.f(this.l, i);
                        h(3);
                    }
                } else {
                    if (i3 != 3) {
                        mq5.a();
                        return;
                    }
                    int iA = op3Var.a();
                    int i4 = this.j;
                    int i5 = i4 == -1 ? 0 : iA - i4;
                    if (i5 > 0) {
                        iA -= i5;
                        op3Var.e0(op3Var.g() + iA);
                    }
                    this.a.a(op3Var);
                    int i6 = this.j;
                    if (i6 != -1) {
                        int i7 = i6 - iA;
                        this.j = i7;
                        if (i7 == 0) {
                            this.a.d(false);
                            h(1);
                        }
                    }
                }
            } else if (e(op3Var, this.b.a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // defpackage.i45
    public void b(pz4 pz4Var, pd1 pd1Var, i45$d i45_d) {
        this.e = pz4Var;
        this.a.e(pd1Var, i45_d);
    }

    @Override // defpackage.i45
    public void c() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public boolean d(boolean z) {
        return this.c == 3 && this.j == -1 && !(z && (this.a instanceof fz1)) && (!z || f());
    }

    public final boolean e(op3 op3Var, byte[] bArr, int i) {
        int iMin = Math.min(op3Var.a(), i - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            op3Var.g0(iMin);
        } else {
            op3Var.u(bArr, this.d, iMin);
        }
        int i2 = this.d + iMin;
        this.d = i2;
        return i2 == i;
    }

    public final boolean f() {
        this.b.p(0);
        int iH = this.b.h(24);
        if (iH != 1) {
            nn2.h("PesReader", "Unexpected start code prefix: " + iH);
            this.j = -1;
            return false;
        }
        this.b.r(8);
        int iH2 = this.b.h(16);
        this.b.r(5);
        this.k = this.b.g();
        this.b.r(2);
        this.f = this.b.g();
        this.g = this.b.g();
        this.b.r(6);
        int iH3 = this.b.h(8);
        this.i = iH3;
        if (iH2 == 0) {
            this.j = -1;
        } else {
            int i = (iH2 - 3) - iH3;
            this.j = i;
            if (i < 0) {
                nn2.h("PesReader", "Found negative packet payload size: " + this.j);
                this.j = -1;
            }
        }
        return true;
    }

    public final void g() {
        this.b.p(0);
        this.l = -9223372036854775807L;
        if (this.f) {
            this.b.r(4);
            long jH = ((long) this.b.h(3)) << 30;
            this.b.r(1);
            long jH2 = jH | ((long) (this.b.h(15) << 15));
            this.b.r(1);
            long jH3 = jH2 | ((long) this.b.h(15));
            this.b.r(1);
            if (!this.h && this.g) {
                this.b.r(4);
                long jH4 = ((long) this.b.h(3)) << 30;
                this.b.r(1);
                long jH5 = jH4 | ((long) (this.b.h(15) << 15));
                this.b.r(1);
                long jH6 = jH5 | ((long) this.b.h(15));
                this.b.r(1);
                this.e.b(jH6);
                this.h = true;
            }
            this.l = this.e.b(jH3);
        }
    }

    public final void h(int i) {
        this.c = i;
        this.d = 0;
    }
}
