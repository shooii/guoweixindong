package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class r44 {
    public static final s44 a;
    public static final uh2[] b;

    static {
        s44 s44Var = null;
        try {
            s44Var = (s44) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (s44Var == null) {
            s44Var = new s44();
        }
        a = s44Var;
        b = new uh2[0];
    }

    public static xh2 a(fw1 fw1Var) {
        return a.a(fw1Var);
    }

    public static uh2 b(Class cls) {
        return a.b(cls);
    }

    public static wh2 c(Class cls) {
        return a.c(cls, "");
    }

    public static String d(ew1 ew1Var) {
        return a.d(ew1Var);
    }

    public static String e(qi2 qi2Var) {
        return a.e(qi2Var);
    }
}
