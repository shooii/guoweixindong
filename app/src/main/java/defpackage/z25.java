package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class z25 implements he4 {
    public final he4 a;
    public final Function1 b;

    public z25(he4 he4Var, Function1 function1) {
        he4Var.getClass();
        function1.getClass();
        this.a = he4Var;
        this.b = function1;
    }

    public static final /* synthetic */ he4 b(z25 z25Var) {
        return z25Var.a;
    }

    public static final /* synthetic */ Function1 c(z25 z25Var) {
        return z25Var.b;
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        return new z25$a(this);
    }
}
