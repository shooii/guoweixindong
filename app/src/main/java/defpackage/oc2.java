package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class oc2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static rk0 a(tv1 tv1Var, Object obj, rk0 rk0Var) {
        tv1Var.getClass();
        rk0Var.getClass();
        rk0 rk0VarA = fo0.a(rk0Var);
        if (tv1Var instanceof mn) {
            return ((mn) tv1Var).create(obj, rk0VarA);
        }
        dl0 context = rk0VarA.getContext();
        return context == q71.INSTANCE ? new oc2$a(rk0VarA, tv1Var, obj) : new oc2$b(rk0VarA, context, tv1Var, obj);
    }
}
