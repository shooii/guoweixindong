package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ij5 {
    public static ij5 c;
    public final Context a;
    public final String b = tj5.d(fr5.t("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public ij5(Context context) {
        this.a = context.getApplicationContext();
    }

    public static ij5 a(Context context) {
        ij5 ij5Var;
        ij5 ij5Var2 = c;
        if (ij5Var2 != null) {
            return ij5Var2;
        }
        synchronized (ij5.class) {
            try {
                ij5Var = c;
                if (ij5Var == null) {
                    ij5Var = new ij5(context);
                    c = ij5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ij5Var;
    }

    public final synchronized void b() {
        try {
            if (wq5.x() == null) {
                wq5.r(qj5.c());
            }
        } catch (Throwable unused) {
        }
    }

    public final void c(String str) {
        jj5.a(this.a).d(this.b);
        jj5.a(this.a).g(str);
    }
}
