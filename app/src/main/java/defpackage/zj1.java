package defpackage;

import java.lang.reflect.Method;
import java.util.function.ObjDoubleConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zj1 extends ri1 {
    public final ObjDoubleConsumer w;

    /* JADX WARN: Illegal instructions before constructor call */
    public zj1(String str, int i, Double d, eg2 eg2Var, Method method, ObjDoubleConsumer objDoubleConsumer) {
        Class cls = Double.TYPE;
        super(str, cls, cls, i, 0L, null, null, d, eg2Var, method, null);
        this.w = objDoubleConsumer;
    }

    @Override // defpackage.ri1
    public void c(Object obj, Object obj2) {
        double dU = c55.U(obj2);
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(dU);
        }
        this.w.accept(obj, dU);
    }

    @Override // defpackage.ri1
    public Object y(xf2 xf2Var) {
        return Double.valueOf(xf2Var.I1());
    }

    @Override // defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        double dI1 = xf2Var.I1();
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.d(dI1);
        }
        this.w.accept(obj, dI1);
    }
}
