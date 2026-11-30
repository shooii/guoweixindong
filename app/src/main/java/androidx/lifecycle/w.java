package androidx.lifecycle;

import defpackage.hb5;
import defpackage.jb5;
import defpackage.kl0;
import defpackage.kl0$a;
import defpackage.kl0$b;
import defpackage.kl0$c;
import defpackage.lb5;
import defpackage.nb5;
import defpackage.ob5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w {
    public static final w$b b = new w$b(null);
    public static final kl0$c c;
    public final jb5 a;

    static {
        kl0$a kl0_a = kl0.b;
        c = new w$f();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(ob5 ob5Var) {
        ob5Var.getClass();
        nb5 nb5VarI = ob5Var.i();
        lb5 lb5Var = lb5.a;
        this(nb5VarI, lb5Var.b(ob5Var), lb5Var.a(ob5Var));
    }

    public final hb5 a(uh2 uh2Var) {
        uh2Var.getClass();
        return jb5.e(this.a, uh2Var, null, 2, null);
    }

    public hb5 b(Class cls) {
        cls.getClass();
        return a(ph2.c(cls));
    }

    public final hb5 c(String str, uh2 uh2Var) {
        str.getClass();
        uh2Var.getClass();
        return this.a.d(uh2Var, str);
    }

    public w(jb5 jb5Var) {
        this.a = jb5Var;
    }

    public /* synthetic */ w(nb5 nb5Var, w$c w_c, kl0 kl0Var, int i, ts0 ts0Var) {
        this(nb5Var, w_c, (i & 4) != 0 ? kl0$b.c : kl0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(nb5 nb5Var, w$c w_c, kl0 kl0Var) {
        this(new jb5(nb5Var, w_c, kl0Var));
        nb5Var.getClass();
        w_c.getClass();
        kl0Var.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(nb5 nb5Var, w$c w_c) {
        this(nb5Var, w_c, null, 4, null);
        nb5Var.getClass();
        w_c.getClass();
    }
}
