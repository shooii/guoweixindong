package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bq4 extends jp0 implements wp4 {
    public wp4 e;
    public long f;

    @Override // defpackage.wp4
    public int a(long j) {
        return ((wp4) fw3.n(this.e)).a(j - this.f);
    }

    @Override // defpackage.wp4
    public List b(long j) {
        return ((wp4) fw3.n(this.e)).b(j - this.f);
    }

    @Override // defpackage.wp4
    public long c(int i) {
        return ((wp4) fw3.n(this.e)).c(i) + this.f;
    }

    @Override // defpackage.wp4
    public int d() {
        return ((wp4) fw3.n(this.e)).d();
    }

    @Override // defpackage.jp0, defpackage.zt
    public void f() {
        super.f();
        this.e = null;
    }

    public void u(long j, wp4 wp4Var, long j2) {
        this.b = j;
        this.e = wp4Var;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f = j;
    }
}
