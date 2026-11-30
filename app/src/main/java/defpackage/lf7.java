package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lf7 {
    public static lf7 a;

    public static synchronized lf7 a() {
        lf7 lf7Var;
        lf7Var = a;
        if (lf7Var == null) {
            lf7Var = new lf7();
            a = lf7Var;
        }
        return lf7Var;
    }
}
