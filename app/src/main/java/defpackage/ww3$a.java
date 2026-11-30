package defpackage;

import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ww3$a implements j75$b {
    public final g33 a;

    public ww3$a(g33 g33Var) {
        this.a = g33Var;
        Class cls = (Class) g33Var.b(gw4.y, null);
        if (cls != null && !cls.equals(ww3.class)) {
            jm0.a("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        f(k75$b.PREVIEW);
        l(ww3.class);
        bi0$a bi0_a = y62.p;
        if (((Integer) g33Var.b(bi0_a, -1)).intValue() == -1) {
            g33Var.I(bi0_a, 2);
        }
    }

    public static ww3$a d(bi0 bi0Var) {
        return new ww3$a(g33.i0(bi0Var));
    }

    @Override // defpackage.hd1
    public d33 a() {
        return this.a;
    }

    @Override // defpackage.j75$b
    public /* bridge */ /* synthetic */ j75 b() {
        return e();
    }

    public ww3 c() {
        yw3 yw3VarE = e();
        y62.D(yw3VarE);
        return new ww3(yw3VarE);
    }

    public yw3 e() {
        return new yw3(ln3.g0(this.a));
    }

    public ww3$a f(k75$b k75_b) {
        a().I(j75.J, k75_b);
        return this;
    }

    public ww3$a g(l51 l51Var) {
        a().I(w62.l, l51Var);
        return this;
    }

    public ww3$a h(boolean z) {
        a().I(j75.I, Boolean.valueOf(z));
        return this;
    }

    public ww3$a i(n64 n64Var) {
        a().I(y62.u, n64Var);
        return this;
    }

    public ww3$a j(int i) {
        a().I(j75.D, Integer.valueOf(i));
        return this;
    }

    public ww3$a k(int i) {
        if (i == -1) {
            i = 0;
        }
        a().I(y62.m, Integer.valueOf(i));
        return this;
    }

    public ww3$a l(Class cls) {
        a().I(gw4.y, cls);
        if (a().b(gw4.x, null) == null) {
            m(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public ww3$a m(String str) {
        a().I(gw4.x, str);
        return this;
    }

    public ww3$a n(Size size) {
        a().I(y62.q, size);
        return this;
    }

    public ww3$a o(int i) {
        a().I(y62.n, Integer.valueOf(i));
        a().I(y62.o, Integer.valueOf(i));
        return this;
    }

    public ww3$a() {
        this(g33.h0());
    }
}
