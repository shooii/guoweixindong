package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wd4 implements i45 {
    public final vd4 a;
    public final op3 b = new op3(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public wd4(vd4 vd4Var) {
        this.a = vd4Var;
    }

    @Override // defpackage.i45
    public void a(op3 op3Var, int i) {
        int iG;
        boolean z = (i & 1) != 0;
        if (z) {
            iG = op3Var.g() + op3Var.Q();
        } else {
            iG = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            op3Var.f0(iG);
            this.d = 0;
        }
        while (op3Var.a() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iQ = op3Var.Q();
                    op3Var.f0(op3Var.g() - 1);
                    if (iQ == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(op3Var.a(), 3 - this.d);
                op3Var.u(this.b.f(), this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.b.f0(0);
                    this.b.e0(3);
                    this.b.g0(1);
                    int iQ2 = this.b.Q();
                    int iQ3 = this.b.Q();
                    this.e = (iQ2 & 128) != 0;
                    this.c = (((iQ2 & 15) << 8) | iQ3) + 3;
                    int iB = this.b.b();
                    int i4 = this.c;
                    if (iB < i4) {
                        this.b.d(Math.min(4098, Math.max(i4, this.b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(op3Var.a(), this.c - this.d);
                op3Var.u(this.b.f(), this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 == i6) {
                    boolean z2 = this.e;
                    op3 op3Var2 = this.b;
                    if (!z2) {
                        op3Var2.e0(i6);
                    } else {
                        if (f85.w(op3Var2.f(), 0, this.c, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.e0(this.c - 4);
                    }
                    this.b.f0(0);
                    this.a.a(this.b);
                    this.d = 0;
                } else {
                    continue;
                }
            }
        }
    }

    @Override // defpackage.i45
    public void b(pz4 pz4Var, pd1 pd1Var, i45$d i45_d) {
        this.a.b(pz4Var, pd1Var, i45_d);
        this.f = true;
    }

    @Override // defpackage.i45
    public void c() {
        this.f = true;
    }
}
