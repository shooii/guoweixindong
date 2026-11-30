package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class xj5 {
    public static xj5 c;
    public Thread$UncaughtExceptionHandler a;
    public boolean b = true;

    public static void c(Throwable th, String str, String str2) {
        xj5 xj5Var = c;
        if (xj5Var != null) {
            xj5Var.b(th, 1, str, str2);
        }
    }

    public abstract void a();

    public abstract void b(Throwable th, int i, String str, String str2);

    public abstract void d(er5 er5Var, String str, String str2);

    public abstract void e(er5 er5Var, boolean z);
}
