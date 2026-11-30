package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface gw4 extends p34 {
    public static final bi0$a x = bi0$a.a("camerax.core.target.name", String.class);
    public static final bi0$a y = bi0$a.a("camerax.core.target.class", Class.class);

    default String V() {
        return (String) d(x);
    }

    default String r(String str) {
        return (String) b(x, str);
    }
}
