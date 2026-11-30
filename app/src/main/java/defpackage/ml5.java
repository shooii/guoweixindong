package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ml5 {
    public static boolean a = false;
    public static int b = 20;
    public static int c = 20;
    public static WeakReference d;
    public static int e;

    public static /* synthetic */ WeakReference a() {
        return d;
    }

    public static void b(Context context) {
        jm5.f().d(new ml5$a(context, ml5$a.h));
    }

    public static /* synthetic */ void c(Context context, byte[] bArr) {
        hl5 hl5VarA = pl5.a(d);
        pl5.e(context, hl5VarA, yj5.e, 1000, 307200, "2");
        if (hl5VarA.e == null) {
            hl5VarA.e = new hk5();
        }
        try {
            il5.c(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, hl5VarA);
        } catch (Throwable th) {
            ak5.l(th, "stm", "wts");
        }
    }

    public static synchronized void d(ll5 ll5Var, Context context) {
        jm5.f().d(new ml5$a(context, ml5$a.f, ll5Var));
    }

    public static synchronized void e(List list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    jm5.f().d(new ml5$a(context, ml5$a.g, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void f(boolean z, int i) {
        a = z;
        e = Math.max(0, i);
    }

    public static /* synthetic */ int g() {
        return c;
    }

    public static synchronized void h(List list, Context context) {
        try {
            List listQ = cl5.q();
            if (listQ != null && listQ.size() > 0) {
                list.addAll(listQ);
            }
        } catch (Throwable unused) {
        }
        e(list, context);
    }

    public static /* synthetic */ int i() {
        return e;
    }
}
