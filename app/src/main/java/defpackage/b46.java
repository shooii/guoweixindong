package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b46 {
    public static int a(int i, String str) {
        if (i >= 0) {
            return i;
        }
        cf0.a(str, " cannot be negative but was: ", i);
        return 0;
    }

    public static void b(Object obj, Object obj2) {
        if (obj == null) {
            lj5.a("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            throw new NullPointerException("null value in entry: " + obj.toString() + "=null");
        }
    }
}
