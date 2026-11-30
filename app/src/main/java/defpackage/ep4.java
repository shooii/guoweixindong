package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ep4 extends dp4 {
    public static String t0(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return str.substring(0, l34.c(i, str.length()));
        }
        de4.a("Requested character count ", i, " is less than zero.");
        return null;
    }
}
