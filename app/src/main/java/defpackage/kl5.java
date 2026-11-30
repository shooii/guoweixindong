package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class kl5 {
    public static int a = 1000;
    public static boolean b = false;
    public static WeakReference c = null;
    public static int d = 20;
    public static int e = 10;
    public static int f;

    public static /* synthetic */ WeakReference a() {
        return c;
    }

    public static synchronized void b(int i, boolean z, int i2, int i3) {
        try {
            a = i;
            b = z;
            if (i2 < 10 || i2 > 100) {
                i2 = 20;
            }
            d = i2;
            if (i2 / 5 > e) {
                e = i2 / 5;
            }
            f = i3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void c(Context context) {
        jm5.f().d(new kl5$a(context, 2));
    }

    public static synchronized void d(jl5 jl5Var, Context context) {
        jm5.f().d(new kl5$a(context, jl5Var));
    }

    public static /* synthetic */ int e() {
        return e;
    }
}
