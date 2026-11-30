package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class gj5 {
    public static gj5 b;
    public Context a;

    public gj5(Context context) {
        this.a = context;
    }

    public static gj5 a(Context context) {
        gj5 gj5Var;
        gj5 gj5Var2 = b;
        if (gj5Var2 != null) {
            return gj5Var2;
        }
        synchronized (gj5.class) {
            try {
                gj5Var = b;
                if (gj5Var == null) {
                    gj5Var = new gj5(context);
                    b = gj5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gj5Var;
    }

    public static String b() {
        return "";
    }
}
