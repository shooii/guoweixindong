package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class jq {
    public final jq$a a;
    public final jq$f b;
    public jq$c c;
    public final int d;

    public jq(jq$d jq_d, jq$f jq_f, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.b = jq_f;
        this.d = i;
        this.a = new jq$a(jq_d, j, j2, j3, j4, j5, j6);
    }

    public jq$c a(long j) {
        return new jq$c(j, this.a.n(j), jq$a.i(this.a), jq$a.j(this.a), jq$a.k(this.a), jq$a.l(this.a), jq$a.m(this.a));
    }

    public final xd4 b() {
        return this.a;
    }

    public int c(od1 od1Var, xv3 xv3Var) {
        while (true) {
            jq$c jq_c = (jq$c) fw3.n(this.c);
            long jB = jq$c.b(jq_c);
            long jC = jq$c.c(jq_c);
            long jD = jq$c.d(jq_c);
            if (jC - jB <= this.d) {
                e(false, jB);
                return g(od1Var, jB, xv3Var);
            }
            if (!i(od1Var, jD)) {
                return g(od1Var, jD, xv3Var);
            }
            od1Var.g();
            jq$e jq_eA = this.b.a(od1Var, jq$c.e(jq_c));
            int iA = jq$e.a(jq_eA);
            if (iA == -3) {
                e(false, jD);
                return g(od1Var, jD, xv3Var);
            }
            if (iA == -2) {
                jq$c.g(jq_c, jq$e.b(jq_eA), jq$e.c(jq_eA));
            } else {
                if (iA != -1) {
                    if (iA != 0) {
                        uk5.a("Invalid case");
                        return 0;
                    }
                    i(od1Var, jq$e.c(jq_eA));
                    e(true, jq$e.c(jq_eA));
                    return g(od1Var, jq$e.c(jq_eA), xv3Var);
                }
                jq$c.f(jq_c, jq$e.b(jq_eA), jq$e.c(jq_eA));
            }
        }
    }

    public final boolean d() {
        return this.c != null;
    }

    public final void e(boolean z, long j) {
        this.c = null;
        this.b.b();
        f(z, j);
    }

    public final int g(od1 od1Var, long j, xv3 xv3Var) {
        if (j == od1Var.getPosition()) {
            return 0;
        }
        xv3Var.a = j;
        return 1;
    }

    public final void h(long j) {
        jq$c jq_c = this.c;
        if (jq_c == null || jq$c.a(jq_c) != j) {
            this.c = a(j);
        }
    }

    public final boolean i(od1 od1Var, long j) {
        long position = j - od1Var.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        od1Var.m((int) position);
        return true;
    }

    public void f(boolean z, long j) {
    }
}
