package defpackage;

import androidx.lifecycle.l;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hr2 extends ew2 {
    public final Object m;
    public final dw1 n;
    public l o;

    public hr2(Object obj, dw1 dw1Var) {
        dw1Var.getClass();
        this.m = obj;
        this.n = dw1Var;
    }

    public static void q(hr2 hr2Var, l lVar) {
        super.o(lVar, new gr2(new fr2(hr2Var)));
    }

    public static void r(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static y55 s(hr2 hr2Var, Object obj) {
        hr2Var.n(hr2Var.n.apply(obj));
        return y55.a;
    }

    @Override // androidx.lifecycle.l
    public Object e() {
        l lVar = this.o;
        return lVar == null ? this.m : this.n.apply(lVar.e());
    }

    public final void t(l lVar) {
        lVar.getClass();
        l lVar2 = this.o;
        if (lVar2 != null) {
            lVar2.getClass();
            super.p(lVar2);
        }
        this.o = lVar;
        wy4.e(new er2(this, lVar));
    }
}
