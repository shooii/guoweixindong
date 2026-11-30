package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg0$b {
    public final Set a;
    public final Set b;
    public int c;
    public int d;
    public jh0 e;
    public Set f;

    public qg0$b(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = new HashSet();
        this.c = 0;
        this.d = 0;
        this.f = new HashSet();
        gw3.c(cls, "Null interface");
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            gw3.c(cls2, "Null interface");
        }
        Collections.addAll(this.a, clsArr);
    }

    public static /* synthetic */ qg0$b a(qg0$b qg0_b) {
        return qg0_b.e();
    }

    public qg0$b b(lx0 lx0Var) {
        gw3.c(lx0Var, "Null dependency");
        f(lx0Var.b());
        this.b.add(lx0Var);
        return this;
    }

    public qg0 c() {
        gw3.d(this.e != null, "Missing required property: factory.");
        return new qg0(new HashSet(this.a), new HashSet(this.b), this.c, this.d, this.e, this.f, null);
    }

    public qg0$b d(jh0 jh0Var) {
        this.e = (jh0) gw3.c(jh0Var, "Null factory");
        return this;
    }

    public final qg0$b e() {
        this.d = 1;
        return this;
    }

    public final void f(Class cls) {
        gw3.a(!this.a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
    }

    public /* synthetic */ qg0$b(Class cls, Class[] clsArr, qg0$a qg0_a) {
        this(cls, clsArr);
    }
}
