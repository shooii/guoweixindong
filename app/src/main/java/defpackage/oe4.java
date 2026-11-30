package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class oe4 extends me4 {
    public static /* synthetic */ Object c(ev1 ev1Var, Object obj) {
        return g(ev1Var, obj);
    }

    public static final he4 d(he4 he4Var) {
        he4Var.getClass();
        return he4Var instanceof si0 ? he4Var : new si0(he4Var);
    }

    public static he4 e(ev1 ev1Var) {
        ev1Var.getClass();
        return d(new cx1(ev1Var, new ne4(ev1Var)));
    }

    public static he4 f(ev1 ev1Var, Function1 function1) {
        ev1Var.getClass();
        function1.getClass();
        return new cx1(ev1Var, function1);
    }

    public static final Object g(ev1 ev1Var, Object obj) {
        obj.getClass();
        return ev1Var.invoke();
    }
}
