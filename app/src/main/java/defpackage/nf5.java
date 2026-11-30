package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf5 implements nd1 {
    public static final sd1 h = new mf5();
    public pd1 a;
    public g25 b;
    public nf5$b e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new nf5()};
    }

    private void h() {
        fw3.n(this.b);
        f85.h(this.a);
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        nf5$b nf5_b = this.e;
        if (nf5_b != null) {
            nf5_b.b(j2);
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        h();
        int i = this.c;
        if (i == 0) {
            i(od1Var);
            return 0;
        }
        if (i == 1) {
            k(od1Var);
            return 0;
        }
        if (i == 2) {
            j(od1Var);
            return 0;
        }
        if (i == 3) {
            m(od1Var);
            return 0;
        }
        if (i == 4) {
            return l(od1Var);
        }
        mq5.a();
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        return pf5.a(od1Var);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.a = pd1Var;
        this.b = pd1Var.q(0, 1);
        pd1Var.m();
    }

    public final void i(od1 od1Var) throws rp3 {
        fw3.s(od1Var.getPosition() == 0);
        int i = this.f;
        if (i != -1) {
            od1Var.m(i);
            this.c = 4;
        } else {
            if (!pf5.a(od1Var)) {
                throw rp3.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            od1Var.m((int) (od1Var.j() - od1Var.getPosition()));
            this.c = 1;
        }
    }

    public final void j(od1 od1Var) throws rp3 {
        of5 of5VarB = pf5.b(od1Var);
        int i = of5VarB.a;
        if (i == 17) {
            this.e = new nf5$a(this.a, this.b, of5VarB);
        } else if (i == 6) {
            this.e = new nf5$c(this.a, this.b, of5VarB, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.e = new nf5$c(this.a, this.b, of5VarB, "audio/g711-mlaw", -1);
        } else {
            int iA = rf5.a(i, of5VarB.f);
            if (iA == 0) {
                throw rp3.createForUnsupportedContainerFeature("Unsupported WAV format type: " + of5VarB.a);
            }
            this.e = new nf5$c(this.a, this.b, of5VarB, "audio/raw", iA);
        }
        this.c = 3;
    }

    public final void k(od1 od1Var) {
        this.d = pf5.c(od1Var);
        this.c = 2;
    }

    public final int l(od1 od1Var) {
        fw3.s(this.g != -1);
        return ((nf5$b) fw3.n(this.e)).c(od1Var, this.g - od1Var.getPosition()) ? -1 : 0;
    }

    public final void m(od1 od1Var) throws rp3 {
        Pair pairE = pf5.e(od1Var);
        this.f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j = this.d;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.g = ((long) this.f) + jLongValue;
        long jC = od1Var.c();
        if (jC != -1 && this.g > jC) {
            nn2.h("WavExtractor", "Data exceeds input length: " + this.g + ", " + jC);
            this.g = jC;
        }
        ((nf5$b) fw3.n(this.e)).a(this.f, this.g);
        this.c = 4;
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
