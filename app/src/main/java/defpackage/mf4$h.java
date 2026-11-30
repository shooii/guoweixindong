package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mf4$h extends mf4$a {
    public final zt4 j = new zt4();
    public boolean k = true;
    public StringBuilder l = new StringBuilder();
    public boolean m = false;
    public List n = new ArrayList();

    public static /* synthetic */ void a(mf4$h mf4_h, mf4 mf4Var, mf4$g mf4_g) {
        Iterator it = mf4_h.n.iterator();
        while (it.hasNext()) {
            ((mf4$d) it.next()).a(mf4Var, mf4_g);
        }
    }

    public void b(mf4 mf4Var) {
        o70 o70VarK = mf4Var.k();
        if (o70VarK.k() != -1) {
            this.m = true;
            this.b.t(mf4.f(o70VarK.k(), this.b.m()));
        }
        g(o70VarK.e());
        h(o70VarK.h());
        i(o70VarK.l());
        this.b.b(mf4Var.k().j());
        this.c.addAll(mf4Var.c());
        this.d.addAll(mf4Var.l());
        this.b.a(mf4Var.j());
        this.e.addAll(mf4Var.n());
        if (mf4Var.d() != null) {
            this.n.add(mf4Var.d());
        }
        if (mf4Var.h() != null) {
            this.g = mf4Var.h();
        }
        this.a.addAll(mf4Var.i());
        this.b.l().addAll(o70VarK.i());
        if (!e().containsAll(this.b.l())) {
            wn2.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.k = false;
            this.l.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        if (mf4Var.m() != this.h && mf4Var.m() != 0 && this.h != 0) {
            wn2.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.k = false;
            this.l.append("Invalid configuration due to that two non-default session types are set");
        } else if (mf4Var.m() != 0) {
            this.h = mf4Var.m();
        }
        if (mf4.a(mf4Var) != null) {
            if (this.i == mf4.a(mf4Var) || this.i == null) {
                this.i = mf4.a(mf4Var);
            } else {
                wn2.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.k = false;
                this.l.append("Invalid configuration due to that two different postview output configs are set");
            }
        }
        this.b.e(o70VarK.g());
    }

    public mf4 c() {
        if (!this.k) {
            xm5.a("Unsupported session configuration combination");
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a);
        this.j.c(arrayList);
        if (this.h == 1) {
            new u02().e(arrayList, this.b);
        }
        return new mf4(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.h(), !this.n.isEmpty() ? new kf4(this) : null, this.g, this.h, this.i);
    }

    public String d() {
        return !this.m ? "Template is not set" : this.l.toString();
    }

    public final List e() {
        ArrayList arrayList = new ArrayList();
        for (mf4$f mf4_f : this.a) {
            arrayList.add(mf4_f.f());
            Iterator it = mf4_f.e().iterator();
            while (it.hasNext()) {
                arrayList.add((zw0) it.next());
            }
        }
        return arrayList;
    }

    public boolean f() {
        return this.m && this.k;
    }

    public final void g(Range range) {
        Range range2 = nn4.a;
        if (range.equals(range2)) {
            return;
        }
        boolean zEquals = this.b.k().equals(range2);
        o70$a o70_a = this.b;
        if (zEquals) {
            o70_a.o(range);
            return;
        }
        if (o70_a.k().equals(range)) {
            return;
        }
        this.k = false;
        String str = "Different ExpectedFrameRateRange values; current = " + this.b.k() + ", new = " + range;
        wn2.c("ValidatingBuilder", str);
        this.l.append(str);
    }

    public final void h(int i) {
        if (i != 0) {
            this.b.s(i);
        }
    }

    public final void i(int i) {
        if (i != 0) {
            this.b.v(i);
        }
    }
}
