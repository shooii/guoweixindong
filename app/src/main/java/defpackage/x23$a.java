package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x23$a implements hn0, hn0$a {
    public final List a;
    public final rv3 b;
    public int c;
    public mx3 d;
    public hn0$a e;
    public List f;
    public boolean g;

    public x23$a(List list, rv3 rv3Var) {
        this.b = rv3Var;
        cw3.c(list);
        this.a = list;
        this.c = 0;
    }

    @Override // defpackage.hn0
    public Class a() {
        return ((hn0) this.a.get(0)).a();
    }

    @Override // defpackage.hn0
    public void b() {
        List list = this.f;
        if (list != null) {
            this.b.a(list);
        }
        this.f = null;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).b();
        }
    }

    @Override // defpackage.hn0$a
    public void c(Exception exc) {
        ((List) cw3.d(this.f)).add(exc);
        g();
    }

    @Override // defpackage.hn0
    public void cancel() {
        this.g = true;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).cancel();
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        this.d = mx3Var;
        this.e = hn0_a;
        this.f = (List) this.b.acquire();
        ((hn0) this.a.get(this.c)).d(mx3Var, this);
        if (this.g) {
            cancel();
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return ((hn0) this.a.get(0)).e();
    }

    @Override // defpackage.hn0$a
    public void f(Object obj) {
        if (obj != null) {
            this.e.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.g) {
            return;
        }
        if (this.c < this.a.size() - 1) {
            this.c++;
            d(this.d, this.e);
        } else {
            cw3.d(this.f);
            this.e.c(new yx1("Fetch failed", new ArrayList(this.f)));
        }
    }
}
