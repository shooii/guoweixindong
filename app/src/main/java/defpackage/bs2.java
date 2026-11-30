package defpackage;

import androidx.media3.exoplayer.k;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bs2 implements vu2, vu2$a {
    public final cv2$b a;
    public final long b;
    public final c9 c;
    public cv2 d;
    public vu2 e;
    public vu2$a f;
    public long g = -9223372036854775807L;

    public bs2(cv2$b cv2_b, c9 c9Var, long j) {
        this.a = cv2_b;
        this.c = c9Var;
        this.b = j;
    }

    public void a(cv2$b cv2_b) {
        long jN = n(this.b);
        vu2 vu2VarH = ((cv2) fw3.n(this.d)).h(cv2_b, this.c, jN);
        this.e = vu2VarH;
        if (this.f != null) {
            vu2VarH.o(this, jN);
        }
    }

    @Override // defpackage.vu2
    public boolean b(k kVar) {
        vu2 vu2Var = this.e;
        return vu2Var != null && vu2Var.b(kVar);
    }

    @Override // defpackage.vu2
    public long c(xc1[] xc1VarArr, boolean[] zArr, kb4[] kb4VarArr, boolean[] zArr2, long j) {
        long j2 = this.g;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.g = -9223372036854775807L;
        return ((vu2) f85.h(this.e)).c(xc1VarArr, zArr, kb4VarArr, zArr2, j);
    }

    @Override // defpackage.vu2
    public long d() {
        return ((vu2) f85.h(this.e)).d();
    }

    @Override // defpackage.vu2
    public long e(long j, yd4 yd4Var) {
        return ((vu2) f85.h(this.e)).e(j, yd4Var);
    }

    @Override // defpackage.ke4$a
    public /* bridge */ /* synthetic */ void f(ke4 ke4Var) {
        q((vu2) ke4Var);
    }

    @Override // defpackage.vu2
    public long g(long j) {
        return ((vu2) f85.h(this.e)).g(j);
    }

    @Override // defpackage.vu2
    public boolean h() {
        vu2 vu2Var = this.e;
        return vu2Var != null && vu2Var.h();
    }

    @Override // defpackage.vu2
    public long i() {
        return ((vu2) f85.h(this.e)).i();
    }

    @Override // defpackage.vu2$a
    public void j(vu2 vu2Var) {
        ((vu2$a) f85.h(this.f)).j(this);
    }

    public long k() {
        return this.g;
    }

    @Override // defpackage.vu2
    public void l() {
        vu2 vu2Var = this.e;
        if (vu2Var != null) {
            vu2Var.l();
            return;
        }
        cv2 cv2Var = this.d;
        if (cv2Var != null) {
            cv2Var.l();
        }
    }

    public long m() {
        return this.b;
    }

    public final long n(long j) {
        long j2 = this.g;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // defpackage.vu2
    public void o(vu2$a vu2_a, long j) {
        this.f = vu2_a;
        vu2 vu2Var = this.e;
        if (vu2Var != null) {
            vu2Var.o(this, n(this.b));
        }
    }

    @Override // defpackage.vu2
    public e25 p() {
        return ((vu2) f85.h(this.e)).p();
    }

    public void q(vu2 vu2Var) {
        ((vu2$a) f85.h(this.f)).f(this);
    }

    @Override // defpackage.vu2
    public long r() {
        return ((vu2) f85.h(this.e)).r();
    }

    @Override // defpackage.vu2
    public void s(long j, boolean z) {
        ((vu2) f85.h(this.e)).s(j, z);
    }

    public void t(long j) {
        this.g = j;
    }

    public void u() {
        if (this.e != null) {
            ((cv2) fw3.n(this.d)).p(this.e);
        }
    }

    @Override // defpackage.vu2
    public void v(long j) {
        ((vu2) f85.h(this.e)).v(j);
    }

    public void w(cv2 cv2Var) {
        fw3.s(this.d == null);
        this.d = cv2Var;
    }
}
