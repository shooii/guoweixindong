package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a70$a {
    public final g33 a;

    public a70$a(g33 g33Var) {
        this.a = g33Var;
        Class cls = (Class) g33Var.b(gw4.y, null);
        if (cls == null || cls.equals(z60.class)) {
            g(z60.class);
        } else {
            jm0.a("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
    }

    public a70 a() {
        return new a70(ln3.g0(this.a));
    }

    public d33 b() {
        return this.a;
    }

    public a70$a c(r40$a r40_a) {
        b().I(a70.P, r40_a);
        return this;
    }

    public a70$a d(int i) {
        b().I(a70.Z, Integer.valueOf(i));
        return this;
    }

    public a70$a e(m40$a m40_a) {
        b().I(a70.Q, m40_a);
        return this;
    }

    public a70$a f(boolean z) {
        b().I(a70.a0, Boolean.valueOf(z));
        return this;
    }

    public a70$a g(Class cls) {
        b().I(gw4.y, cls);
        if (b().b(gw4.x, null) == null) {
            h(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public a70$a h(String str) {
        b().I(gw4.x, str);
        return this;
    }

    public a70$a i(k75$c k75_c) {
        b().I(a70.R, k75_c);
        return this;
    }

    public a70$a() {
        this(g33.h0());
    }
}
