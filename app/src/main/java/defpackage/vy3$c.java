package defpackage;

import android.net.Uri;
import com.google.common.collect.r;
import java.io.InterruptedIOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vy3$c implements sm2$e, m52$a {
    public final Uri b;
    public final rm4 c;
    public final qy3 d;
    public final pd1 e;
    public final ai0 f;
    public volatile boolean h;
    public long j;
    public g25 l;
    public boolean m;
    public final /* synthetic */ vy3 n;
    public final xv3 g = new xv3();
    public boolean i = true;
    public final long a = om2.b();
    public un0 k = i(0, null);

    public vy3$c(vy3 vy3Var, Uri uri, pn0 pn0Var, qy3 qy3Var, pd1 pd1Var, ai0 ai0Var) {
        this.n = vy3Var;
        this.b = uri;
        this.c = new rm4(pn0Var);
        this.d = qy3Var;
        this.e = pd1Var;
        this.f = ai0Var;
    }

    public static /* synthetic */ rm4 d(vy3$c vy3_c) {
        return vy3_c.c;
    }

    public static /* synthetic */ long e(vy3$c vy3_c) {
        return vy3_c.a;
    }

    public static /* synthetic */ un0 f(vy3$c vy3_c) {
        return vy3_c.k;
    }

    public static /* synthetic */ long g(vy3$c vy3_c) {
        return vy3_c.j;
    }

    public static /* synthetic */ void h(vy3$c vy3_c, long j, long j2) {
        vy3_c.j(j, j2);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005d */
    @Override // defpackage.sm2$e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        int iE = 0;
        String str = null;
        while (iE == 0 && !this.h) {
            long j = this.g.a;
            un0 un0VarI = i(j, str);
            this.k = un0VarI;
            long jA = this.c.a(un0VarI);
            if (this.h) {
                if (iE != 1 && this.d.d() != -1) {
                    this.g.a = this.d.d();
                }
                tn0.a(this.c);
                return;
            }
            List list = (List) this.c.f().get("ETag");
            str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
            if (jA != -1) {
                jA += j;
                vy3.H(this.n);
            }
            long j2 = jA;
            vy3.J(this.n, o52.d(this.c.f()));
            ln0 m52Var = this.c;
            if (vy3.I(this.n) != null && vy3.I(this.n).f != -1) {
                m52Var = new m52(this.c, vy3.I(this.n).f, this);
                g25 g25VarQ = this.n.Q();
                this.l = g25VarQ;
                g25VarQ.g(vy3.K());
            }
            this.d.c(m52Var, this.b, this.c.f(), j, j2, this.e);
            if (vy3.I(this.n) != null) {
                this.d.b();
            }
            if (this.i) {
                this.d.a(j, this.j);
                this.i = false;
            }
            while (iE == 0 && !this.h) {
                try {
                    this.f.a();
                    iE = this.d.e(this.g);
                    long jD = this.d.d();
                    if (jD > vy3.A(this.n) + j) {
                        this.f.d();
                        vy3.C(this.n).post(vy3.B(this.n));
                        j = jD;
                    }
                } catch (InterruptedException unused) {
                    throw new InterruptedIOException();
                }
            }
            if (iE == 1) {
                iE = 0;
            } else if (this.d.d() != -1) {
                this.g.a = this.d.d();
            }
            tn0.a(this.c);
        }
    }

    @Override // defpackage.m52$a
    public void b(op3 op3Var) {
        long jMax = !this.m ? this.j : Math.max(vy3.D(this.n, true), this.j);
        int iA = op3Var.a();
        g25 g25Var = (g25) fw3.n(this.l);
        g25Var.a(op3Var, iA);
        g25Var.b(jMax, 1, iA, 0, null);
        this.m = true;
    }

    @Override // defpackage.sm2$e
    public void c() {
        this.h = true;
    }

    public final un0 i(long j, String str) {
        r rVarE = vy3.E();
        if (str != null && !str.startsWith("W/")) {
            rVarE = r.builder().k(rVarE).h("If-Range", str).c();
        }
        return new un0$b().i(this.b).h(j).f(vy3.F(this.n)).b(6).e(rVarE).a();
    }

    public final void j(long j, long j2) {
        this.g.a = j;
        this.j = j2;
        this.i = true;
        this.m = false;
    }
}
