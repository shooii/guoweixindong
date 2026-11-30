package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class si4 implements nd1 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public int e;
    public pd1 f;
    public g25 g;

    public si4(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        int i = this.e;
        if (i == 1) {
            h(od1Var);
            return 0;
        }
        if (i == 2) {
            return -1;
        }
        mq5.a();
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        fw3.s((this.a == -1 || this.b == -1) ? false : true);
        op3 op3Var = new op3(this.b);
        od1Var.o(op3Var.f(), 0, this.b);
        return op3Var.Y() == this.a;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.f = pd1Var;
        g(this.c);
    }

    public final void g(String str) {
        g25 g25VarQ = this.f.q(DataUtil.SIZE_1K, 4);
        this.g = g25VarQ;
        g25VarQ.g(new zr1$b().W(str).y0(str).P());
        this.f.m();
        this.f.j(new ti4(-9223372036854775807L));
        this.e = 1;
    }

    public final void h(od1 od1Var) {
        int iD = ((g25) fw3.n(this.g)).d(od1Var, DataUtil.SIZE_1K, true);
        if (iD != -1) {
            this.d += iD;
            return;
        }
        this.e = 2;
        this.g.b(0L, 1, this.d, 0, null);
        this.d = 0;
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
