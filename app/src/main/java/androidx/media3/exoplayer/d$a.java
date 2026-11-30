package androidx.media3.exoplayer;

import defpackage.b9;
import defpackage.c9;
import defpackage.c9$a;
import defpackage.dv3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d$a implements c9 {
    public final HashMap a = new HashMap();
    public dv3 b;
    public final /* synthetic */ d c;

    public d$a(d dVar, dv3 dv3Var) {
        this.c = dVar;
        this.b = dv3Var;
    }

    @Override // defpackage.c9
    public synchronized void a(c9$a c9_a) {
        d.k(this.c).a(c9_a);
        while (c9_a != null) {
            f(c9_a.a());
            c9_a = c9_a.next();
        }
    }

    @Override // defpackage.c9
    public synchronized b9 b() {
        b9 b9VarB;
        b9VarB = d.k(this.c).b();
        this.a.put(b9VarB, this.b);
        d$b d_b = (d$b) d.l(this.c).get(this.b);
        if (d_b != null) {
            d_b.c();
        }
        return b9VarB;
    }

    @Override // defpackage.c9
    public synchronized void c(b9 b9Var) {
        d.k(this.c).c(b9Var);
        f(b9Var);
    }

    @Override // defpackage.c9
    public synchronized void d() {
        d.k(this.c).d();
    }

    @Override // defpackage.c9
    public synchronized int e() {
        return d.k(this.c).e();
    }

    public final void f(b9 b9Var) {
        d$b d_b = (d$b) d.l(this.c).get((dv3) fw3.n((dv3) this.a.remove(b9Var)));
        if (d_b != null) {
            d_b.a();
        }
    }
}
