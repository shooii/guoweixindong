package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wk3 implements nd1 {
    public static final sd1 d = new vk3();
    public pd1 a;
    public fn4 b;
    public boolean c;

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new wk3()};
    }

    public static op3 h(op3 op3Var) {
        op3Var.f0(0);
        return op3Var;
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        fn4 fn4Var = this.b;
        if (fn4Var != null) {
            fn4Var.m(j, j2);
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        fw3.n(this.a);
        if (this.b == null) {
            if (!i(od1Var)) {
                throw rp3.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            od1Var.g();
        }
        if (!this.c) {
            g25 g25VarQ = this.a.q(0, 1);
            this.a.m();
            this.b.d(this.a, g25VarQ);
            this.c = true;
        }
        return this.b.g(od1Var, xv3Var);
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        try {
            return i(od1Var);
        } catch (rp3 unused) {
            return false;
        }
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.a = pd1Var;
    }

    public final boolean i(od1 od1Var) {
        zk3 zk3Var = new zk3();
        if (zk3Var.a(od1Var, true) && (zk3Var.b & 2) == 2) {
            int iMin = Math.min(zk3Var.i, 8);
            op3 op3Var = new op3(iMin);
            od1Var.o(op3Var.f(), 0, iMin);
            if (jq1.p(h(op3Var))) {
                this.b = new jq1();
            } else if (he5.r(h(op3Var))) {
                this.b = new he5();
            } else if (sn3.o(h(op3Var))) {
                this.b = new sn3();
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
