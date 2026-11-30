package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s07 {
    public static s07 a;

    public static synchronized s07 a() {
        s07 s07Var;
        s07Var = a;
        if (s07Var == null) {
            s07Var = new s07();
            a = s07Var;
        }
        return s07Var;
    }

    public static final boolean b() {
        return q07.a("mlkit-dev-profiling");
    }
}
