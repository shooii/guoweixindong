package defpackage;

import android.util.Rational;
import android.util.Size;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i62$b implements j75$b {
    public final g33 a;

    public i62$b(g33 g33Var) {
        this.a = g33Var;
        Class cls = (Class) g33Var.b(gw4.y, null);
        if (cls != null && !cls.equals(i62.class)) {
            jm0.a("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        g(k75$b.IMAGE_CAPTURE);
        n(i62.class);
    }

    public static i62$b d(bi0 bi0Var) {
        return new i62$b(g33.i0(bi0Var));
    }

    @Override // defpackage.hd1
    public d33 a() {
        return this.a;
    }

    @Override // defpackage.j75$b
    public /* bridge */ /* synthetic */ j75 b() {
        return e();
    }

    public i62 c() {
        Integer num = (Integer) a().b(k62.S, null);
        if (num != null) {
            a().I(w62.j, num);
        } else if (i62.j0(a())) {
            a().I(w62.j, 32);
        } else if (i62.k0(a())) {
            a().I(w62.j, 32);
            a().I(w62.k, 256);
        } else if (i62.l0(a())) {
            a().I(w62.j, 4101);
            a().I(w62.l, l51.c);
        } else {
            a().I(w62.j, 256);
        }
        k62 k62VarE = e();
        y62.D(k62VarE);
        i62 i62Var = new i62(k62VarE);
        Size size = (Size) a().b(y62.q, null);
        if (size != null) {
            i62Var.I0(new Rational(size.getWidth(), size.getHeight()));
        }
        hw3.h((Executor) a().b(yc2.w, b70.b()), "The IO executor can't be null");
        d33 d33VarA = a();
        bi0$a bi0_a = k62.Q;
        if (d33VarA.e(bi0_a)) {
            Integer num2 = (Integer) a().d(bi0_a);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                b.a("The flash mode is not allowed to set: ", num2);
                return null;
            }
            if (num2.intValue() == 3 && a().b(k62.Z, null) == null) {
                xm5.a("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                return null;
            }
        }
        return i62Var;
    }

    public k62 e() {
        return new k62(ln3.g0(this.a));
    }

    public i62$b f(int i) {
        a().I(k62.P, Integer.valueOf(i));
        return this;
    }

    public i62$b g(k75$b k75_b) {
        a().I(j75.J, k75_b);
        return this;
    }

    public i62$b h(l51 l51Var) {
        a().I(w62.l, l51Var);
        return this;
    }

    public i62$b i(int i) {
        a().I(k62.T, Integer.valueOf(i));
        return this;
    }

    public i62$b j(n64 n64Var) {
        a().I(y62.u, n64Var);
        return this;
    }

    public i62$b k(rn4 rn4Var) {
        a().I(j75.N, rn4Var);
        return this;
    }

    public i62$b l(int i) {
        a().I(j75.D, Integer.valueOf(i));
        return this;
    }

    public i62$b m(int i) {
        if (i == -1) {
            i = 0;
        }
        a().I(y62.m, Integer.valueOf(i));
        return this;
    }

    public i62$b n(Class cls) {
        a().I(gw4.y, cls);
        if (a().b(gw4.x, null) == null) {
            o(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public i62$b o(String str) {
        a().I(gw4.x, str);
        return this;
    }

    public i62$b p(Size size) {
        a().I(y62.q, size);
        return this;
    }

    public i62$b() {
        this(g33.h0());
    }
}
