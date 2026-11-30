package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t1 implements nd1 {
    public static final sd1 d = new s1();
    public final u1 a = new u1("audio/ac4");
    public final op3 b = new op3(16384);
    public boolean c;

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new t1()};
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        int i = od1Var.read(this.b.f(), 0, 16384);
        if (i == -1) {
            return -1;
        }
        this.b.f0(0);
        this.b.e0(i);
        if (!this.c) {
            this.a.f(0L, 4);
            this.c = true;
        }
        this.a.a(this.b);
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        op3 op3Var = new op3(10);
        int i = 0;
        while (true) {
            od1Var.o(op3Var.f(), 0, 10);
            op3Var.f0(0);
            if (op3Var.T() != 4801587) {
                break;
            }
            op3Var.g0(3);
            int iP = op3Var.P();
            i += iP + 10;
            od1Var.k(iP);
        }
        od1Var.g();
        od1Var.k(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            od1Var.o(op3Var.f(), 0, 7);
            op3Var.f0(0);
            int iY = op3Var.Y();
            if (iY == 44096 || iY == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iH = v1.h(op3Var.f(), iY);
                if (iH == -1) {
                    return false;
                }
                od1Var.k(iH - 7);
            } else {
                od1Var.g();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                od1Var.k(i3);
                i2 = 0;
            }
        }
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.a.e(pd1Var, new i45$d(0, 1));
        pd1Var.m();
        pd1Var.j(new xd4$b(-9223372036854775807L));
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
