package defpackage;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class cw3 {
    public static void a(boolean z, String str) {
        if (z) {
            return;
        }
        xm5.a(str);
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        xm5.a("Must not be null or empty");
        return null;
    }

    public static Collection c(Collection collection) {
        if (!collection.isEmpty()) {
            return collection;
        }
        xm5.a("Must not be empty.");
        return null;
    }

    public static Object d(Object obj) {
        return e(obj, "Argument must not be null");
    }

    public static Object e(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        lj5.a(str);
        return null;
    }
}
