package androidx.lifecycle;

import defpackage.hb5;
import defpackage.kl0;
import defpackage.lb5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface w$c {
    public static final w$c$a a = w$c$a.a;

    default hb5 a(uh2 uh2Var, kl0 kl0Var) {
        uh2Var.getClass();
        kl0Var.getClass();
        return c(ph2.a(uh2Var), kl0Var);
    }

    default hb5 b(Class cls) {
        cls.getClass();
        return lb5.a.d();
    }

    default hb5 c(Class cls, kl0 kl0Var) {
        cls.getClass();
        kl0Var.getClass();
        return b(cls);
    }
}
