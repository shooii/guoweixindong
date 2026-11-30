package androidx.media3.exoplayer;

import defpackage.gm4;
import defpackage.it2;
import defpackage.jc0;
import defpackage.zt3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e implements it2 {
    public final gm4 a;
    public final e$a b;
    public p c;
    public it2 d;
    public boolean e = true;
    public boolean f;

    public e(e$a e_a, jc0 jc0Var) {
        this.b = e_a;
        this.a = new gm4(jc0Var);
    }

    public void a(p pVar) {
        if (pVar == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    @Override // defpackage.it2
    public zt3 b() {
        it2 it2Var = this.d;
        return it2Var != null ? it2Var.b() : this.a.b();
    }

    @Override // defpackage.it2
    public void c(zt3 zt3Var) {
        it2 it2Var = this.d;
        if (it2Var != null) {
            it2Var.c(zt3Var);
            zt3Var = this.d.b();
        }
        this.a.c(zt3Var);
    }

    public void d(p pVar) throws g {
        it2 it2Var;
        it2 it2VarQ = pVar.Q();
        if (it2VarQ == null || it2VarQ == (it2Var = this.d)) {
            return;
        }
        if (it2Var != null) {
            throw g.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.d = it2VarQ;
        this.c = pVar;
        it2VarQ.c(this.a.b());
    }

    public void e(long j) {
        this.a.a(j);
    }

    public final boolean f(boolean z) {
        p pVar = this.c;
        if (pVar == null || pVar.d()) {
            return true;
        }
        if (z && this.c.getState() != 2) {
            return true;
        }
        if (this.c.isReady()) {
            return false;
        }
        return z || this.c.j();
    }

    public void g() {
        this.f = true;
        this.a.d();
    }

    @Override // defpackage.it2
    public long h() {
        return this.e ? this.a.h() : ((it2) fw3.n(this.d)).h();
    }

    public void i() {
        this.f = false;
        this.a.e();
    }

    public long j(boolean z) {
        k(z);
        return h();
    }

    public final void k(boolean z) {
        if (f(z)) {
            this.e = true;
            if (this.f) {
                this.a.d();
                return;
            }
            return;
        }
        it2 it2Var = (it2) fw3.n(this.d);
        long jH = it2Var.h();
        if (this.e) {
            if (jH < this.a.h()) {
                this.a.e();
                return;
            } else {
                this.e = false;
                if (this.f) {
                    this.a.d();
                }
            }
        }
        this.a.a(jH);
        zt3 zt3VarB = it2Var.b();
        if (zt3VarB.equals(this.a.b())) {
            return;
        }
        this.a.c(zt3VarB);
        this.b.x(zt3VarB);
    }

    @Override // defpackage.it2
    public boolean u() {
        return this.e ? this.a.u() : ((it2) fw3.n(this.d)).u();
    }
}
