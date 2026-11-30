package androidx.media3.exoplayer;

import defpackage.bs2;
import defpackage.c9;
import defpackage.cs2;
import defpackage.cv2;
import defpackage.cv2$b;
import defpackage.dv3;
import defpackage.eu2;
import defpackage.f85;
import defpackage.h9;
import defpackage.iz4;
import defpackage.kh4;
import defpackage.kh4$a;
import defpackage.kv3;
import defpackage.lv2;
import defpackage.mz1;
import defpackage.nn2;
import defpackage.q0;
import defpackage.s25;
import defpackage.vu2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n {
    public final dv3 a;
    public final n$d e;
    public final h9 h;
    public final mz1 i;
    public boolean k;
    public s25 l;
    public kh4 j = new kh4$a(0);
    public final IdentityHashMap c = new IdentityHashMap();
    public final Map d = new HashMap();
    public final List b = new ArrayList();
    public final HashMap f = new HashMap();
    public final Set g = new HashSet();

    public n(n$d n_d, h9 h9Var, mz1 mz1Var, dv3 dv3Var) {
        this.a = dv3Var;
        this.e = n_d;
        this.h = h9Var;
        this.i = mz1Var;
    }

    public static /* synthetic */ void a(n nVar, cv2 cv2Var, iz4 iz4Var) {
        nVar.e.c();
    }

    public static /* synthetic */ mz1 b(n nVar) {
        return nVar.i;
    }

    public static /* synthetic */ cv2$b c(n$c n_c, cv2$b cv2_b) {
        return n(n_c, cv2_b);
    }

    public static /* synthetic */ int d(n$c n_c, int i) {
        return s(n_c, i);
    }

    public static /* synthetic */ h9 e(n nVar) {
        return nVar.h;
    }

    public static Object m(Object obj) {
        return q0.v(obj);
    }

    public static cv2$b n(n$c n_c, cv2$b cv2_b) {
        for (int i = 0; i < n_c.c.size(); i++) {
            if (((cv2$b) n_c.c.get(i)).d == cv2_b.d) {
                return cv2_b.a(p(n_c, cv2_b.a));
            }
        }
        return null;
    }

    public static Object o(Object obj) {
        return q0.w(obj);
    }

    public static Object p(n$c n_c, Object obj) {
        return q0.y(n_c.b, obj);
    }

    public static int s(n$c n_c, int i) {
        return i + n_c.d;
    }

    public final void A(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            n$c n_c = (n$c) this.b.remove(i3);
            this.d.remove(n_c.b);
            g(i3, -n_c.a.U().p());
            n_c.e = true;
            if (this.k) {
                u(n_c);
            }
        }
    }

    public iz4 B(List list, kh4 kh4Var) {
        A(0, this.b.size());
        return f(this.b.size(), list, kh4Var);
    }

    public iz4 C(kh4 kh4Var) {
        int iR = r();
        if (kh4Var.c() != iR) {
            kh4Var = kh4Var.e().h(0, iR);
        }
        this.j = kh4Var;
        return i();
    }

    public iz4 D(int i, int i2, List list) {
        fw3.d(i >= 0 && i <= i2 && i2 <= r());
        fw3.d(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((n$c) this.b.get(i3)).a.f((eu2) list.get(i3 - i));
        }
        return i();
    }

    public iz4 f(int i, List list, kh4 kh4Var) {
        if (!list.isEmpty()) {
            this.j = kh4Var;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                n$c n_c = (n$c) list.get(i2 - i);
                if (i2 > 0) {
                    n$c n_c2 = (n$c) this.b.get(i2 - 1);
                    n_c.b(n_c2.d + n_c2.a.U().p());
                } else {
                    n_c.b(0);
                }
                g(i2, n_c.a.U().p());
                this.b.add(i2, n_c);
                this.d.put(n_c.b, n_c);
                if (this.k) {
                    w(n_c);
                    if (this.c.isEmpty()) {
                        this.g.add(n_c);
                    } else {
                        j(n_c);
                    }
                }
            }
        }
        return i();
    }

    public final void g(int i, int i2) {
        while (i < this.b.size()) {
            ((n$c) this.b.get(i)).d += i2;
            i++;
        }
    }

    public vu2 h(cv2$b cv2_b, c9 c9Var, long j) {
        Object objO = o(cv2_b.a);
        cv2$b cv2_bA = cv2_b.a(m(cv2_b.a));
        n$c n_c = (n$c) fw3.n((n$c) this.d.get(objO));
        l(n_c);
        n_c.c.add(cv2_bA);
        bs2 bs2VarR = n_c.a.R(cv2_bA, c9Var, j);
        this.c.put(bs2VarR, n_c);
        k();
        return bs2VarR;
    }

    public iz4 i() {
        if (this.b.isEmpty()) {
            return iz4.a;
        }
        int iP = 0;
        for (int i = 0; i < this.b.size(); i++) {
            n$c n_c = (n$c) this.b.get(i);
            n_c.d = iP;
            iP += n_c.a.U().p();
        }
        return new kv3(this.b, this.j);
    }

    public final void j(n$c n_c) {
        n$b n_b = (n$b) this.f.get(n_c);
        if (n_b != null) {
            n_b.a.k(n_b.b);
        }
    }

    public final void k() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            n$c n_c = (n$c) it.next();
            if (n_c.c.isEmpty()) {
                j(n_c);
                it.remove();
            }
        }
    }

    public final void l(n$c n_c) {
        this.g.add(n_c);
        n$b n_b = (n$b) this.f.get(n_c);
        if (n_b != null) {
            n_b.a.g(n_b.b);
        }
    }

    public kh4 q() {
        return this.j;
    }

    public int r() {
        return this.b.size();
    }

    public boolean t() {
        return this.k;
    }

    public final void u(n$c n_c) {
        if (n_c.e && n_c.c.isEmpty()) {
            n$b n_b = (n$b) fw3.n((n$b) this.f.remove(n_c));
            n_b.a.e(n_b.b);
            n_b.a.b(n_b.c);
            n_b.a.c(n_b.c);
            this.g.remove(n_c);
        }
    }

    public void v(s25 s25Var) {
        fw3.s(!this.k);
        this.l = s25Var;
        for (int i = 0; i < this.b.size(); i++) {
            n$c n_c = (n$c) this.b.get(i);
            w(n_c);
            this.g.add(n_c);
        }
        this.k = true;
    }

    public final void w(n$c n_c) {
        cs2 cs2Var = n_c.a;
        lv2 lv2Var = new lv2(this);
        n$a n_a = new n$a(this, n_c);
        this.f.put(n_c, new n$b(cs2Var, lv2Var, n_a));
        cs2Var.a(f85.B(), n_a);
        cs2Var.i(f85.B(), n_a);
        cs2Var.j(lv2Var, this.l, this.a);
    }

    public void x() {
        for (n$b n_b : this.f.values()) {
            try {
                n_b.a.e(n_b.b);
            } catch (RuntimeException e) {
                nn2.d("MediaSourceList", "Failed to release child source.", e);
            }
            n_b.a.b(n_b.c);
            n_b.a.c(n_b.c);
        }
        this.f.clear();
        this.g.clear();
        this.k = false;
    }

    public void y(vu2 vu2Var) {
        n$c n_c = (n$c) fw3.n((n$c) this.c.remove(vu2Var));
        n_c.a.p(vu2Var);
        n_c.c.remove(((bs2) vu2Var).a);
        if (!this.c.isEmpty()) {
            k();
        }
        u(n_c);
    }

    public iz4 z(int i, int i2, kh4 kh4Var) {
        fw3.d(i >= 0 && i <= i2 && i2 <= r());
        this.j = kh4Var;
        A(i, i2);
        return i();
    }
}
