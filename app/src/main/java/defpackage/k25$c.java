package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k25$c {
    public boolean A;
    public p B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public p m;
    public p n;
    public p o;
    public int p;
    public p q;
    public p r;
    public int s;
    public int t;
    public int u;
    public p v;
    public k25$b w;
    public boolean x;
    public p y;
    public int z;

    public k25$c() {
        this.a = Integer.MAX_VALUE;
        this.b = Integer.MAX_VALUE;
        this.c = Integer.MAX_VALUE;
        this.d = Integer.MAX_VALUE;
        this.i = Integer.MAX_VALUE;
        this.j = Integer.MAX_VALUE;
        this.k = true;
        this.l = true;
        this.m = p.of();
        this.n = p.of();
        this.o = p.of();
        this.p = 0;
        this.q = p.of();
        this.r = p.of();
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = p.of();
        this.w = k25$b.d;
        this.x = false;
        this.y = p.of();
        this.z = 0;
        this.A = true;
        this.B = p.of();
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static /* synthetic */ boolean A(k25$c k25_c) {
        return k25_c.A;
    }

    public static /* synthetic */ p B(k25$c k25_c) {
        return k25_c.B;
    }

    public static /* synthetic */ int C(k25$c k25_c) {
        return k25_c.C;
    }

    public static /* synthetic */ boolean D(k25$c k25_c) {
        return k25_c.D;
    }

    public static /* synthetic */ boolean E(k25$c k25_c) {
        return k25_c.E;
    }

    public static /* synthetic */ boolean F(k25$c k25_c) {
        return k25_c.F;
    }

    public static /* synthetic */ boolean G(k25$c k25_c) {
        return k25_c.G;
    }

    public static /* synthetic */ HashMap H(k25$c k25_c) {
        return k25_c.H;
    }

    public static /* synthetic */ HashSet I(k25$c k25_c) {
        return k25_c.I;
    }

    public static p M(String[] strArr) {
        p$a p_aBuilder = p.builder();
        for (String str : (String[]) fw3.n(strArr)) {
            p_aBuilder.j(f85.R0((String) fw3.n(str)));
        }
        return p_aBuilder.n();
    }

    public static /* synthetic */ int a(k25$c k25_c) {
        return k25_c.a;
    }

    public static /* synthetic */ int b(k25$c k25_c) {
        return k25_c.b;
    }

    public static /* synthetic */ int c(k25$c k25_c) {
        return k25_c.c;
    }

    public static /* synthetic */ int d(k25$c k25_c) {
        return k25_c.d;
    }

    public static /* synthetic */ int e(k25$c k25_c) {
        return k25_c.e;
    }

    public static /* synthetic */ int f(k25$c k25_c) {
        return k25_c.f;
    }

    public static /* synthetic */ int g(k25$c k25_c) {
        return k25_c.g;
    }

    public static /* synthetic */ int h(k25$c k25_c) {
        return k25_c.h;
    }

    public static /* synthetic */ int i(k25$c k25_c) {
        return k25_c.i;
    }

    public static /* synthetic */ int j(k25$c k25_c) {
        return k25_c.j;
    }

    public static /* synthetic */ boolean k(k25$c k25_c) {
        return k25_c.k;
    }

    public static /* synthetic */ boolean l(k25$c k25_c) {
        return k25_c.l;
    }

    public static /* synthetic */ p m(k25$c k25_c) {
        return k25_c.m;
    }

    public static /* synthetic */ p n(k25$c k25_c) {
        return k25_c.n;
    }

    public static /* synthetic */ p o(k25$c k25_c) {
        return k25_c.o;
    }

    public static /* synthetic */ int p(k25$c k25_c) {
        return k25_c.p;
    }

    public static /* synthetic */ p q(k25$c k25_c) {
        return k25_c.q;
    }

    public static /* synthetic */ int r(k25$c k25_c) {
        return k25_c.s;
    }

    public static /* synthetic */ int s(k25$c k25_c) {
        return k25_c.t;
    }

    public static /* synthetic */ p t(k25$c k25_c) {
        return k25_c.r;
    }

    public static /* synthetic */ int u(k25$c k25_c) {
        return k25_c.u;
    }

    public static /* synthetic */ p v(k25$c k25_c) {
        return k25_c.v;
    }

    public static /* synthetic */ k25$b w(k25$c k25_c) {
        return k25_c.w;
    }

    public static /* synthetic */ boolean x(k25$c k25_c) {
        return k25_c.x;
    }

    public static /* synthetic */ p y(k25$c k25_c) {
        return k25_c.y;
    }

    public static /* synthetic */ int z(k25$c k25_c) {
        return k25_c.z;
    }

    public k25 J() {
        return new k25(this);
    }

    public k25$c K(int i) {
        Iterator it = this.H.values().iterator();
        while (it.hasNext()) {
            if (((j25) it.next()).a() == i) {
                it.remove();
            }
        }
        return this;
    }

    public final void L(k25 k25Var) {
        this.a = k25Var.a;
        this.b = k25Var.b;
        this.c = k25Var.c;
        this.d = k25Var.d;
        this.e = k25Var.e;
        this.f = k25Var.f;
        this.g = k25Var.g;
        this.h = k25Var.h;
        this.i = k25Var.i;
        this.j = k25Var.j;
        this.k = k25Var.k;
        this.l = k25Var.l;
        this.n = k25Var.n;
        this.m = k25Var.m;
        this.o = k25Var.o;
        this.p = k25Var.p;
        this.q = k25Var.q;
        this.s = k25Var.s;
        this.r = k25Var.r;
        this.t = k25Var.t;
        this.u = k25Var.u;
        this.v = k25Var.v;
        this.w = k25Var.w;
        this.x = k25Var.x;
        this.y = k25Var.y;
        this.z = k25Var.A;
        this.A = k25Var.B;
        this.B = k25Var.z;
        this.C = k25Var.C;
        this.D = k25Var.D;
        this.E = k25Var.E;
        this.F = k25Var.F;
        this.G = k25Var.G;
        this.I = new HashSet((Collection) k25Var.I);
        this.H = new HashMap((Map) k25Var.H);
    }

    public k25$c N(k25 k25Var) {
        L(k25Var);
        return this;
    }

    public k25$c O(Set set) {
        this.I.clear();
        this.I.addAll(set);
        return this;
    }

    public k25$c P(int i) {
        this.C = i;
        return this;
    }

    public k25$c Q(j25 j25Var) {
        K(j25Var.a());
        this.H.put(j25Var.a, j25Var);
        return this;
    }

    public k25$c R(String str) {
        return str == null ? S(new String[0]) : S(str);
    }

    public k25$c S(String... strArr) {
        this.y = M(strArr);
        this.A = false;
        return this;
    }

    public k25$c T(int i) {
        this.z = i;
        this.A = false;
        return this;
    }

    public k25$c U(int i, boolean z) {
        HashSet hashSet = this.I;
        if (z) {
            hashSet.add(Integer.valueOf(i));
            return this;
        }
        hashSet.remove(Integer.valueOf(i));
        return this;
    }

    public k25$c(k25 k25Var) {
        L(k25Var);
    }
}
