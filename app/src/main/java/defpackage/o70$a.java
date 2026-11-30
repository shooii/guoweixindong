package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o70$a {
    public final Set a;
    public d33 b;
    public int c;
    public boolean d;
    public List e;
    public boolean f;
    public j33 g;
    public f30 h;

    public o70$a(o70 o70Var) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = g33.h0();
        this.c = -1;
        this.d = false;
        this.e = new ArrayList();
        this.f = false;
        this.g = j33.g();
        hashSet.addAll(o70Var.a);
        this.b = g33.i0(o70Var.b);
        this.c = o70Var.c;
        this.e.addAll(o70Var.c());
        this.f = o70Var.m();
        this.g = j33.h(o70Var.j());
        this.d = o70Var.d;
    }

    public static o70$a i(j75 j75Var) {
        o70$b o70_bG = j75Var.G(null);
        if (o70_bG == null) {
            ik5.a("Implementation is missing option unpacker for ", j75Var.r(j75Var.toString()));
            return null;
        }
        o70$a o70_a = new o70$a();
        o70_bG.a(j75Var, o70_a);
        return o70_a;
    }

    public static o70$a j(o70 o70Var) {
        return new o70$a(o70Var);
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c((u20) it.next());
        }
    }

    public void b(pv4 pv4Var) {
        this.g.f(pv4Var);
    }

    public void c(u20 u20Var) {
        if (this.e.contains(u20Var)) {
            return;
        }
        this.e.add(u20Var);
    }

    public void d(bi0$a bi0_a, Object obj) {
        this.b.I(bi0_a, obj);
    }

    public void e(bi0 bi0Var) {
        for (bi0$a bi0_a : bi0Var.c()) {
            this.b.b(bi0_a, null);
            this.b.W(bi0_a, bi0Var.f(bi0_a), bi0Var.d(bi0_a));
        }
    }

    public void f(zw0 zw0Var) {
        this.a.add(zw0Var);
    }

    public void g(String str, Object obj) {
        this.g.i(str, obj);
    }

    public o70 h() {
        return new o70(new ArrayList(this.a), ln3.g0(this.b), this.c, this.d, new ArrayList(this.e), this.f, pv4.c(this.g), this.h);
    }

    public Range k() {
        return (Range) this.b.b(o70.a(), nn4.a);
    }

    public Set l() {
        return this.a;
    }

    public int m() {
        return this.c;
    }

    public void n(f30 f30Var) {
        this.h = f30Var;
    }

    public void o(Range range) {
        d(o70.a(), range);
    }

    public void p(int i) {
        this.g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i));
    }

    public void q(bi0 bi0Var) {
        this.b = g33.i0(bi0Var);
    }

    public void r(boolean z) {
        this.d = z;
    }

    public void s(int i) {
        if (i != 0) {
            d(j75.K, Integer.valueOf(i));
        }
    }

    public void t(int i) {
        this.c = i;
    }

    public void u(boolean z) {
        this.f = z;
    }

    public void v(int i) {
        if (i != 0) {
            d(j75.L, Integer.valueOf(i));
        }
    }

    public o70$a() {
        this.a = new HashSet();
        this.b = g33.h0();
        this.c = -1;
        this.d = false;
        this.e = new ArrayList();
        this.f = false;
        this.g = j33.g();
    }
}
