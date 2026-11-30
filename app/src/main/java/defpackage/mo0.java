package defpackage;

import com.bumptech.glide.c;
import com.bumptech.glide.load.data.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mo0 {
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public c c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public po0$e h;
    public jn3 i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public fi2 n;
    public mx3 o;
    public g21 p;
    public boolean q;
    public boolean r;

    public void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public od b() {
        return this.c.b();
    }

    public List c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                h03$a h03_a = (h03$a) listG.get(i);
                if (!this.b.contains(h03_a.a)) {
                    this.b.add(h03_a.a);
                }
                for (int i2 = 0; i2 < h03_a.b.size(); i2++) {
                    if (!this.b.contains(h03_a.b.get(i2))) {
                        this.b.add(h03_a.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public e21 d() {
        return this.h.a();
    }

    public g21 e() {
        return this.p;
    }

    public int f() {
        return this.f;
    }

    public List g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                h03$a h03_aB = ((h03) listI.get(i)).b(this.d, this.e, this.f, this.i);
                if (h03_aB != null) {
                    this.a.add(h03_aB);
                }
            }
        }
        return this.a;
    }

    public pm2 h(Class cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    public Class i() {
        return this.d.getClass();
    }

    public List j(File file) {
        return this.c.i().i(file);
    }

    public jn3 k() {
        return this.i;
    }

    public mx3 l() {
        return this.o;
    }

    public List m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    public d74 n(u64 u64Var) {
        return this.c.i().k(u64Var);
    }

    public a o(Object obj) {
        return this.c.i().l(obj);
    }

    public fi2 p() {
        return this.n;
    }

    public e81 q(Object obj) {
        return this.c.i().m(obj);
    }

    public Class r() {
        return this.k;
    }

    public u25 s(Class cls) {
        u25 u25Var = (u25) this.j.get(cls);
        if (u25Var == null) {
            for (Map$Entry map$Entry : this.j.entrySet()) {
                if (((Class) map$Entry.getKey()).isAssignableFrom(cls)) {
                    u25Var = (u25) map$Entry.getValue();
                    break;
                }
            }
        }
        if (u25Var != null) {
            return u25Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return d65.c();
        }
        tk5.a("Missing transformation for ", cls, ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return null;
    }

    public int t() {
        return this.e;
    }

    public boolean u(Class cls) {
        return h(cls) != null;
    }

    public void v(c cVar, Object obj, fi2 fi2Var, int i, int i2, g21 g21Var, Class cls, Class cls2, mx3 mx3Var, jn3 jn3Var, Map map, boolean z, boolean z2, po0$e po0_e) {
        this.c = cVar;
        this.d = obj;
        this.n = fi2Var;
        this.e = i;
        this.f = i2;
        this.p = g21Var;
        this.g = cls;
        this.h = po0_e;
        this.k = cls2;
        this.o = mx3Var;
        this.i = jn3Var;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean w(u64 u64Var) {
        return this.c.i().n(u64Var);
    }

    public boolean x() {
        return this.r;
    }

    public boolean y(fi2 fi2Var) {
        List listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (((h03$a) listG.get(i)).a.equals(fi2Var)) {
                return true;
            }
        }
        return false;
    }
}
