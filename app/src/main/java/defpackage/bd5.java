package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bd5 extends es1 {
    public final jn4$a c;

    public bd5(a40 a40Var, jn4$a jn4_a) {
        super(a40Var);
        this.c = jn4_a;
    }

    public static /* synthetic */ yl2 p(bd5 bd5Var, List list, Void r4) {
        return bd5Var.c.a(bd5Var.s((o70) list.get(0)), bd5Var.t((o70) list.get(0)));
    }

    public static /* synthetic */ yl2 q(yl2 yl2Var, Void r1) {
        return ((e30) yl2Var.get()).b();
    }

    public static /* synthetic */ yl2 r(yl2 yl2Var, e30 e30Var) {
        return ((e30) yl2Var.get()).a();
    }

    @Override // defpackage.es1, defpackage.a40
    public yl2 e(List list, int i, int i2) {
        hw3.b(list.size() == 1, "Only support one capture config.");
        yl2 yl2VarL = l(i, 1);
        return vw1.k(Collections.singletonList(lw1.b(yl2VarL).f(new yc5(yl2VarL), b70.a()).f(new zc5(this, list), b70.a()).f(new ad5(yl2VarL), b70.a())));
    }

    public final int s(o70 o70Var) {
        Integer num = (Integer) o70Var.g().b(o70.j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int t(o70 o70Var) {
        Integer num = (Integer) o70Var.g().b(o70.i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
