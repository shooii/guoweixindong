package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface s33 extends op1 {
    static s33 b(s33 s33Var, s33 s33Var2) {
        return new p33(s33Var2, s33Var);
    }

    static /* synthetic */ String e(s33 s33Var, s33 s33Var2, Object obj, String str, Object obj2) {
        return s33Var.process(obj, s33Var2.process(obj, str, obj2), obj2);
    }

    String process(Object obj, String str, Object obj2);
}
