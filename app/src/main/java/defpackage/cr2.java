package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cr2 {
    public boolean a;
    public int b = -1;
    public int c = -1;
    public dr2$o d;
    public dr2$o e;
    public y81 f;

    public cr2 a(int i) {
        int i2 = this.c;
        fw3.v(i2 == -1, "concurrency level was already set to %s", i2);
        fw3.d(i > 0);
        this.c = i;
        return this;
    }

    public int b() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public int c() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public y81 d() {
        return (y81) z03.a(this.f, e().defaultEquivalence());
    }

    public dr2$o e() {
        return (dr2$o) z03.a(this.d, dr2$o.STRONG);
    }

    public dr2$o f() {
        return (dr2$o) z03.a(this.e, dr2$o.STRONG);
    }

    public cr2 g(int i) {
        int i2 = this.b;
        fw3.v(i2 == -1, "initial capacity was already set to %s", i2);
        fw3.d(i >= 0);
        this.b = i;
        return this;
    }

    public cr2 h(y81 y81Var) {
        y81 y81Var2 = this.f;
        fw3.w(y81Var2 == null, "key equivalence was already set to %s", y81Var2);
        this.f = (y81) fw3.n(y81Var);
        this.a = true;
        return this;
    }

    public ConcurrentMap i() {
        return !this.a ? new ConcurrentHashMap(c(), 0.75f, b()) : dr2.create(this);
    }

    public cr2 j(dr2$o dr2_o) {
        dr2$o dr2_o2 = this.d;
        fw3.w(dr2_o2 == null, "Key strength was already set to %s", dr2_o2);
        this.d = (dr2$o) fw3.n(dr2_o);
        if (dr2_o != dr2$o.STRONG) {
            this.a = true;
        }
        return this;
    }

    public cr2 k(dr2$o dr2_o) {
        dr2$o dr2_o2 = this.e;
        fw3.w(dr2_o2 == null, "Value strength was already set to %s", dr2_o2);
        this.e = (dr2$o) fw3.n(dr2_o);
        if (dr2_o != dr2$o.STRONG) {
            this.a = true;
        }
        return this;
    }

    public cr2 l() {
        return j(dr2$o.WEAK);
    }

    public String toString() {
        z03$b z03_bB = z03.b(this);
        int i = this.b;
        if (i != -1) {
            z03_bB.a("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            z03_bB.a("concurrencyLevel", i2);
        }
        dr2$o dr2_o = this.d;
        if (dr2_o != null) {
            z03_bB.b("keyStrength", de.f(dr2_o.toString()));
        }
        dr2$o dr2_o2 = this.e;
        if (dr2_o2 != null) {
            z03_bB.b("valueStrength", de.f(dr2_o2.toString()));
        }
        if (this.f != null) {
            z03_bB.h("keyEquivalence");
        }
        return z03_bB.toString();
    }
}
