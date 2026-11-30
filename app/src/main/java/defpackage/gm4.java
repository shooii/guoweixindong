package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gm4 implements it2 {
    public final jc0 a;
    public boolean b;
    public long c;
    public long d;
    public zt3 e = zt3.d;

    public gm4(jc0 jc0Var) {
        this.a = jc0Var;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.d();
        }
    }

    @Override // defpackage.it2
    public zt3 b() {
        return this.e;
    }

    @Override // defpackage.it2
    public void c(zt3 zt3Var) {
        if (this.b) {
            a(h());
        }
        this.e = zt3Var;
    }

    public void d() {
        if (this.b) {
            return;
        }
        this.d = this.a.d();
        this.b = true;
    }

    public void e() {
        if (this.b) {
            a(h());
            this.b = false;
        }
    }

    @Override // defpackage.it2
    public long h() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jD = this.a.d() - this.d;
        zt3 zt3Var = this.e;
        return j + (zt3Var.a == 1.0f ? f85.O0(jD) : zt3Var.a(jD));
    }
}
