package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class cx1 implements he4 {
    public final ev1 a;
    public final Function1 b;

    public cx1(ev1 ev1Var, Function1 function1) {
        ev1Var.getClass();
        function1.getClass();
        this.a = ev1Var;
        this.b = function1;
    }

    public static final /* synthetic */ ev1 b(cx1 cx1Var) {
        return cx1Var.a;
    }

    public static final /* synthetic */ Function1 c(cx1 cx1Var) {
        return cx1Var.b;
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        return new cx1$a(this);
    }
}
