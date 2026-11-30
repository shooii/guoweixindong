package defpackage;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface x31 {
    static void e(x31 x31Var, x31 x31Var2) {
        if (x31Var == x31Var2) {
            return;
        }
        if (x31Var2 != null) {
            x31Var2.h(null);
        }
        if (x31Var != null) {
            x31Var.f(null);
        }
    }

    UUID a();

    boolean b();

    x31$a c();

    tl0 d();

    void f(e41$a e41_a);

    Map g();

    int getState();

    void h(e41$a e41_a);

    boolean i(String str);
}
