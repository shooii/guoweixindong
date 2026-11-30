package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b84 {
    public static Object a(int i, Object obj, pv1 pv1Var, f84 f84Var) {
        Object objApply;
        if (i < 1) {
            return pv1Var.apply(obj);
        }
        do {
            objApply = pv1Var.apply(obj);
            obj = f84Var.a(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
