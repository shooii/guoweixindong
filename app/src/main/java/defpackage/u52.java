package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u52 implements x61 {
    public final String a;
    public g25 c;
    public boolean d;
    public int f;
    public int g;
    public final op3 b = new op3(10);
    public long e = -9223372036854775807L;

    public u52(String str) {
        this.a = str;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        fw3.n(this.c);
        if (this.d) {
            int iA = op3Var.a();
            int i = this.g;
            if (i < 10) {
                int iMin = Math.min(iA, 10 - i);
                System.arraycopy(op3Var.f(), op3Var.g(), this.b.f(), this.g, iMin);
                if (this.g + iMin == 10) {
                    this.b.f0(0);
                    if (73 != this.b.Q() || 68 != this.b.Q() || 51 != this.b.Q()) {
                        nn2.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.d = false;
                        return;
                    } else {
                        this.b.g0(3);
                        this.f = this.b.P() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f - this.g);
            this.c.a(op3Var, iMin2);
            this.g += iMin2;
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.d = false;
        this.e = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
        int i;
        fw3.n(this.c);
        if (this.d && (i = this.f) != 0 && this.g == i) {
            fw3.s(this.e != -9223372036854775807L);
            this.c.b(this.e, 1, this.f, 0, null);
            this.d = false;
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 5);
        this.c = g25VarQ;
        g25VarQ.g(new zr1$b().j0(i45_d.b()).W(this.a).y0("application/id3").P());
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.e = j;
        this.f = 0;
        this.g = 0;
    }
}
