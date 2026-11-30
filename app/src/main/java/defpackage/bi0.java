package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface bi0 {
    static bi0 Q(bi0 bi0Var, bi0 bi0Var2) {
        if (bi0Var == null && bi0Var2 == null) {
            return ln3.f0();
        }
        g33 g33VarI0 = bi0Var2 != null ? g33.i0(bi0Var2) : g33.h0();
        if (bi0Var != null) {
            Iterator it = bi0Var.c().iterator();
            while (it.hasNext()) {
                u(g33VarI0, bi0Var2, bi0Var, (bi0$a) it.next());
            }
        }
        return ln3.g0(g33VarI0);
    }

    static boolean t(bi0$c bi0_c, bi0$c bi0_c2) {
        bi0$c bi0_c3 = bi0$c.REQUIRED;
        return bi0_c == bi0_c3 && bi0_c2 == bi0_c3;
    }

    static void u(g33 g33Var, bi0 bi0Var, bi0 bi0Var2, bi0$a bi0_a) {
        if (!Objects.equals(bi0_a, y62.u)) {
            g33Var.W(bi0_a, bi0Var2.f(bi0_a), bi0Var2.d(bi0_a));
            return;
        }
        n64 n64Var = (n64) bi0Var2.b(bi0_a, null);
        g33Var.W(bi0_a, bi0Var2.f(bi0_a), o64.a((n64) bi0Var.b(bi0_a, null), n64Var));
    }

    Set a(bi0$a bi0_a);

    Object b(bi0$a bi0_a, Object obj);

    Set c();

    Object d(bi0$a bi0_a);

    boolean e(bi0$a bi0_a);

    bi0$c f(bi0$a bi0_a);

    Object g(bi0$a bi0_a, bi0$c bi0_c);

    void h(String str, bi0$b bi0_b);
}
