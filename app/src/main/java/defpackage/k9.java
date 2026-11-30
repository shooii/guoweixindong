package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class k9 {
    public static final k9 c;
    public final un2 a;
    public final wq2 b;

    static {
        c = l9.c() ? l9.b() : null;
    }

    public k9(un2 un2Var, wq2 wq2Var) {
        this.a = un2Var;
        this.b = wq2Var;
    }

    public static boolean a() {
        return c != null;
    }

    public static k9 b() {
        return c;
    }
}
