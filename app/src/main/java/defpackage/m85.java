package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface m85 extends op1 {
    static /* synthetic */ Object a(m85 m85Var, m85 m85Var2, Object obj, String str, Object obj2) {
        return m85Var.apply(obj, str, m85Var2.apply(obj, str, obj2));
    }

    static m85 f(m85 m85Var, m85 m85Var2) {
        return new k85(m85Var2, m85Var);
    }

    Object apply(Object obj, String str, Object obj2);
}
