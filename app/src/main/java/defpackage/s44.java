package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class s44 {
    public uh2 b(Class cls) {
        return new wa0(cls);
    }

    public wh2 c(Class cls, String str) {
        return new xo3(cls, str);
    }

    public String d(ew1 ew1Var) {
        String string = ew1Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String e(qi2 qi2Var) {
        return d(qi2Var);
    }

    public xh2 a(fw1 fw1Var) {
        return fw1Var;
    }
}
